package fr.ph1lou.werewolfapi.platform;

/**
 * Appelle la méthode d'un écouteur avec l'événement qu'elle demande.
 */
@FunctionalInterface
public interface HandlerExecutor {

    void execute(GameListener listener, Object event) throws Throwable;
}
