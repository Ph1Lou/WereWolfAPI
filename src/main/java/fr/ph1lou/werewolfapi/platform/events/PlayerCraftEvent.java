package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import org.jetbrains.annotations.NotNull;

/**
 * Un joueur prend le résultat d'un craft.
 */
public interface PlayerCraftEvent extends PlayerEvent, CancellableEvent {

    /**
     * @return true si l'item fabriqué est de ce type
     */
    boolean isResult(@NotNull UniversalMaterial material);
}
