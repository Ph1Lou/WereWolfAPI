package fr.ph1lou.werewolfapi.utils;

import fr.ph1lou.werewolfapi.basekeys.Prefix;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.Bukkit;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.jetbrains.annotations.NotNull;

/**
 * Raccourcis pour lancer un événement annulable et savoir s'il faut continuer.
 *
 * <p>Ils remplacent le bloc répété dans presque tous les pouvoirs :</p>
 * <pre>{@code
 * Bukkit.getPluginManager().callEvent(event);
 * if (event.isCancelled()) {
 *     playerWW.sendMessageWithKey(Prefix.RED, "werewolf.check.cancel");
 *     return;
 * }
 * }</pre>
 * par :
 * <pre>{@code
 * if (!EventUtils.callCancellable(event, playerWW)) return;
 * }</pre>
 *
 * <p>Ces méthodes ne consomment aucun pouvoir : appeler {@code setPower(false)} ou
 * {@code setUse(...)} avant l'appel pour que le pouvoir soit perdu même en cas
 * d'annulation, ou après pour qu'il soit conservé.</p>
 */
public final class EventUtils {

    private EventUtils() {
    }

    /**
     * Lance l'événement, sans prévenir personne s'il est annulé.
     *
     * @param event l'événement à lancer
     * @return {@code true} si l'événement n'a pas été annulé
     */
    public static <E extends Event & Cancellable> boolean callCancellable(@NotNull E event) {
        Bukkit.getPluginManager().callEvent(event);
        return !event.isCancelled();
    }

    /**
     * Lance l'événement et, s'il est annulé, envoie {@code werewolf.check.cancel}
     * (préfixe {@link Prefix#RED}) au joueur qui utilisait son pouvoir.
     *
     * @param event    l'événement à lancer
     * @param playerWW le joueur à prévenir en cas d'annulation
     * @return {@code true} si l'événement n'a pas été annulé
     */
    public static <E extends Event & Cancellable> boolean callCancellable(@NotNull E event, @NotNull IPlayerWW playerWW) {
        if (callCancellable(event)) {
            return true;
        }
        playerWW.sendMessageWithKey(Prefix.RED, "werewolf.check.cancel");
        return false;
    }
}
