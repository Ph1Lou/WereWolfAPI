package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import org.jetbrains.annotations.NotNull;

/**
 * Un projectile est lancé, par un joueur ou non.
 */
public interface ThrownItemEvent extends CancellableEvent {

    /**
     * @return vrai si le projectile est cet item : {@link UniversalMaterial#EGG} ou {@link UniversalMaterial#SNOWBALL}
     */
    boolean isItem(@NotNull UniversalMaterial material);
}
