package fr.ph1lou.werewolfapi.utils;

import fr.ph1lou.werewolfapi.annotations.RequireAbility;
import fr.ph1lou.werewolfapi.annotations.RequireAlive;
import fr.ph1lou.werewolfapi.annotations.RequireOwner;
import fr.ph1lou.werewolfapi.annotations.RequirePower;
import fr.ph1lou.werewolfapi.enums.StatePlayer;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.bukkit.EventBridges;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.interfaces.IPower;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import org.bukkit.entity.Entity;
import org.bukkit.event.Event;
import org.bukkit.event.EventException;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.UUID;

/**
 * {@link EventExecutor} that applies the {@link RequireAbility} /
 * {@link RequireAlive} / {@link RequirePower} / {@link RequireOwner} guards before delegating to the
 * wrapped {@code @EventHandler} or {@code @GameEventHandler} method.
 *
 * <p>Each guard only applies when the listener implements the matching
 * interface ({@link IRole} for ability/alive, {@link IPower} for power). The
 * owning {@link BukkitUtils#registerListener} makes sure this executor is only
 * used for guarded methods on listeners that support at least one guard, so the
 * casts are always valid in practice; the {@code instanceof} checks are kept as
 * defensive no-op fallbacks.
 *
 * <p>Execution order for a guarded handler is therefore:
 * <ol>
 *   <li>Bukkit's {@code ignoreCancelled} filter (handled by {@code RegisteredListener})</li>
 *   <li>{@link RequireAbility} check ({@code isAbilityEnabled()})</li>
 *   <li>{@link RequireAlive} check ({@code getPlayerWW().isState(StatePlayer.ALIVE)})</li>
 *   <li>{@link RequirePower} check ({@code hasPower()})</li>
 *   <li>{@link RequireOwner} check (the event is about {@code getPlayerWW()})</li>
 *   <li>the handler method body</li>
 * </ol>
 * This exactly mirrors the manual early-return guards it replaces.
 */
public class GuardedEventExecutor implements EventExecutor {

    private final Method method;
    private final Class<?> eventClass;
    @Nullable
    private final EventBridges.Bridge<?> bridge;
    private final boolean requireAbility;
    private final boolean requireAlive;
    private final boolean requirePower;
    /** Accesseur désignant le joueur concerné, {@code null} sans {@link RequireOwner}. */
    private final Method ownerAccessor;

    /**
     * @throws IllegalArgumentException si {@link RequireOwner} désigne une méthode que l'événement n'a pas
     */
    public GuardedEventExecutor(Method method) {
        this(method, null);
    }

    /**
     * @param bridge construit le paramètre de la méthode à partir de l'événement Bukkit, null si c'est l'événement lui-même
     */
    public GuardedEventExecutor(Method method, @Nullable EventBridges.Bridge<?> bridge) {
        this.method = method;
        this.bridge = bridge;
        this.method.setAccessible(true);
        this.eventClass = method.getParameterTypes()[0];
        this.requireAbility = method.isAnnotationPresent(RequireAbility.class);
        this.requireAlive = method.isAnnotationPresent(RequireAlive.class);
        this.requirePower = method.isAnnotationPresent(RequirePower.class);
        RequireOwner requireOwner = method.getAnnotation(RequireOwner.class);
        this.ownerAccessor = requireOwner == null ? null : findOwnerAccessor(this.eventClass, requireOwner.value());
    }

    private static Method findOwnerAccessor(Class<?> eventClass, String name) {
        Method accessor;
        try {
            accessor = eventClass.getMethod(name);
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException(eventClass.getName() + " has no public method " + name + "()");
        }
        Class<?> type = accessor.getReturnType();
        if (!IPlayerWW.class.isAssignableFrom(type) && !OnlinePlayer.class.isAssignableFrom(type)
                && !UUID.class.equals(type) && !Entity.class.isAssignableFrom(type)) {
            throw new IllegalArgumentException(eventClass.getName() + "#" + name
                    + "() must return an IPlayerWW, an OnlinePlayer, a UUID or an entity, not " + type.getName());
        }
        accessor.setAccessible(true);
        return accessor;
    }

    private boolean isAboutOwner(IRole role, Object event) throws IllegalAccessException, InvocationTargetException {
        Object concerned = this.ownerAccessor.invoke(event);
        if (concerned instanceof IPlayerWW) {
            return concerned.equals(role.getPlayerWW());
        }
        if (concerned instanceof OnlinePlayer) {
            return ((OnlinePlayer) concerned).getUniqueId().equals(role.getPlayerUUID());
        }
        if (concerned instanceof Entity) {
            return ((Entity) concerned).getUniqueId().equals(role.getPlayerUUID());
        }
        return concerned != null && concerned.equals(role.getPlayerUUID());
    }

    @Override
    public void execute(Listener listener, Event event) throws EventException {
        // Une HandlerList est partagée par toute une famille d'événements (EntityDamageEvent et
        // EntityDamageByEntityEvent…) : Bukkit transmet aussi ceux qui ne sont pas du type attendu.
        Object argument = this.bridge == null ? event : this.bridge.adapt(event);
        if (!this.eventClass.isInstance(argument)) {
            return;
        }
        if (this.requireAbility && listener instanceof IRole
                && !((IRole) listener).isAbilityEnabled()) {
            return;
        }
        if (this.requireAlive && listener instanceof IRole
                && !((IRole) listener).getPlayerWW().isState(StatePlayer.ALIVE)) {
            return;
        }
        if (this.requirePower && listener instanceof IPower
                && !((IPower) listener).hasPower()) {
            return;
        }
        try {
            if (this.ownerAccessor != null && !(listener instanceof IRole
                    && this.isAboutOwner((IRole) listener, argument))) {
                return;
            }
            this.method.invoke(listener, argument);
        } catch (InvocationTargetException e) {
            throw new EventException(e.getCause());
        } catch (IllegalAccessException e) {
            throw new EventException(e);
        }
    }
}
