package fr.ph1lou.werewolftestkit;

import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.basekeys.TimerBase;
import fr.ph1lou.werewolfapi.enums.StateGame;
import fr.ph1lou.werewolfapi.events.game.day_cycle.DayEvent;
import fr.ph1lou.werewolfapi.events.game.day_cycle.NightEvent;
import fr.ph1lou.werewolfapi.events.werewolf.AppearInWereWolfListEvent;
import fr.ph1lou.werewolfapi.enums.StatePlayer;
import fr.ph1lou.werewolfapi.events.game.game_cycle.WinEvent;
import fr.ph1lou.werewolfapi.game.IConfiguration;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import org.bukkit.Bukkit;
import org.bukkit.Difficulty;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * Une partie de test : on la configure, on la démarre, on joue, on vérifie.
 */
public final class PartieTest {

    private static final int DELAI_CARTE = 300;
    private static final int DELAI_MORT = 40;

    private final Plugin plugin;
    private final Serveur serveur;
    private final int nombreJoueurs;
    private final Map<String, Integer> composition = new LinkedHashMap<>();
    private final List<Consumer<IConfiguration>> restaurations = new ArrayList<>();
    private final List<Ecoute<?>> ecoutes = new ArrayList<>();
    private final Listener interventions = new Listener() {
    };
    private final Messages messages;
    private Ecoute<WinEvent> victoires;

    PartieTest(Plugin plugin, Serveur serveur, Messages messages, int nombreJoueurs) {
        this.messages = messages;
        this.plugin = plugin;
        this.serveur = serveur;
        this.nombreJoueurs = nombreJoueurs;
    }

    static GetWereWolfAPI api() {
        GetWereWolfAPI api = Bukkit.getServicesManager().load(GetWereWolfAPI.class);
        if (api == null) {
            throw new IllegalStateException("WereWolfPlugin n'est pas chargé");
        }
        return api;
    }

    /**
     * L'API de la partie, à n'utiliser que dans {@link #surServeur}.
     */
    public WereWolfAPI jeu() {
        return api().getWereWolfAPI();
    }

    /* ---------- Avant la partie ---------- */

    public PartieTest composition(String role, int nombre) {
        this.surServeur(() -> {
            if (api().getRegisterManager().getRolesRegister().stream().noneMatch(w -> w.getMetaDatas().key().equals(role))) {
                throw new AssertionError("Rôle inconnu : " + role);
            }
            return null;
        });
        this.composition.merge(role, nombre, Integer::sum);
        return this;
    }

    public PartieTest timer(String cle, int secondes) {
        return this.regler(config -> {
            int avant = config.getTimerValue(cle);
            this.restaurations.add(c -> c.setTimerValue(cle, avant));
            config.setTimerValue(cle, secondes);
        });
    }

    public PartieTest option(String cle, boolean active) {
        return this.regler(config -> {
            boolean avant = config.isConfigActive(cle);
            this.restaurations.add(c -> c.setConfig(cle, avant));
            config.setConfig(cle, active);
        });
    }

    public PartieTest valeur(String cle, int valeur) {
        return this.regler(config -> {
            int avant = config.getValue(cle);
            this.restaurations.add(c -> c.setValue(cle, avant));
            config.setValue(cle, valeur);
        });
    }

    /**
     * Active un événement aléatoire à coup sûr. Les autres sont coupés.
     */
    public PartieTest evenementAleatoire(String cle) {
        return this.regler(config -> config.setProbability(cle, 100));
    }

    /**
     * Fixe la graine du hasard de la partie juste avant qu'un événement soit traité.
     */
    public PartieTest fixerHasard(Class<? extends Event> type, long graine) {
        return this.surServeur(() -> {
            Bukkit.getPluginManager().registerEvent(type, this.interventions, EventPriority.LOWEST, (listener, event) -> {
                if (type.isInstance(event)) {
                    this.jeu().getRandom().setSeed(graine);
                }
            }, this.plugin);
            return this;
        });
    }

    /**
     * Change ou annule un événement du plugin, comme le ferait un rôle.
     */
    public <E extends Event> PartieTest modifier(Class<E> type, Consumer<E> action) {
        return this.surServeur(() -> {
            Bukkit.getPluginManager().registerEvent(type, this.interventions, EventPriority.NORMAL, (listener, event) -> {
                if (type.isInstance(event)) {
                    action.accept(type.cast(event));
                }
            }, this.plugin);
            return this;
        });
    }

