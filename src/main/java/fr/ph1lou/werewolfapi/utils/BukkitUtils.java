package fr.ph1lou.werewolfapi.utils;

import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.addons.IAddonGuard;
import fr.ph1lou.werewolfapi.annotations.RequireAbility;
import fr.ph1lou.werewolfapi.annotations.RequireAlive;
import fr.ph1lou.werewolfapi.annotations.RequireOwner;
import fr.ph1lou.werewolfapi.annotations.RequirePower;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.role.interfaces.IPower;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventException;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BukkitUtils {


    /**
     * Schedule Sync delayed Task
     *
     * @param runnable the task
     * @param delay    the delay
     * @return the task id
     */
    public static int scheduleSyncDelayedTask(WereWolfAPI game, @NotNull Runnable runnable, long delay) {

        GetWereWolfAPI api = Bukkit.getServer().getServicesManager().load(GetWereWolfAPI.class);
        if (api == null) {
            throw new RuntimeException("WereWolfPlugin not loaded");
        }

        int idSchedule = Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin) api, guard(runnable), delay);

        game.addScheduleId(idSchedule);
        return idSchedule;
    }

    /**
     * Schedule Sync delayed Task (1 tick)
     *
     * @param runnable the task
     * @return task id
     */
    public static int scheduleSyncDelayedTask(WereWolfAPI game, @NotNull Runnable runnable) {
        return scheduleSyncDelayedTask(game, runnable, 1);
    }

    /**
     * Register Bukkit Listener
     *
     * <p>This is the single registration chokepoint for the plugin (roles,
     * configs, scenarios, timers, random events, lovers and core listeners all
     * go through here). When a listener implements {@link IRole} or
     * {@link IPower} and at least one of its {@code @EventHandler} methods is
     * annotated with {@link RequireAbility}, {@link RequireAlive},
     * {@link RequirePower} or {@link RequireOwner}, every {@code @EventHandler} of that listener is
     * registered through a dedicated {@link GuardedEventExecutor} that applies
     * the guards before invoking the method. Otherwise the standard Bukkit
     * {@code registerEvents} path is used, so there is zero behavior change for
     * listeners that do not use the guard annotations.
     *
     * <p>Listeners declared by an addon are always registered method by method:
     * the plugin wraps each of them (see {@link IAddonGuard}) to
     * attribute errors and slow calls to the addon. Priority and
     * {@code ignoreCancelled} are left untouched.
     *
     * <p>A handler whose {@link RequireOwner} is invalid (no such accessor on the
     * event, or listener which is not an {@link IRole}) is not registered.
     *
     * @param listener the listener
     */
    public static void registerListener(@NotNull Listener listener) {
        GetWereWolfAPI api = Bukkit.getServer().getServicesManager().load(GetWereWolfAPI.class);
        if (api == null) {
            throw new RuntimeException("WereWolfPlugin not loaded");
        }
        Plugin plugin = (Plugin) api;

        IAddonGuard addonGuard = addonGuard();
        boolean isolated = addonGuard != null && addonGuard.isAddon(listener.getClass());
        boolean isRole = listener instanceof IRole;
        boolean isPower = listener instanceof IPower;
        // Comme Bukkit : les méthodes publiques, héritées comprises, puis celles de la classe, même privées.
        Set<Method> methods;
        try {
            methods = new LinkedHashSet<>(Arrays.asList(listener.getClass().getMethods()));
            methods.addAll(Arrays.asList(listener.getClass().getDeclaredMethods()));
        } catch (NoClassDefFoundError e) {
            // Comme Bukkit : une classe absente (dépendance facultative…) est signalée, sans exception.
            Bukkit.getLogger().severe("[WereWolfPlugin] Failed to register events for "
                    + listener.getClass().getName() + " because " + e.getMessage() + " does not exist.");
            return;
        }
        boolean hasGuards = false;
        boolean hasOwnerGuard = false;

        for (Method method : methods) {
            if (!method.isAnnotationPresent(EventHandler.class) || method.isBridge()) {
                continue;
            }
            boolean requireAbility = method.isAnnotationPresent(RequireAbility.class);
            boolean requireAlive = method.isAnnotationPresent(RequireAlive.class);
            boolean requirePower = method.isAnnotationPresent(RequirePower.class);
            hasOwnerGuard |= method.isAnnotationPresent(RequireOwner.class);
            if (requireAbility || requireAlive || requirePower) {
                hasGuards = true;
                if ((requireAbility || requireAlive) && !isRole) {
                    Bukkit.getLogger().warning("[WereWolfPlugin] @RequireAbility/@RequireAlive "
                            + "used on a non-role listener "
                            + listener.getClass().getName() + "#" + method.getName()
                            + "; guard annotations are ignored.");
                }
                if (requirePower && !isPower) {
                    Bukkit.getLogger().warning("[WereWolfPlugin] @RequirePower "
                            + "used on a non-IPower listener "
                            + listener.getClass().getName() + "#" + method.getName()
                            + "; guard annotation is ignored.");
                }
            }
        }

        if (!isolated && !hasOwnerGuard && (!hasGuards || (!isRole && !isPower))) {
            Bukkit.getPluginManager().registerEvents(listener, plugin);
            return;
        }

        for (Method method : methods) {
            if (!method.isAnnotationPresent(EventHandler.class) || method.isBridge()) {
                continue;
            }
            Class<?>[] params = method.getParameterTypes();
            if (params.length != 1 || !Event.class.isAssignableFrom(params[0])) {
                Bukkit.getLogger().severe("[WereWolfPlugin] Invalid @EventHandler signature: "
                        + method.toGenericString());
                continue;
            }

            EventHandler handler = method.getAnnotation(EventHandler.class);
            @SuppressWarnings("unchecked")
            Class<? extends Event> eventClass = (Class<? extends Event>) params[0];

            boolean requireOwner = method.isAnnotationPresent(RequireOwner.class);
            if (requireOwner && !isRole) {
                Bukkit.getLogger().severe("[WereWolfPlugin] @RequireOwner used on a non-role listener "
                        + listener.getClass().getName() + "#" + method.getName()
                        + "; this handler is not registered.");
                continue;
            }

            EventExecutor executor;
            if (requireOwner
                    || method.isAnnotationPresent(RequireAbility.class)
                    || method.isAnnotationPresent(RequireAlive.class)
                    || method.isAnnotationPresent(RequirePower.class)) {
                try {
                    executor = new GuardedEventExecutor(method);
                } catch (IllegalArgumentException e) {
                    Bukkit.getLogger().severe("[WereWolfPlugin] Invalid @RequireOwner on "
                            + listener.getClass().getName() + "#" + method.getName()
                            + ": " + e.getMessage() + "; this handler is not registered.");
                    continue;
                }
            } else {
                final Method m = method;
                m.setAccessible(true);
                executor = (listenerRef, event) -> {
                    // Une HandlerList est partagée par toute une famille d'événements (EntityDamageEvent
                    // et EntityDamageByEntityEvent…) : ne garder que ceux du type attendu.
                    if (!eventClass.isInstance(event)) {
                        return;
                    }
                    try {
                        m.invoke(listenerRef, event);
                    } catch (InvocationTargetException e) {
                        throw new EventException(e.getCause());
                    } catch (IllegalAccessException e) {
                        throw new EventException(e);
                    }
                };
            }

            if (!isolated) {
                Bukkit.getPluginManager().registerEvent(
                        eventClass, listener, handler.priority(), executor, plugin, handler.ignoreCancelled());
                continue;
            }

            try {
                Bukkit.getPluginManager().registerEvent(eventClass, listener, handler.priority(),
                        addonGuard.guard(listener, method, executor), plugin, handler.ignoreCancelled());
            } catch (RuntimeException e) {
                // Événement abstrait ou sans getHandlerList() : les autres méthodes restent utilisables.
                Bukkit.getLogger().log(Level.SEVERE, "[WereWolfPlugin] Can't listen to the event of "
                        + method.toGenericString(), e);
            }
        }
    }


    /**
     * Schedule Sync Repeating Task
     *
     * @param runnable the task
     * @param delay    the initial delay
     * @param period   the period
     * @return the task id
     */
    public static int scheduleSyncRepeatingTask(WereWolfAPI game, @NotNull Runnable runnable, long delay, long period) {
        GetWereWolfAPI api = Bukkit.getServer().getServicesManager().load(GetWereWolfAPI.class);
        if (api == null) {
            throw new RuntimeException("WereWolfPlugin not loaded");
        }
        int schedulerId = Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin) api, guard(runnable), delay, period);
        game.addScheduleId(schedulerId);
        return schedulerId;
    }

    private static Runnable guard(Runnable task) {
        IAddonGuard addonGuard = addonGuard();
        return addonGuard == null ? task : addonGuard.guard(task);
    }

    @Nullable
    private static IAddonGuard addonGuard() {
        return Bukkit.getServer().getServicesManager().load(IAddonGuard.class);
    }

    /**
     * Dernière version mineure de 1.x prise en charge : valeur de repli si le format est inconnu.
     */
    private static final int LATEST_KNOWN_VERSION = 21;
    private static final Pattern VERSION_PATTERN = Pattern.compile("^(\\d+)\\.(\\d+)");
    private static int serverVersion = 0;

    /**
     * Renvoie un numéro de version comparable :
     * <ul>
     *     <li>{@code 1.x} (ex. 1.21.4) donne {@code x} (21) ;</li>
     *     <li>le numérotage par année de Minecraft (ex. 26.1) donne l'année (26), toujours supérieure à 21.</li>
     * </ul>
     */
    public static int loadServerVersion() {
        if (serverVersion == 0) {
            serverVersion = parseServerVersion(Bukkit.getBukkitVersion());
        }
        return serverVersion;
    }

    static int parseServerVersion(String versionString) {
        Matcher matcher = VERSION_PATTERN.matcher(versionString == null ? "" : versionString);

        if (matcher.find()) {
            int major = Integer.parseInt(matcher.group(1));
            int minor = Integer.parseInt(matcher.group(2));

            if (major == 1 && minor >= 8) {
                return minor;
            }
            if (major > LATEST_KNOWN_VERSION) {
                return major;
            }
        }

        Bukkit.getLogger().warning("[WereWolfPlugin] Failed to detect server version! " + versionString
                + "? Using 1." + LATEST_KNOWN_VERSION + " compatibility.");
        return LATEST_KNOWN_VERSION;
    }

}
