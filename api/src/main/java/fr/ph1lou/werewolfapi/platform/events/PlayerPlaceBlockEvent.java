package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.GameBlock;

/**
 * Un joueur pose un bloc, déjà en place.
 */
public interface PlayerPlaceBlockEvent extends PlayerEvent, CancellableEvent {

    GameBlock getBlock();
}
