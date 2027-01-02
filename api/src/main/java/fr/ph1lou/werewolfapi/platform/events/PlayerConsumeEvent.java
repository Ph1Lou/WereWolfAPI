package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.PotionDose;
import org.jetbrains.annotations.NotNull;
import java.util.List;

/**
 * Un joueur finit de manger ou de boire.
 */
public interface PlayerConsumeEvent extends PlayerEvent, CancellableEvent {

    /**
     * Compare seulement le type : avant la 1.13, une pomme d'or enchantée est aussi une {@code GOLDEN_APPLE}.
     */
    boolean isItem(@NotNull UniversalMaterial material);

    /**
     * Compare aussi la variante et les métadonnées : vrai seulement pour un item ordinaire, ni renommé ni modifié.
     */
    boolean isExactly(@NotNull UniversalMaterial material);

    /**
     * @return true si l'item se mange (une potion se boit)
     */
    boolean isEdible();

    GameItem getItem();

    /**
     * @return les effets si l'item est une potion, sinon une liste vide
     */
    List<PotionDose> getPotionEffects();
}
