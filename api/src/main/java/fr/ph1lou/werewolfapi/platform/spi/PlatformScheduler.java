package fr.ph1lou.werewolfapi.platform.spi;

import org.jetbrains.annotations.NotNull;

/**
 * Planification des tâches. Les durées sont en ticks.
 */
public interface PlatformScheduler {

    /**
     * @param delay 0 pour le prochain tick
     * @return le numéro de la tâche
     */
    int runLater(@NotNull Runnable runnable, long delay);

    int repeat(@NotNull Runnable runnable, long delay, long period);

    /**
     * Hors du fil principal.
     */
    int runAsync(@NotNull Runnable runnable, long delay);

    /**
     * Sans effet si la tâche est terminée ou déjà annulée.
     */
    void cancel(int taskId);
}
