package fr.ph1lou.werewolfapi.platform;

/**
 * Événement du jeu, à étendre pour créer le sien et à envoyer avec {@link GameEvents#call}. Pour qu'il puisse être
 * annulé, implémenter aussi {@link fr.ph1lou.werewolfapi.platform.events.CancellableEvent}.
 *
 * <p>Un événement n'est reçu que par les méthodes qui demandent exactement sa classe, sauf s'il porte
 * {@link fr.ph1lou.werewolfapi.annotations.SharedWithParent}.</p>
 */
public abstract class GameEvent {
}
