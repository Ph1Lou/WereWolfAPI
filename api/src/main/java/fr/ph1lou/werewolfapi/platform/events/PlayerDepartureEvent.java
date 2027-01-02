package fr.ph1lou.werewolfapi.platform.events;

import org.jetbrains.annotations.Nullable;

/**
 * Un joueur quitte le serveur.
 */
public interface PlayerDepartureEvent extends PlayerEvent {

    /**
     * @param message annoncé à tous les joueurs, null pour ne rien annoncer
     */
    void setMessage(@Nullable String message);
}
