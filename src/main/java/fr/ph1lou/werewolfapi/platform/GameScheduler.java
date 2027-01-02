package fr.ph1lou.werewolfapi.platform;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Tâches qui ne dépendent pas de la partie en cours : elles continuent après sa fin. Pour une tâche liée à la partie,
 * utiliser {@link fr.ph1lou.werewolfapi.utils.BukkitUtils#scheduleSyncDelayedTask}, annulée quand elle s'arrête.
 *
 * <p>Les durées sont en ticks (20 par seconde).</p>
 */
public final class GameScheduler {

    private GameScheduler() {
    }

    private static Plugin plugin() {
        return (Plugin) GameServer.getWereWolfAPI();
    }

    /**
     * Exécute la tâche au prochain tick, sur le fil principal.
     */
    public static Task run(@NotNull Runnable runnable) {
        return of(Bukkit.getScheduler().runTask(plugin(), runnable).getTaskId());
    }

    public static Task runLater(@NotNull Runnable runnable, long delay) {
        return of(Bukkit.getScheduler().runTaskLater(plugin(), runnable, delay).getTaskId());
    }

    /**
     * Répète la tâche jusqu'à son annulation.
     *
     * @param action reçoit la tâche elle-même, pour pouvoir l'annuler
     */
    public static Task repeat(@NotNull Consumer<Task> action, long delay, long period) {
        BukkitRunnable runnable = new BukkitRunnable() {
            @Override
            public void run() {
                action.accept(this::cancel);
            }
        };
        return of(runnable.runTaskTimer(plugin(), delay, period).getTaskId());
    }

    /**
     * Exécute la tâche hors du fil principal : elle ne doit toucher ni au monde, ni aux joueurs.
     */
    public static Task runAsync(@NotNull Runnable runnable) {
        return of(Bukkit.getScheduler().runTaskAsynchronously(plugin(), runnable).getTaskId());
    }

    /**
     * Calcule une valeur hors du fil principal (fichier, réseau), puis la traite sur le fil principal.
     * Elle est ignorée si elle est null ou si le serveur s'arrête avant la fin du calcul.
     */
    public static <T> void supplyAsync(@NotNull Supplier<T> supplier, @NotNull Consumer<T> onMainThread) {
        Plugin plugin = plugin();
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            T value = supplier.get();
            if (value != null && plugin.isEnabled()) {
                Bukkit.getScheduler().runTask(plugin, () -> onMainThread.accept(value));
            }
        });
    }

    public static Task runAsyncLater(@NotNull Runnable runnable, long delay) {
        return of(Bukkit.getScheduler().runTaskLaterAsynchronously(plugin(), runnable, delay).getTaskId());
    }

    /**
     * Annule une tâche créée par {@link fr.ph1lou.werewolfapi.utils.BukkitUtils}. Sans effet si elle est terminée.
     */
    public static void cancel(int taskId) {
        Bukkit.getScheduler().cancelTask(taskId);
    }

    private static Task of(int taskId) {
        return () -> cancel(taskId);
    }

    /**
     * Une tâche en attente ou répétée.
     */
    @FunctionalInterface
    public interface Task {

        /**
         * Sans effet si la tâche est terminée ou déjà annulée.
         */
        void cancel();
    }
}
