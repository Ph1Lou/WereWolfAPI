package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.annotations.RequireAbility;
import fr.ph1lou.werewolfapi.annotations.RequireAlive;
import fr.ph1lou.werewolfapi.annotations.RequireOwner;
import fr.ph1lou.werewolfapi.annotations.RequirePower;
import fr.ph1lou.werewolfapi.enums.StatePlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.interfaces.IPower;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.UUID;

/**
 * Applique les gardes {@link RequireAbility}, {@link RequireAlive}, {@link RequirePower} puis {@link RequireOwner}
 * avant d'appeler la méthode. Les trois premières sont sans effet si l'écouteur n'est pas un {@link IRole}
 * ({@link IPower} pour la troisième).
 */
final class GuardedExecutor implements HandlerExecutor {

    private final Method method;
    private final boolean requireAbility;
    private final boolean requireAlive;
    private final boolean requirePower;
    /** Accesseur désignant le joueur concerné, null sans {@link RequireOwner}. */
    @Nullable
    private final Method ownerAccessor;

    /**
     * @throws IllegalArgumentException si {@link RequireOwner} désigne une méthode que l'événement n'a pas
     */
    GuardedExecutor(Method method) {
        this.method = method;
        this.method.setAccessible(true);
        this.requireAbility = method.isAnnotationPresent(RequireAbility.class);
        this.requireAlive = method.isAnnotationPresent(RequireAlive.class);
        this.requirePower = method.isAnnotationPresent(RequirePower.class);
        RequireOwner requireOwner = method.getAnnotation(RequireOwner.class);
        this.ownerAccessor = requireOwner == null ? null
                : findOwnerAccessor(method.getParameterTypes()[0], requireOwner.value());
    }

    private static Method findOwnerAccessor(Class<?> eventClass, String name) {
        Method accessor;
        try {
            accessor = eventClass.getMethod(name);
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException(eventClass.getName() + " has no public method " + name + "()");
        }
        Class<?> type = accessor.getReturnType();
        if (!IPlayerWW.class.isAssignableFrom(type) && !OnlinePlayer.class.isAssignableFrom(type) && !UUID.class.equals(type)) {
            throw new IllegalArgumentException(eventClass.getName() + "#" + name
                    + "() must return an IPlayerWW, an OnlinePlayer or a UUID, not " + type.getName());
        }
        accessor.setAccessible(true);
        return accessor;
    }

    private static boolean isAboutOwner(@Nullable Object concerned, IRole role) {
        if (concerned instanceof IPlayerWW) {
            return concerned.equals(role.getPlayerWW());
        }
        if (concerned instanceof OnlinePlayer) {
            return ((OnlinePlayer) concerned).getUniqueId().equals(role.getPlayerUUID());
        }
        return concerned != null && concerned.equals(role.getPlayerUUID());
    }

    @Override
    public void execute(GameListener listener, Object event) throws Throwable {
        if (this.requireAbility && listener instanceof IRole && !((IRole) listener).isAbilityEnabled()) {
            return;
        }
        if (this.requireAlive && listener instanceof IRole
                && !((IRole) listener).getPlayerWW().isState(StatePlayer.ALIVE)) {
            return;
        }
        if (this.requirePower && listener instanceof IPower && !((IPower) listener).hasPower()) {
            return;
        }
        try {
            if (this.ownerAccessor != null && !(listener instanceof IRole
                    && isAboutOwner(this.ownerAccessor.invoke(event), (IRole) listener))) {
                return;
            }
            this.method.invoke(listener, event);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
