package fr.ph1lou.werewolfapi.platform;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.jetbrains.annotations.NotNull;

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
}
