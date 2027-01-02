package fr.ph1lou.werewolfapi.platform.spi;

import fr.ph1lou.werewolfapi.enums.HandlerPriority;
import fr.ph1lou.werewolfapi.platform.GameListener;
import fr.ph1lou.werewolfapi.platform.HandlerExecutor;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

/**
 * Écoute des événements du serveur ({@code fr.ph1lou.werewolfapi.platform.events}).
 */
public interface PlatformEvents {

    /**
     * @return vrai si une méthode {@code @GameEventHandler} peut demander ce type
     */
    boolean isServerEvent(@NotNull Class<?> type);

    void listen(@NotNull GameListener listener, @NotNull Class<?> type, @NotNull HandlerPriority priority,
                boolean ignoreCancelled, @NotNull HandlerExecutor executor);

    /**
     * Sans effet s'il n'écoutait pas.
     */
    void unregister(@NotNull GameListener listener);

    /**
     * Ajoute à l'ensemble tous les écouteurs inscrits.
     */
    void addListeners(@NotNull Set<Object> listeners);
}
