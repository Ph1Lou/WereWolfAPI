package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameItem;
import org.jetbrains.annotations.NotNull;

/**
 * Items laissés par une entité qui meurt.
 */
public interface EntityDropsEvent {

    /**
     * @return le nom Bukkit de l'espèce de l'entité, par exemple {@code ENDERMAN}
     */
    String getEntityName();

    void clearDrops();

    void addDrop(@NotNull GameItem item);

    /**
     * Remplace chaque item d'un type par le même nombre d'items d'un autre.
     */
    void replaceDrops(@NotNull UniversalMaterial from, @NotNull UniversalMaterial to);
}
