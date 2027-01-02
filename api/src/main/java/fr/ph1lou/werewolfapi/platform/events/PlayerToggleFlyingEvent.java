package fr.ph1lou.werewolfapi.platform.events;

/**
 * Un joueur commence ou arrête de voler, en appuyant deux fois sur la touche de saut.
 */
public interface PlayerToggleFlyingEvent extends PlayerEvent, CancellableEvent {
}
