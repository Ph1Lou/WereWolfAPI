package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import org.jetbrains.annotations.NotNull;

/**
 * Un emplacement du monde. Toujours relu et modifié en direct : ce n'est pas une copie du bloc.
 */
public interface GameBlock {

    Position getPosition();

    /**
     * Compare seulement le type : avant la 1.13, les variantes d'un même type (couleur, essence) sont égales.
     */
    boolean is(@NotNull UniversalMaterial material);

    boolean isSolid();

    boolean isLiquid();

    void setType(@NotNull UniversalMaterial material);

    /**
     * @param physics false pour ne pas prévenir les blocs voisins (un feu ou un bloc suspendu reste en place)
     */
    void setType(@NotNull UniversalMaterial material, boolean physics);
}
