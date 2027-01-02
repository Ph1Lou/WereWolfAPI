package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.platform.spi.PlatformScheduler;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

final class BukkitTasks implements PlatformScheduler {

    private final Plugin plugin;

    BukkitTasks(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public int runLater(@NotNull Runnable runnable, long delay) {
        return Bukkit.getScheduler().runTaskLater(this.plugin, runnable, delay).getTaskId();
    }

    @Override
    public int repeat(@NotNull Runnable runnable, long delay, long period) {
        return Bukkit.getScheduler().runTaskTimer(this.plugin, runnable, delay, period).getTaskId();
    }

    @Override
    public int runAsync(@NotNull Runnable runnable, long delay) {
        return Bukkit.getScheduler().runTaskLaterAsynchronously(this.plugin, runnable, delay).getTaskId();
    }

    @Override
    public void cancel(int taskId) {
        Bukkit.getScheduler().cancelTask(taskId);
    }
}
