package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameBlock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Un joueur clique dans le vide ou sur un bloc. Depuis la 1.9, un clic droit arrive une fois par main : voir {@link #isOffHand()}.
 */
public interface PlayerClickEvent extends PlayerEvent, CancellableEvent {

    /**
     * @return true pour un clic droit, dans le vide ou sur un bloc
     */
    boolean isRightClick();

    /**
     * @return le bloc visé par un clic droit, null dans tous les autres cas
     */
    @Nullable
    GameBlock getRightClickedBlock();

    /**
     * @return true si l'item utilisé est de ce type
     */
    boolean isItem(@NotNull UniversalMaterial material);

    /**
     * @return true pour la main secondaire, toujours false en 1.8
     */
    boolean isOffHand();
}
