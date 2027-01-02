package fr.ph1lou.werewolfapi.platform.events;

/**
 * Événement du serveur qui peut être empêché.
 */
public interface CancellableEvent {

    boolean isCancelled();

    void setCancelled(boolean cancelled);
}
