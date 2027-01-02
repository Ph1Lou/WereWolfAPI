package fr.ph1lou.werewolfapi;

import fr.minuskube.inv.InventoryManager;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.registers.IRegisterManager;
import fr.ph1lou.werewolfapi.statistics.impl.GameReview;
import org.bukkit.event.Listener;
import org.bukkit.plugin.EventExecutor;

import java.lang.reflect.Method;
import java.util.List;

/**
 * @author Ph1Lou
 */

@SuppressWarnings("unused")

public interface GetWereWolfAPI {

    /**
     * Get Current Game
     */
    WereWolfAPI getWereWolfAPI();

    /**
     * Get Register Manager
     */
    IRegisterManager getRegisterManager();

    /**
     * Get SmartInvs Inventory Manager
     */
    InventoryManager getInvManager();

    /**
     * Load Previous Game Stats
     * Not implemented Yet
     */
    List<GameReview> loadPreviousGames();

    /**
     * Cet écouteur ou cette tâche vient-il d'un addon ? Ses erreurs sont alors isolées par le plugin.
     */
    default boolean isIsolated(Object element) {
        return false;
    }

    /**
     * Enveloppe une méthode {@code @EventHandler} d'un addon pour attribuer et contenir ses erreurs.
     */
    default EventExecutor isolate(Listener listener, Method handler, EventExecutor executor) {
        return executor;
    }

    /**
     * Enveloppe une tâche planifiée par un addon avec {@link fr.ph1lou.werewolfapi.utils.BukkitUtils}.
     */
    default Runnable isolate(Runnable task) {
        return task;
    }
}