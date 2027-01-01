package fr.ph1lou.werewolftestkit;

import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.jar.JarFile;
import java.util.stream.Collectors;

/**
 * Exécute les tests des jars déposés dans plugins/WereWolfTestKit/tests.
 * Le lanceur suit leur déroulement grâce aux lignes de console qui commencent par @@.
 */
public final class WereWolfTestKit extends JavaPlugin implements Listener {

    private static final int BORDURE = 200;

    private final Serveur serveur = new Serveur(this);
    private final Messages messages = new Messages(this::signaler);
    private final Evenements evenements = new Evenements(this);
    private Thread tests;

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    /**
     * Opérateurs, les bots peuvent lancer la partie et ne sont pas exclus à leur mort.
     */
    @EventHandler(priority = EventPriority.LOWEST)
    public void onJoin(PlayerJoinEvent event) {
        event.getPlayer().setOp(true);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof ConsoleCommandSender)) {
            return true;
        }
        if (args.length == 3 && args[0].equals("lu")) {
            this.messages.repondre(args[1], args[2]);
        } else if (args.length == 2 && this.tests == null) {
            int part = Integer.parseInt(args[0]);
            int parts = Integer.parseInt(args[1]);
            this.tests = new Thread(() -> this.lancer(part, parts), "WereWolfTestKit");
            this.tests.setDaemon(true);
            this.tests.start();
        }
        return true;
    }

    /**
     * Les tests peuvent être répartis entre plusieurs serveurs : celui-ci en fait une part.
     */
    private void lancer(int part, int parts) {
        try {
            List<Method> tous = this.chargerTests();
            List<Method> methodes = new ArrayList<>();
            for (int i = part - 1; i < tous.size(); i += parts) {
                methodes.add(tous.get(i));
            }
            this.signaler("TOTAL", String.valueOf(methodes.size()));
            this.preparerServeur();
            for (Method methode : methodes) {
                this.tester(methode);
            }
        } catch (Throwable e) {
            this.signaler("ECHEC", "Préparation des tests|0|" + this.decrire(e, null));
        }
        this.signaler("FIN", "");
    }

    private void preparerServeur() {
        this.serveur.attendre("le début de la génération de la carte", 180,
                () -> PartieTest.api().getWereWolfAPI().getMapManager().getPercentageGenerated() > 0);
        this.serveur.executer(() -> {
            WereWolfAPI jeu = PartieTest.api().getWereWolfAPI();
            jeu.getConfig().setPlayerMax(60);
            jeu.getConfig().setBorderMax(BORDURE);
            jeu.getConfig().setBorderMin(BORDURE);
            jeu.getMapManager().changeBorder(BORDURE / 2);
            this.evenements.suivreLesPlugins();
            return null;
        });
    }

    private void tester(Method methode) {
        String nom = methode.getDeclaringClass().getSimpleName() + "." + methode.getName();
        Scenario scenario = new Scenario(methode);
        int joueurs = scenario.nombreJoueurs();
        long debut = System.nanoTime();
        String echec = null;
        PartieTest partie = new PartieTest(this, this.serveur, this.messages, this.evenements, joueurs);

        this.signaler("DEBUT", nom);
        this.signaler("JOUEURS", String.valueOf(joueurs));
        try {
            this.serveur.attendre(joueurs + " joueurs au lobby", 180, () -> Bukkit.getOnlinePlayers().size() == joueurs
                    && PartieTest.api().getWereWolfAPI().getPlayersCount() == joueurs);
            partie.preparer();
            scenario.jouer(partie);
        } catch (InvocationTargetException e) {
            echec = this.decrire(e.getCause(), methode);
        } catch (Throwable e) {
            echec = this.decrire(e, methode);
        }
        try {
            partie.terminer();
        } catch (Throwable e) {
            echec = echec == null ? "Retour au lobby : " + this.decrire(e, methode) : echec;
        }

        long secondes = (System.nanoTime() - debut) / 1_000_000_000L;
        this.signaler(echec == null ? "OK" : "ECHEC", nom + "|" + secondes + "|" + (echec == null ? "" : echec));
    }

    private List<Method> chargerTests() throws IOException, ClassNotFoundException {
        File[] jars = new File(this.getDataFolder(), "tests").listFiles((dossier, nom) -> nom.endsWith(".jar"));
        List<Method> methodes = new ArrayList<>();
        if (jars == null) {
            return methodes;
        }
        Arrays.sort(jars);
        for (File jar : jars) {
            // Reste ouvert : les classes se chargent au fil des tests.
            URLClassLoader chargeur = new URLClassLoader(new URL[]{jar.toURI().toURL()}, this.getClassLoader());
            List<String> classes;
            try (JarFile contenu = new JarFile(jar)) {
                classes = contenu.stream()
                        .map(entree -> entree.getName())
                        .filter(nom -> nom.endsWith(".class") && !nom.contains("$") && !nom.endsWith("-info.class"))
                        .map(nom -> nom.substring(0, nom.length() - ".class".length()).replace('/', '.'))
                        .sorted()
                        .collect(Collectors.toList());
            }
            for (String classe : classes) {
                Arrays.stream(Class.forName(classe, true, chargeur).getDeclaredMethods())
                        .filter(methode -> methode.isAnnotationPresent(WereWolfTest.class))
                        .sorted(Comparator.comparing(Method::getName))
                        .forEach(methodes::add);
            }
        }
        return methodes;
    }

    /**
     * Le message, et la ligne du test où l'échec s'est produit.
     */
    private String decrire(Throwable erreur, Method methode) {
        Throwable cause = erreur;
        while (!(cause instanceof AssertionError) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        String message = cause instanceof AssertionError ? cause.getMessage() : cause.toString();
        if (!(cause instanceof AssertionError)) {
            message += Arrays.stream(cause.getStackTrace()).limit(5).map(ligne -> " < " + ligne).collect(Collectors.joining());
        }
        if (methode != null) {
            for (Throwable e = erreur; e != null; e = e.getCause()) {
                for (StackTraceElement ligne : e.getStackTrace()) {
                    if (ligne.getClassName().startsWith(methode.getDeclaringClass().getName())) {
                        return message + " (" + ligne.getFileName() + ":" + ligne.getLineNumber() + ")";
                    }
                }
            }
        }
        return message;
    }

    private void signaler(String type, String contenu) {
        this.getLogger().info("@@" + type + " " + contenu.replace('\n', ' '));
    }
}
