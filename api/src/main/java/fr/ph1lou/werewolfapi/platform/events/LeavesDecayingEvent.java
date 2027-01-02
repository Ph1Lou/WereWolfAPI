package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.GameBlock;

/**
 * Des feuilles disparaissent, faute de tronc à proximité.
 */
public interface LeavesDecayingEvent extends CancellableEvent {

    GameBlock getBlock();
}
