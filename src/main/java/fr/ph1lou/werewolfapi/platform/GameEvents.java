package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.addons.IAddonGuard;
import fr.ph1lou.werewolfapi.annotations.GameEventHandler;
import fr.ph1lou.werewolfapi.annotations.RequireAbility;
import fr.ph1lou.werewolfapi.annotations.RequireAlive;
import fr.ph1lou.werewolfapi.annotations.RequireOwner;
import fr.ph1lou.werewolfapi.annotations.RequirePower;
import fr.ph1lou.werewolfapi.enums.HandlerPriority;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitServer;
import fr.ph1lou.werewolfapi.platform.bukkit.EventBridges;
import fr.ph1lou.werewolfapi.role.interfaces.IPower;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * Envoi et écoute des événements.
 */
public final class GameEvents {

    private GameEvents() {
    }

    /**
     * Envoie l'événement à tous ses écouteurs, dans l'ordre des priorités, avant de rendre la main. Sans effet une
     * fois WereWolfPlugin désactivé.
     *
     * @return l'événement reçu, pour lire ce que les écouteurs y ont changé
     */
    public static <E extends GameEvent> E call(@NotNull E event) {
        if (BukkitServer.isPluginEnabled()) {
            GameEventBus.call(event);
        }
        return event;
    }

    /**
     * Enregistre toutes les méthodes {@link GameEventHandler} de l'écouteur. Une méthode peut demander un événement du
     * jeu ({@link GameEvent}) ou un événement du serveur ({@code fr.ph1lou.werewolfapi.platform.events}).
     *
     * <p>Les gardes {@link RequireAbility}, {@link RequireAlive}, {@link RequirePower} et {@link RequireOwner} sont
     * appliquées avant chaque appel. Une méthode mal déclarée est signalée dans la console et n'est pas enregistrée.</p>
     */
    public static void register(@NotNull GameListener listener) {
        Set<Method> methods;
        try {
            // Les méthodes publiques, héritées comprises, puis celles de la classe, même privées.
            methods = new LinkedHashSet<>(Arrays.asList(listener.getClass().getMethods()));
            methods.addAll(Arrays.asList(listener.getClass().getDeclaredMethods()));
        } catch (NoClassDefFoundError e) {
            // Dépendance facultative absente : signalée, sans exception.
            GameServer.getLogger().severe("[WereWolfPlugin] Failed to register events for "
                    + listener.getClass().getName() + " because " + e.getMessage() + " does not exist.");
            return;
        }
        for (Method method : methods) {
            if (!method.isBridge() && method.isAnnotationPresent(GameEventHandler.class)) {
                register(listener, method);
            }
        }
    }

    private static void register(GameListener listener, Method method) {
        String name = listener.getClass().getName() + "#" + method.getName();
        Class<?>[] parameters = method.getParameterTypes();
        boolean gameEvent = parameters.length == 1 && GameEvent.class.isAssignableFrom(parameters[0]);

        if (parameters.length != 1 || !gameEvent && !EventBridges.isServerEvent(parameters[0])) {
            GameServer.getLogger().severe("[WereWolfPlugin] Invalid event handler signature: " + method.toGenericString()
                    + "; it must have exactly one parameter, an event.");
            return;
        }
        if (gameEvent && Modifier.isAbstract(parameters[0].getModifiers())) {
            GameServer.getLogger().severe("[WereWolfPlugin] " + name + " will never be called: "
                    + parameters[0].getName() + " is abstract.");
            return;
        }

        boolean isRole = listener instanceof IRole;
        if (!isRole && (method.isAnnotationPresent(RequireAbility.class) || method.isAnnotationPresent(RequireAlive.class))) {
            GameServer.getLogger().warning("[WereWolfPlugin] @RequireAbility/@RequireAlive used on a non-role listener "
                    + name + "; guard annotations are ignored.");
        }
        if (method.isAnnotationPresent(RequirePower.class) && !(listener instanceof IPower)) {
            GameServer.getLogger().warning("[WereWolfPlugin] @RequirePower used on a non-IPower listener "
                    + name + "; guard annotation is ignored.");
        }
        if (method.isAnnotationPresent(RequireOwner.class) && !isRole) {
            GameServer.getLogger().severe("[WereWolfPlugin] @RequireOwner used on a non-role listener "
                    + name + "; this handler is not registered.");
            return;
        }

        HandlerExecutor executor;
        try {
            executor = new GuardedExecutor(method);
        } catch (IllegalArgumentException e) {
            GameServer.getLogger().severe("[WereWolfPlugin] Invalid @RequireOwner on " + name + ": " + e.getMessage()
                    + "; this handler is not registered.");
            return;
        }

        IAddonGuard addonGuard = BukkitServer.getAddonGuard();
        if (addonGuard != null) {
            executor = addonGuard.guard(listener, method, executor);
        }

        GameEventHandler handler = method.getAnnotation(GameEventHandler.class);
        if (gameEvent) {
            GameEventBus.register(listener, parameters[0], handler.priority(), handler.ignoreCancelled(), executor);
        } else {
            EventBridges.listen(listener, parameters[0], handler.priority(), handler.ignoreCancelled(), executor);
        }
    }

    /**
     * Écoute un seul événement du jeu, sans méthode annotée.
     *
     * @param owner à donner à {@link #unregister} pour arrêter
     */
    public static <E extends GameEvent> void listen(@NotNull GameListener owner, @NotNull Class<E> type,
                                                    @NotNull HandlerPriority priority, boolean ignoreCancelled,
                                                    @NotNull Consumer<? super E> action) {
        GameEventBus.register(owner, type, priority, ignoreCancelled, (listener, event) -> action.accept(type.cast(event)));
    }

    /**
     * L'écouteur ne reçoit plus aucun événement. Sans effet s'il n'écoutait pas.
     */
    public static void unregister(@NotNull GameListener listener) {
        GameEventBus.unregister(listener);
        EventBridges.unregister(listener);
    }

    /**
     * @return les écouteurs de ce type qui reçoivent des événements, chacun une seule fois
     */
    public static <L> List<L> getListeners(@NotNull Class<L> type) {
        Set<Object> listeners = Collections.newSetFromMap(new IdentityHashMap<>());
        GameEventBus.addListeners(listeners);
        EventBridges.addListeners(listeners);
        return listeners.stream().filter(type::isInstance).map(type::cast).collect(Collectors.toCollection(ArrayList::new));
    }
}
