package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.Position;
import org.jetbrains.annotations.Nullable;

/**
 * Un joueur bouge ou tourne la tête. Très fréquent : sortir au plus vite de la méthode qui l'écoute.
 */
public interface PlayerMovementEvent extends PlayerEvent, CancellableEvent {

    Position getFrom();

    /**
     * @return la destination, ou null si le serveur n'en donne pas
     */
    @Nullable
    Position getTo();
}
