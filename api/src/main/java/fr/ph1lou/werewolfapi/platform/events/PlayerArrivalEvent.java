package fr.ph1lou.werewolfapi.platform.events;

import org.jetbrains.annotations.Nullable;

/**
 * Un joueur arrive sur le serveur.
 */
public interface PlayerArrivalEvent extends PlayerEvent {

    /**
     * @param message annoncé à tous les joueurs, null pour ne rien annoncer
     */
    void setMessage(@Nullable String message);
}
