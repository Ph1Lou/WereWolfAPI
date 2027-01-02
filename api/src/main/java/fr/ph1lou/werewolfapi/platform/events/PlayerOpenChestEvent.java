package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.Position;

/**
 * Un joueur ouvre un coffre simple.
 */
public interface PlayerOpenChestEvent extends PlayerEvent, CancellableEvent {

    Position getPosition();
}
