package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import org.jetbrains.annotations.Nullable;

/**
 * Mort d'un joueur vue par le serveur, avant toute décision du jeu. Pour les morts de la partie, voir
 * {@code fr.ph1lou.werewolfapi.events.game.life_cycle}.
 */
public interface PlayerKilledEvent extends PlayerEvent {

    /**
     * @return le joueur qui l'a tué, ou null
     */
    @Nullable
    OnlinePlayer getKiller();

    void keepInventory();

    void keepLevel();

    /**
     * Le serveur n'annonce pas la mort.
     */
    void hideMessage();
}
