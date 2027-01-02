package fr.ph1lou.werewolfapi.versions;

import org.bukkit.event.Event;

import java.lang.reflect.Method;

/**
 * Depuis la 1.9, un clic droit déclenche les événements d'interaction une fois par main.
 */
public final class HandUtils {

    private HandUtils() {
    }

    /**
     * @param event un événement d'interaction (PlayerInteractEvent, PlayerInteractAtEntityEvent…)
     * @return true si l'événement concerne la main secondaire ; toujours false en 1.8
     */
    public static boolean isOffHand(Event event) {
        try {
            Method getHand = event.getClass().getMethod("getHand");
            Object hand = getHand.invoke(event);
            return hand != null && hand.toString().equals("OFF_HAND");
        } catch (ReflectiveOperationException e) {
            return false;
        }
    }
}
