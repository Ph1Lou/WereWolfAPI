package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.List;

/**
 * Un joueur prend le résultat d'un craft.
 */
public interface PlayerCraftEvent extends PlayerEvent, CancellableEvent {

    /**
     * @return true si l'item fabriqué est de ce type
     */
    boolean isResult(@NotNull UniversalMaterial material);

    /**
     * @return l'item cliqué, null si le joueur n'a pas cliqué sur le résultat
     */
    @Nullable
    GameItem getCraftedItem();

    /**
     * Vide l'établi sans donner le résultat au joueur.
     *
     * @return ce qui reste des ingrédients une fois l'item fabriqué
     */
    List<GameItem> takeIngredients();
}
