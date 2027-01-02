package fr.ph1lou.werewolfapi.platform.events;

/**
 * Un joueur est téléporté.
 */
public interface PlayerTeleportationEvent extends PlayerEvent, CancellableEvent {

    boolean isNetherPortal();

    boolean isEndPortal();
}
