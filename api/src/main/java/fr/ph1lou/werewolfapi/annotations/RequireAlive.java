package fr.ph1lou.werewolfapi.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Guards a {@link GameEventHandler} method so it is only
 * invoked when the owning {@link fr.ph1lou.werewolfapi.role.interfaces.IRole}'s
 * player is alive ({@code getPlayerWW().isState(StatePlayer.ALIVE) == true}).
 *
 * <p>This replaces the recurring boilerplate:
 * <pre>{@code
 * if (!getPlayerWW().isState(StatePlayer.ALIVE)) return;
 * }</pre>
 *
 * <p>The guard is applied by {@code GameEvents.register}; it only has an effect on
 * listeners that implement {@link fr.ph1lou.werewolfapi.role.interfaces.IRole}
 * (typically role classes extending {@code RoleImpl}). Using it on any other
 * listener has no effect and logs a warning at registration time.
 *
 * <p>Runs <b>after</b> the {@code ignoreCancelled} filter, so it composes
 * naturally with {@code @GameEventHandler(ignoreCancelled = true)}. It also composes
 * with {@link RequireAbility}: place both annotations to require an enabled
 * ability <em>and</em> an alive player (the most common combined guard).
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface RequireAlive {
}
