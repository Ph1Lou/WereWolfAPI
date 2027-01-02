package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.GameBlock;

/**
 * Un four commence à brûler un combustible.
 */
public interface FurnaceIgniteEvent extends CancellableEvent {

    GameBlock getBlock();
}
