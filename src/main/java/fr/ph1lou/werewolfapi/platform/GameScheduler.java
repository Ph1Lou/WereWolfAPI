package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.addons.IAddonGuard;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitServer;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Tâches exécutées plus tard, une fois ou à intervalle régulier. Les durées sont en ticks (20 par seconde).
 *
 * <p>Pendant une partie, utiliser {@link #runInGame} et {@link #repeatInGame} : ces tâches sont annulées quand la partie
 * s'arrête. Les autres continuent après sa fin.</p>
 */
public final class GameScheduler {

    private GameScheduler() {
    }

    private static Runnable guard(Object action, Runnable runnable) {
        IAddonGuard addonGuard = BukkitServer.getAddonGuard();
        return addonGuard == null ? runnable : addonGuard.guard(action.getClass(), "task", runnable);
    }

    /* ---------- Liées à la partie ---------- */

    /**
     * Exécute la tâche au prochain tick, si la partie ne s'est pas arrêtée entre-temps.
     *
     * @return le numéro de la tâche, à donner à {@link #cancel(int)}
     */
    public static int runInGame(@NotNull WereWolfAPI game, @NotNull Runnable runnable) {
        return runInGame(game, runnable, 1);
    }

    public static int runInGame(@NotNull WereWolfAPI game, @NotNull Runnable runnable, long delay) {
        int taskId = Bukkit.getScheduler().scheduleSyncDelayedTask(BukkitServer.getPlugin(), guard(runnable, runnable), delay);
        game.addScheduleId(taskId);
        return taskId;
    }

    /**
     * Répète la tâche jusqu'à son annulation ou l'arrêt de la partie.
     */
    public static int repeatInGame(@NotNull WereWolfAPI game, @NotNull Runnable runnable, long delay, long period) {
        int taskId = Bukkit.getScheduler().scheduleSyncRepeatingTask(BukkitServer.getPlugin(), guard(runnable, runnable), delay, period);
        game.addScheduleId(taskId);
        return taskId;
    }

    /**
     * Sans effet si la tâche est terminée ou déjà annulée.
     */
    public static void cancel(int taskId) {
        Bukkit.getScheduler().cancelTask(taskId);
    }

    /* ---------- Indépendantes de la partie ---------- */

    /**
     * Exécute la tâche au prochain tick, sur le fil principal.
     */
    public static Task run(@NotNull Runnable runnable) {
        return of(Bukkit.getScheduler().runTask(BukkitServer.getPlugin(), guard(runnable, runnable)).getTaskId());
    }

    public static Task runLater(@NotNull Runnable runnable, long delay) {
        return of(Bukkit.getScheduler().runTaskLater(BukkitServer.getPlugin(), guard(runnable, runnable), delay).getTaskId());
    }

    /**
     * Répète la tâche jusqu'à son annulation.
     *
     * @param action reçoit la tâche elle-même, pour pouvoir l'annuler
     */
    public static Task repeat(@NotNull Consumer<Task> action, long delay, long period) {
        AtomicInteger taskId = new AtomicInteger();
        Task task = () -> cancel(taskId.get());
        // Une tâche répétée ne démarre jamais avant le tick suivant : son numéro est connu à son premier passage.
        taskId.set(Bukkit.getScheduler().runTaskTimer(BukkitServer.getPlugin(),
                guard(action, () -> action.accept(task)), delay, period).getTaskId());
        return task;
    }

    /**
     * Exécute la tâche hors du fil principal : elle ne doit toucher ni au monde, ni aux joueurs.
     */
    public static Task runAsync(@NotNull Runnable runnable) {
        return of(Bukkit.getScheduler().runTaskAsynchronously(BukkitServer.getPlugin(), guard(runnable, runnable)).getTaskId());
    }

    public static Task runAsyncLater(@NotNull Runnable runnable, long delay) {
        return of(Bukkit.getScheduler().runTaskLaterAsynchronously(BukkitServer.getPlugin(), guard(runnable, runnable), delay).getTaskId());
    }

    /**
     * Calcule une valeur hors du fil principal (fichier, réseau), puis la traite sur le fil principal.
     * Elle est ignorée si elle est null ou si le serveur s'arrête avant la fin du calcul.
     */
    public static <T> void supplyAsync(@NotNull Supplier<T> supplier, @NotNull Consumer<T> onMainThread) {
        Plugin plugin = BukkitServer.getPlugin();
        Bukkit.getScheduler().runTaskAsynchronously(plugin, guard(supplier, () -> {
            T value = supplier.get();
            if (value != null && plugin.isEnabled()) {
                Bukkit.getScheduler().runTask(plugin, guard(onMainThread, () -> onMainThread.accept(value)));
            }
        }));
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