    private PartieTest regler(Consumer<IConfiguration> reglage) {
        return this.surServeur(() -> {
            reglage.accept(this.jeu().getConfig());
            // Scénarios, options et événements aléatoires ne s'activent qu'ici.
            this.jeu().getListenersManager().updateListeners();
            return this;
        });
    }

    /**
     * Réglages communs à tous les tests : aucun hasard, et pas d'attente inutile.
     */
    void preparer() {
        this.regler(config -> {
            api().getRegisterManager().getRolesRegister().forEach(w -> config.setRole(w.getMetaDatas().key(), 0));
            api().getRegisterManager().getLoversRegister().forEach(w -> config.setLoverCount(w.getMetaDatas().key(), 0));
            api().getRegisterManager().getRandomEventsRegister().forEach(w -> config.setProbability(w.getMetaDatas().key(), 0));
        });
        this.timer(TimerBase.INVULNERABILITY, 0)
                .timer(TimerBase.PVP, 0)
                .timer(TimerBase.ROLE_DURATION, 3) // après le jour 1, que le plugin annonce une seconde après le départ
                .timer(TimerBase.DAY_DURATION, 3000) // les jours suivants ne viennent que de jour() et nuit()
                .timer(TimerBase.LOVER_DURATION, 5)
                .timer(TimerBase.WEREWOLF_LIST, 5)
                .timer(TimerBase.BORDER_BEGIN, 3600)
                .timer(TimerBase.AUTO_RESTART_DURATION, 3600);
    }

    /**
     * Lance la partie et attend que chaque joueur ait son rôle.
     */
    public void demarrer() {
        this.victoires = this.ecouter(WinEvent.class);
        this.attendre("la génération de la carte", DELAI_CARTE,
                () -> this.jeu().getMapManager().getPercentageGenerated() >= 100);
        this.surServeur(() -> {
            WereWolfAPI jeu = this.jeu();
            this.composition.forEach(jeu.getConfig()::setRole);
            int total = this.composition.values().stream().mapToInt(Integer::intValue).sum();
            if (total > this.nombreJoueurs) {
                throw new AssertionError(String.format("%d rôles pour %d joueurs", total, this.nombreJoueurs));
            }
            jeu.setTotalRoles(total);
            // Sans monstres, personne ne meurt par accident.
            jeu.getMapManager().getWorld().setDifficulty(Difficulty.PEACEFUL);
            this.commandeAdmin("werewolf.commands.admin.start.command");
            if (!jeu.isState(StateGame.TRANSPORTATION)) {
                throw new AssertionError("La partie n'a pas démarré, état : " + jeu.getState());
            }
            // L'Honneur de départ est tiré au sort entre -1 et 1.
            jeu.getPlayersWW().forEach(playerWW -> playerWW.modifyHonor(-playerWW.getHonor()));
            return null;
        });
        this.attendre("la distribution des rôles", 120, () -> this.jeu().isState(StateGame.END)
                || this.jeu().isState(StateGame.GAME) && this.jeu().getMapManager().getWorld().getPVP());
        this.surServeur(() -> {
            this.verifierEnCours();
            this.jeu().getPlayersWW().forEach(playerWW -> {
                if (Bukkit.getPlayer(playerWW.getUUID()) == null) {
                    throw new AssertionError(playerWW.getName() + " est dans la partie sans être connecté");
                }
            });
            this.composition.forEach((role, nombre) -> {
                long distribues = this.jeu().getPlayersWW().stream().filter(p -> p.getRole().isKey(role)).count();
                if (distribues < nombre) {
                    throw new AssertionError(String.format("%s : %d distribué(s) au lieu de %d", role, distribues, nombre));
                }
            });
            return null;
        });
    }

    /* ---------- Pendant la partie ---------- */

    public List<JoueurTest> joueurs() {
        return this.surServeur(() -> this.jeu().getPlayersWW().stream()
                .map(playerWW -> new JoueurTest(this, playerWW))
                .collect(Collectors.toList()));
    }

    public List<JoueurTest> joueurs(String role) {
        return this.joueurs().stream()
                .filter(joueur -> joueur.role(r -> r.isKey(role)))
                .collect(Collectors.toList());
    }

    /**
     * Les rôles sont tirés au sort : on retrouve un joueur par son rôle.
     */
    public JoueurTest joueur(String role) {
        return this.joueurs(role).stream().findFirst()
                .orElseThrow(() -> new AssertionError("Personne n'a le rôle " + role));
    }

