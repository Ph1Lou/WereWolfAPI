package fr.ph1lou.werewolftestkit;

import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.basekeys.TimerBase;
import fr.ph1lou.werewolfapi.enums.Category;
import fr.ph1lou.werewolfapi.enums.HandlerPriority;
import fr.ph1lou.werewolfapi.enums.StateGame;
import fr.ph1lou.werewolfapi.events.game.day_cycle.DayEvent;
import fr.ph1lou.werewolfapi.events.game.day_cycle.NightEvent;
import fr.ph1lou.werewolfapi.events.game.game_cycle.WinEvent;
import fr.ph1lou.werewolfapi.game.IConfiguration;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.platform.GameEvent;
import fr.ph1lou.werewolfapi.platform.GameEvents;
import fr.ph1lou.werewolfapi.platform.GameListener;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitAdapter;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.Bukkit;
import org.bukkit.Difficulty;
import org.bukkit.World;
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
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Une partie de test : on la configure, on la démarre, on joue, on vérifie.
 */
public final class PartieTest {

    private static final int DELAI_CARTE = 300;
    private static final int DELAI = 40;

    private final Plugin plugin;
    private final Serveur serveur;
    private final int nombreJoueurs;
    private final Map<String, Integer> composition = new LinkedHashMap<>();
    private final List<Consumer<IConfiguration>> restaurations = new ArrayList<>();
    private final Interventions interventions = new Interventions();
    private final Messages messages;
    private final Evenements evenements;

    PartieTest(Plugin plugin, Serveur serveur, Messages messages, Evenements evenements, int nombreJoueurs) {
        this.plugin = plugin;
        this.serveur = serveur;
        this.messages = messages;
        this.evenements = evenements;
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
     * L'API de la partie, à n'utiliser que dans {@link #surServeur} ou {@link #faire}.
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

    /**
     * Change un minuteur en secondes, une valeur, ou une option (1 pour l'activer, 0 pour la couper).
     */
    public PartieTest regler(String cle, int valeur) {
        return this.surServeur(() -> {
            Reglages reglages = Reglages.charger(api().getRegisterManager());
            return this.configurer(config -> {
                int avant = reglages.lire(config, cle);
                this.restaurations.add(c -> reglages.ecrire(c, cle, avant));
                reglages.ecrire(config, cle, valeur);
            });
        });
    }

    /**
     * Active un événement aléatoire à coup sûr. Les autres sont coupés.
     */
    public PartieTest evenementAleatoire(String cle) {
        return this.configurer(config -> config.setProbability(cle, 100));
    }

    /**
     * Fixe la graine du hasard de la partie juste avant qu'un événement soit traité.
     */
    public PartieTest fixerHasard(Class<? extends GameEvent> type, long graine) {
        return this.surServeur(() -> {
            GameEvents.listen(this.interventions, type, HandlerPriority.LOWEST, false,
                    event -> this.jeu().getRandom().setSeed(graine));
            return this;
        });
    }

    /**
     * Change ou annule un événement du plugin, comme le ferait un rôle.
     */
    public <E extends GameEvent> PartieTest modifier(Class<E> type, Consumer<E> action) {
        return this.surServeur(() -> {
            GameEvents.listen(this.interventions, type, HandlerPriority.NORMAL, false, action);
            return this;
        });
    }

    /**
     * Comme {@link #modifier}, pour un événement du serveur.
     */
    public <E extends Event> PartieTest modifierServeur(Class<E> type, Consumer<E> action) {
        return this.surServeur(() -> {
            Bukkit.getPluginManager().registerEvent(type, this.interventions, EventPriority.NORMAL, (listener, event) -> {
                if (type.isInstance(event)) {
                    action.accept(type.cast(event));
                }
            }, this.plugin);
            return this;
        });
    }

    private PartieTest configurer(Consumer<IConfiguration> reglage) {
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
        this.evenements.oublier();
        this.configurer(config -> {
            api().getRegisterManager().getRolesRegister().forEach(w -> config.setRole(w.getMetaDatas().key(), 0));
            api().getRegisterManager().getLoversRegister().forEach(w -> config.setLoverCount(w.getMetaDatas().key(), 0));
            api().getRegisterManager().getRandomEventsRegister().forEach(w -> config.setProbability(w.getMetaDatas().key(), 0));
        });
        this.regler(TimerBase.INVULNERABILITY, 0)
                .regler(TimerBase.PVP, 0)
                .regler(TimerBase.ROLE_DURATION, 3) // après le jour 1, que le plugin annonce une seconde après le départ
                .regler(TimerBase.DAY_DURATION, 3000) // les jours suivants ne viennent que de jour() et nuit()
                .regler(TimerBase.LOVER_DURATION, 5)
                .regler(TimerBase.WEREWOLF_LIST, 5)
                .regler(TimerBase.BORDER_BEGIN, 3600)
                .regler(TimerBase.AUTO_RESTART_DURATION, 3600);
    }

    /**
     * Un Village sans adversaire gagnerait dès la distribution des rôles : on lui ajoute un Loup-Garou.
     */
    void ajouterUnAdversaire() {
        boolean villageSeul = this.surServeur(() -> api().getRegisterManager().getRolesRegister().stream()
                .filter(w -> this.composition.containsKey(w.getMetaDatas().key()))
                .allMatch(w -> w.getMetaDatas().category() == Category.VILLAGER));
        if (villageSeul) {
            this.composition(RoleBase.WEREWOLF, 1);
        }
    }

    /**
     * Lance la partie et attend que chaque joueur ait son rôle.
     */
    public void demarrer() {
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
            monde(jeu).setDifficulty(Difficulty.PEACEFUL);
            this.commandeAdmin("werewolf.commands.admin.start.command");
            if (!jeu.isState(StateGame.TRANSPORTATION)) {
                throw new AssertionError("La partie n'a pas démarré, état : " + jeu.getState());
            }
            // L'Honneur de départ est tiré au sort entre -1 et 1.
            jeu.getPlayersWW().forEach(playerWW -> playerWW.modifyHonor(-playerWW.getHonor()));
            return null;
        });
        this.attendre("la distribution des rôles", 120, () -> this.jeu().isState(StateGame.END)
                || this.jeu().isState(StateGame.GAME) && monde(this.jeu()).getPVP());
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
        // En une seule fois : un échange de rôles entre deux lectures ferait manquer un joueur.
        return this.surServeur(() -> this.joueurs().stream()
                .filter(joueur -> joueur.role(r -> r.isKey(role)))
                .collect(Collectors.toList()));
    }

