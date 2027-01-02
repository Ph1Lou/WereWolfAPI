package fr.ph1lou.werewolfapi.platform.events;

import org.jetbrains.annotations.NotNull;

/**
 * Un joueur demande à entrer sur le serveur : il n'est pas encore connecté et ne peut recevoir aucun message.
 */
public interface PlayerConnectionEvent extends PlayerEvent {

    /**
     * Refuse l'entrée.
     */
    void deny(@NotNull String reason);
}
