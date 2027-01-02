package fr.ph1lou.werewolfapi.addons;

import fr.ph1lou.werewolfapi.platform.GameListener;
import fr.ph1lou.werewolfapi.platform.HandlerExecutor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Method;

/**
 * Attribue et contient les erreurs des addons. WereWolfPlugin fournit ce service à l'API ; un addon n'a pas à s'en
 * servir.
 */
public interface IAddonGuard {

    /**
     * Cette classe vient-elle d'un addon ?
     */
    boolean isAddon(Class<?> clazz);

    /**
     * Enveloppe une méthode {@code @GameEventHandler}. Celle du plugin est rendue telle quelle.
     */
    HandlerExecutor guard(@NotNull GameListener listener, @NotNull Method handler, @NotNull HandlerExecutor executor);

    /**
     * Enveloppe une action (tâche, menu…). Celle du plugin est rendue telle quelle.
     *
     * @param owner classe responsable de l'action
     * @param name  ce qui est appelé, pour les messages
     */
    Runnable guard(@NotNull Class<?> owner, @NotNull String name, @NotNull Runnable action);
}
