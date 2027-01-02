package fr.ph1lou.werewolfapi.platform;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredListener;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/**
 * Envoi des événements du jeu et arrêt de l'écoute. L'enregistrement passe par
 * {@link fr.ph1lou.werewolfapi.utils.BukkitUtils#registerListener}.
 */
public final class GameEvents {

    private GameEvents() {
    }

    /**
     * Envoie l'événement à tous ses écouteurs, dans l'ordre des priorités, avant de rendre la main.
     *
     * @return l'événement reçu, pour lire ce que les écouteurs y ont changé
     */
    public static <E extends Event> E call(@NotNull E event) {
        Bukkit.getPluginManager().callEvent(event);
        return event;
    }

    /**
     * Le rôle, le couple ou l'écouteur ne reçoit plus aucun événement. Sans effet s'il n'écoutait pas.
     */
    public static void unregister(@NotNull Listener listener) {
        HandlerList.unregisterAll(listener);
    }

    /**
     * @return les écouteurs de ce type enregistrés par le plugin, chacun une seule fois
     */
    public static <L> List<L> getListeners(@NotNull Class<L> type) {
        Set<L> listeners = Collections.newSetFromMap(new IdentityHashMap<>());
        HandlerList.getRegisteredListeners((Plugin) GameServer.getWereWolfAPI()).stream()
                .map(RegisteredListener::getListener)
                .filter(type::isInstance)
                .map(type::cast)
                .forEach(listeners::add);
        return new ArrayList<>(listeners);
    }
}