    public JoueurTest joueur(IPlayerWW playerWW) {
        return new JoueurTest(this, playerWW);
    }

    /**
     * Les rôles sont tirés au sort : on retrouve un joueur par son rôle.
     */
    public JoueurTest joueur(String role) {
        return this.joueurs(role).stream().findFirst()
                .orElseThrow(() -> new AssertionError("Personne n'a le rôle " + role));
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

    public void declencher(GameEvent event) {
        this.faire(() -> GameEvents.call(event));
    }

    /**
     * Le premier événement de ce type depuis le début du test, ou le prochain s'il n'y en a pas encore eu.
     */
    public <E> E attendre(Class<E> type) {
        return this.attendre(type, event -> true);
    }

    public <E> E attendre(Class<E> type, Predicate<E> filtre) {
        this.attendre(type.getSimpleName(), () -> this.recus(type).stream().anyMatch(filtre));
        return this.recus(type).stream().filter(filtre).findFirst().orElseThrow(IllegalStateException::new);
    }

    /**
     * Les événements de ce type depuis le début du test.
     */
    public <E> List<E> recus(Class<E> type) {
        return this.evenements.recus(type);
    }

    public void attendreVictoire(String camp) {
        String gagnant = this.attendre(WinEvent.class).getRole();
        verifier(gagnant.equals(camp), String.format("Victoire de %s au lieu de %s", gagnant, camp));
    }

    public void verifierPasDeVictoire() {
        verifier(this.recus(WinEvent.class).isEmpty(), "La partie est déjà finie");
    }

    /* ---------- Outils ---------- */

    /**
     * Le monde de la partie, pour ce que l'API ne permet pas.
     */
    public static World monde(WereWolfAPI jeu) {
        return BukkitAdapter.world(jeu.getMapManager().getGameWorld());
    }

    private void commandeAdmin(String cle) {
        Bukkit.getOnlinePlayers().iterator().next().performCommand("a " + this.jeu().translate(cle));
    }

    public void attendre(String quoi, Callable<Boolean> condition) {
        this.attendre(quoi, DELAI, condition);
    }

    public void attendre(String quoi, int secondes, Callable<Boolean> condition) {
        this.serveur.attendre(quoi, secondes, condition);
    }

    public void laisserPasser(int secondes) {
        this.serveur.pause(secondes * 1000L);
    }

    /**
     * Tout accès direct à l'API ou à Bukkit passe par ici.
     */
    public <T> T surServeur(Callable<T> action) {
        return this.serveur.executer(action);
    }

    /**
     * Comme {@link #surServeur}, quand il n'y a rien à rendre.
     */
    public void faire(Runnable action) {
        this.surServeur(() -> {
            action.run();
            return null;
        });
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
            HandlerList.unregisterAll(this.interventions);
            GameEvents.unregister(this.interventions);
            WereWolfAPI ancienne = this.jeu();
            if (ancienne.isState(StateGame.LOBBY)) {
                return null; // le test n'a pas démarré de partie
            }
            // stopGame() seul laisserait tourner la boucle de l'ancienne partie.
            this.commandeAdmin("werewolf.commands.admin.stop.command");
            verifier(this.jeu() != ancienne, "La partie ne s'est pas arrêtée");
            return null;
        });
        this.configurer(config -> this.restaurations.forEach(restauration -> restauration.accept(config)));
    }

    /**
     * Ce que le test change pendant la partie, retiré à la fin.
     */
    private static final class Interventions implements GameListener, Listener {
    }
}
