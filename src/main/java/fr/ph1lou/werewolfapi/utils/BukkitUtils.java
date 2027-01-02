package fr.ph1lou.werewolfapi.utils;

import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.annotations.GameEventHandler;
import fr.ph1lou.werewolfapi.annotations.RequireAbility;
import fr.ph1lou.werewolfapi.annotations.RequireAlive;
import fr.ph1lou.werewolfapi.annotations.RequirePower;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.platform.bukkit.EventBridges;
import fr.ph1lou.werewolfapi.role.interfaces.IPower;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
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

        int idSchedule = Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin) api, runnable, delay);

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
     * annotated with {@link RequireAbility}, {@link RequireAlive} or
     * {@link RequirePower}, every {@code @EventHandler} of that listener is
     * registered through a dedicated {@link GuardedEventExecutor} that applies
     * the guards before invoking the method. The same path is used when at least
     * one method is annotated with {@link GameEventHandler}, which Bukkit does
     * not know. Otherwise the standard Bukkit
     * {@code registerEvents} path is used, so there is zero behavior change for
     * listeners that do not use the guard annotations.
     *
     * @param listener the listener
     */
    public static void registerListener(@NotNull Listener listener) {
        GetWereWolfAPI api = Bukkit.getServer().getServicesManager().load(GetWereWolfAPI.class);
        if (api == null) {
            throw new RuntimeException("WereWolfPlugin not loaded");
        }
        Plugin plugin = (Plugin) api;

        boolean isRole = listener instanceof IRole;
        boolean isPower = listener instanceof IPower;
        // Comme Bukkit : les méthodes publiques, héritées comprises, puis celles de la classe, même privées.
        Set<Method> methods = new LinkedHashSet<>(Arrays.asList(listener.getClass().getMethods()));
        methods.addAll(Arrays.asList(listener.getClass().getDeclaredMethods()));
        boolean hasGuards = false;
        boolean hasGameHandlers = false;

        for (Method method : methods) {
            boolean gameHandler = method.isAnnotationPresent(GameEventHandler.class);
            if (!(gameHandler || method.isAnnotationPresent(EventHandler.class)) || method.isBridge()) {
                continue;
            }
            hasGameHandlers |= gameHandler;
            boolean requireAbility = method.isAnnotationPresent(RequireAbility.class);
            boolean requireAlive = method.isAnnotationPresent(RequireAlive.class);
            boolean requirePower = method.isAnnotationPresent(RequirePower.class);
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

        if (!hasGameHandlers && (!hasGuards || (!isRole && !isPower))) {
            Bukkit.getPluginManager().registerEvents(listener, plugin);
            return;
        }

        for (Method method : methods) {
            if (!method.isBridge()) {
                registerHandler(listener, method, plugin);
            }
        }
    }

    /**
     * Enregistre une méthode {@code @GameEventHandler} ou {@code @EventHandler}. Les autres sont ignorées.
     */
    private static void registerHandler(Listener listener, Method method, Plugin plugin) {
        GameEventHandler gameHandler = method.getAnnotation(GameEventHandler.class);
        EventHandler bukkitHandler = method.getAnnotation(EventHandler.class);
        if (gameHandler == null && bukkitHandler == null) {
            return;
        }

        Class<?>[] params = method.getParameterTypes();
        EventBridges.Bridge<?> bridge = params.length == 1 ? EventBridges.get(params[0]) : null;
        if (params.length != 1 || (bridge == null && !Event.class.isAssignableFrom(params[0]))) {
            Bukkit.getLogger().warning("[WereWolfPlugin] " + listener.getClass().getName() + "#" + method.getName()
                    + " is not a valid event handler: it must have exactly one parameter, an event.");
            return;
        }

        Class<? extends Event> eventClass = bridge == null ? params[0].asSubclass(Event.class) : bridge.getSource();
        EventPriority priority = gameHandler == null
                ? bukkitHandler.priority()
                : EventPriority.valueOf(gameHandler.priority().name());
        boolean ignoreCancelled = gameHandler == null
                ? bukkitHandler.ignoreCancelled()
                : gameHandler.ignoreCancelled();

        Bukkit.getPluginManager().registerEvent(eventClass, listener, priority,
                new GuardedEventExecutor(method, bridge), plugin, ignoreCancelled);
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
        int schedulerId = Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin) api, runnable, delay, period);
        game.addScheduleId(schedulerId);
        return schedulerId;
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
