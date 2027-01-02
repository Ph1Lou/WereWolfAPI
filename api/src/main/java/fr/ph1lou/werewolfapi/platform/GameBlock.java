package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.enums.BannerColor;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import java.util.Collection;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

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
    Collection<GameItem> getDrops();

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

    /**
     * Pose un bloc orienté, sans prévenir les blocs voisins.
     *
     * @param typeName nom du bloc depuis la 1.13 (ex. OAK_STAIRS), traduit sur les versions précédentes
     * @param states   propriétés du bloc : facing, half, axis, hinge, open. Celles qui ne lui vont pas sont ignorées.
     * @return faux, sans rien changer, si ce bloc n'existe pas sur cette version
     */
    boolean setType(@NotNull String typeName, @NotNull Map<String, String> states);

    /**
     * Pose une bannière sur pied, ou de la laine de cette couleur si elle ne peut pas être posée.
     *
     * @param color null pour du blanc
     */
    void setBanner(@Nullable BannerColor color);

    default GameBlock getRelative(int x, int y, int z) {
        return this.getPosition().add(x, y, z).getBlock();
    }

    /**
     * Ajoute l'item au contenu de ce coffre.
     *
     * @return faux si ce bloc n'est pas un coffre
     */
    boolean addItem(@NotNull GameItem item);

    /**
     * @param line de 0 à 3. Sans effet si ce bloc n'est pas un panneau.
     */
    void setSignText(int line, @NotNull String text);

    /**
     * Avance la cuisson en cours, sans la terminer : c'est le serveur qui produit l'item.
     *
     * @return faux si ce bloc n'est pas un four, ou s'il est éteint
     */
    boolean speedUpFurnace(int ticks);
}
