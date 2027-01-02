package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import org.jetbrains.annotations.NotNull;

/**
 * Items laissés par une entité qui meurt.
 */
public interface EntityDropsEvent {

    /**
     * Remplace chaque item d'un type par le même nombre d'items d'un autre.
     */
    void replaceDrops(@NotNull UniversalMaterial from, @NotNull UniversalMaterial to);
}
