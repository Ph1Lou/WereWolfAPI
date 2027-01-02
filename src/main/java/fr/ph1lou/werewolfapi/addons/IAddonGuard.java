package fr.ph1lou.werewolfapi.addons;

import fr.ph1lou.werewolfapi.utils.BukkitUtils;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Method;

/**
 * Attribue et contient les erreurs des addons. WereWolfPlugin fournit ce service à {@link BukkitUtils} ;
 * un addon n'a pas à s'en servir.
 */
public interface IAddonGuard {

    /**
     * Cette classe vient-elle d'un addon ?
     */
    boolean isAddon(Class<?> clazz);

    /**
     * Enveloppe une méthode {@code @EventHandler} ou {@code @GameEventHandler} d'un addon. Le paramètre de la méthode
     * n'est pas toujours un événement Bukkit : ce peut être une vue de {@code platform.events}.
     */
    EventExecutor guard(@NotNull Listener listener, @NotNull Method handler, @NotNull EventExecutor executor);

    /**
     * Enveloppe une tâche planifiée avec {@link BukkitUtils}. Une tâche du plugin est rendue telle quelle.
     */
    Runnable guard(@NotNull Runnable task);
}
