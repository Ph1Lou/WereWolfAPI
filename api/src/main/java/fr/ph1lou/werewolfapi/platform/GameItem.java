package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Un item et sa quantité. Immuable : {@link #withAmount} renvoie un nouvel item. Il se crée avec
 * {@link UniversalMaterial#getStack()} ou {@link fr.ph1lou.werewolfapi.utils.ItemBuilder}.
 */
public interface GameItem {

    /**
     * @return le type, ou null s'il ne fait pas partie de {@link UniversalMaterial}. Avant la 1.13, les variantes d'un
     * même type (couleur d'une laine…) donnent toutes la première : voir {@link #isSimilar}
     */
    @Nullable
    UniversalMaterial getMaterial();

    /**
     * Compare seulement le type : avant la 1.13, les variantes d'un même type (couleur, essence) sont égales.
     */
    boolean is(@NotNull UniversalMaterial material);

    /**
     * @return le nom du type sur cette version du serveur
     */
    String getTypeName();

    int getAmount();

    GameItem withAmount(int amount);

    /**
     * @return le nom donné à l'item, ou null s'il n'en a pas
     */
    @Nullable
    String getDisplayName();

    /**
     * @return true si les deux items peuvent s'empiler : même type, même nom, mêmes enchantements
     */
    boolean isSimilar(@Nullable GameItem other);
}
