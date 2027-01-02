package fr.ph1lou.werewolfapi.platform.events;

/**
 * Un joueur monte sur une entité.
 */
public interface PlayerRideEvent extends PlayerEvent, CancellableEvent {

    /**
     * @return vrai pour un cheval
     */
    boolean isHorse();
}