    /**
     * Un vrai coup mortel. La victime est alors en sursis : les pouvoirs de résurrection ont une quinzaine de secondes.
     */
    public void frapper(JoueurTest tueur, JoueurTest victime) {
        verifier(victime.estEnVie(), victime + " est déjà mort");
        this.attendre("le coup mortel sur " + victime, 20, () -> {
            if (!victime.joueurWW().isState(StatePlayer.ALIVE)) {
                return true;
            }
            Player cible = victime.joueur();
            cible.setNoDamageTicks(0);
            cible.damage(1000, tueur.joueur());
            return !victime.joueurWW().isState(StatePlayer.ALIVE);
        });
    }

    /**
     * Un coup mortel dont personne ne réchappe.
     */
    public void tuer(JoueurTest tueur, JoueurTest victime) {
        this.frapper(tueur, victime);
        this.attendreMort(victime);
    }

    public void attendreMort(JoueurTest joueur) {
        this.attendre("la mort de " + joueur, DELAI_MORT, () -> joueur.joueurWW().isState(StatePlayer.DEATH));
    }

    /**
     * Le jour se lève. Un épisode dure deux jours et commence un jour impair.
     */
    public void jour(int numero) {
        this.declencher(new DayEvent(numero));
    }

    public void nuit(int numero) {
        this.declencher(new NightEvent(numero));
    }

    public void declencher(Event event) {
        this.surServeur(() -> {
            Bukkit.getPluginManager().callEvent(event);
            return null;
        });
    }

    /**
     * Vrai si le premier joueur voit le second dans sa liste des Loups-Garous.
     */
    public boolean voitCommeLoup(JoueurTest joueur, JoueurTest cible) {
        return this.surServeur(() -> {
            AppearInWereWolfListEvent event = new AppearInWereWolfListEvent(joueur.joueurWW(), cible.joueurWW());
            Bukkit.getPluginManager().callEvent(event);
            return event.isAppear();
        });
    }

    public void attendreVictoire(String camp) {
        String gagnant = this.victoires.attendre(20).getRole();
        verifier(gagnant.equals(camp), String.format("Victoire de %s au lieu de %s", gagnant, camp));
    }

    public void verifierPasDeVictoire() {
        verifier(this.victoires.recus().isEmpty(), "La partie est déjà finie");
    }

    /* ---------- Outils ---------- */

    private void commandeAdmin(String cle) {
        Bukkit.getOnlinePlayers().iterator().next().performCommand("a " + this.jeu().translate(cle));
    }

    /**
     * À appeler avant l'action qui déclenche l'événement.
     */
    public <E extends Event> Ecoute<E> ecouter(Class<E> type) {
        Ecoute<E> ecoute = new Ecoute<>(this.plugin, this.serveur, type);
        this.ecoutes.add(ecoute);
        return ecoute;
    }

    public void attendre(String quoi, int secondes, Callable<Boolean> condition) {
        this.serveur.attendre(quoi, secondes, condition);
    }

    public void laisserPasser(int secondes) {
        this.serveur.pause(secondes * 1000L);
    }

    public <T> T surServeur(Callable<T> action) {
        return this.serveur.executer(action);
    }

    Messages messages() {
        return this.messages;
    }

    public static void verifier(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    void verifierEnCours() {
        if (this.jeu().isState(StateGame.END)) {
            throw new AssertionError("La partie est déjà gagnée : ajoute un camp adverse à la composition, "
                    + "un Loup-Garou par exemple");
        }
    }

    /**
     * Remet le serveur au lobby, avec une partie et des réglages neufs.
     */
    void terminer() {
        this.surServeur(() -> {
            this.ecoutes.forEach(Ecoute::arreter);
            HandlerList.unregisterAll(this.interventions);
            WereWolfAPI ancienne = this.jeu();
            if (ancienne.isState(StateGame.LOBBY)) {
                return null; // le test n'a pas démarré de partie
            }
            // stopGame() seul laisserait tourner la boucle de l'ancienne partie.
            this.commandeAdmin("werewolf.commands.admin.stop.command");
            verifier(this.jeu() != ancienne, "La partie ne s'est pas arrêtée");
            return null;
        });
        this.regler(config -> this.restaurations.forEach(restauration -> restauration.accept(config)));
    }
}
