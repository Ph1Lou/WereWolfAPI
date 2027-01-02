package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.GameItem;
import org.jetbrains.annotations.Nullable;

/**
 * Un joueur clique sur une case d'un inventaire.
 */
public interface PlayerClickItemEvent extends PlayerEvent, CancellableEvent {

    /**
     * @return l'item de la case, null si elle est vide
     */
    @Nullable
    GameItem getItem();
}
