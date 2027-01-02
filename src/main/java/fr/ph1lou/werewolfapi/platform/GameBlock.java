package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import java.util.Collection;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

/**
 * Un emplacement du monde. Toujours relu et modifié en direct : ce n'est pas une copie du bloc.
 */
public interface GameBlock {

    /**
     * @return le coin du bloc, voir {@link #getCenter()}
     */
    Position getPosition();

    default Position getCenter() {
        return this.getPosition().add(0.5, 0.5, 0.5);
    }

    GameWorld getWorld();

    /**
     * @return ce que donnerait le bloc en le cassant à la main
     */
    Collection<ItemStack> getDrops();

    /**
     * Compare seulement le type : avant la 1.13, les variantes d'un même type (couleur, essence) sont égales.
     */
    boolean is(@NotNull UniversalMaterial material);

    boolean isIn(@NotNull BlockGroup group);

    /**
     * @return le nom du type sur cette version du serveur, pour savoir si le bloc a changé entre-temps
     */
    String getTypeName();

    boolean isSolid();

    boolean isLiquid();

    void setType(@NotNull UniversalMaterial material);

    /**
     * @param physics false pour ne pas prévenir les blocs voisins (un feu ou un bloc suspendu reste en place)
     */
    void setType(@NotNull UniversalMaterial material, boolean physics);
}
