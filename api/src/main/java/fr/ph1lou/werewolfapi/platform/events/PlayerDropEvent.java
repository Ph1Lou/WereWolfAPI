package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.GameItem;

/**
 * Un joueur jette un item.
 */
public interface PlayerDropEvent extends PlayerEvent, CancellableEvent {

    GameItem getItem();
}
