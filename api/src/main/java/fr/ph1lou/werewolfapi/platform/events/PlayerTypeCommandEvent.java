package fr.ph1lou.werewolfapi.platform.events;

/**
 * Un joueur tape une commande, qui n'est pas encore exécutée.
 */
public interface PlayerTypeCommandEvent extends PlayerEvent, CancellableEvent {

    /**
     * @return la ligne entière, avec le « / »
     */
    String getLine();
}
