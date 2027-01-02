package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Le résultat d'un craft va s'afficher dans la table ou l'inventaire.
 */
public interface CraftPreviewEvent {

    /**
     * @return true si le résultat est de l'un de ces types, false s'il n'y a pas de résultat
     */
    boolean isResult(@NotNull UniversalMaterial... materials);

    /**
     * @return le type du résultat, ou null si les items posés ne donnent rien ou un item inconnu de l'API
     */
    @Nullable
    UniversalMaterial getResultType();

    /**
     * @param result le résultat proposé, null pour empêcher le craft
     */
    void setResult(@Nullable GameItem result);

    /**
     * @return vrai si le résultat est cet item sans nom ni enchantement, variante comprise
     */
    boolean isExactResult(@NotNull UniversalMaterial material);
}
