package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.GameBlock;

/**
 * Un joueur casse un bloc, encore en place.
 */
public interface PlayerBreakBlockEvent extends PlayerEvent, CancellableEvent {

    GameBlock getBlock();

    /**
     * @return l'expérience que donnera le bloc
     */
    int getExperience();
}
