package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;

/**
 * Un joueur fait un clic droit sur un autre. Depuis la 1.9, il arrive une fois par main : voir {@link #isOffHand()}.
 */
public interface PlayerClickPlayerEvent extends PlayerEvent, CancellableEvent {

    /**
     * @return le joueur visé
     */
    OnlinePlayer getTarget();

    /**
     * @return true pour la main secondaire, toujours false en 1.8
     */
    boolean isOffHand();
}
