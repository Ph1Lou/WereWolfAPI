package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.Position;
import org.jetbrains.annotations.NotNull;

/**
 * Un joueur réapparaît après sa mort.
 */
public interface PlayerRespawningEvent extends PlayerEvent {

    void setPosition(@NotNull Position position);
}
