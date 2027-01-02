package fr.ph1lou.werewolfapi.enums;

/**
 * Ordre d'appel des méthodes annotées {@link fr.ph1lou.werewolfapi.annotations.GameEventHandler}
 * pour un même événement : {@link #LOWEST} passe en premier, {@link #MONITOR} en dernier.
 *
 * <p>Mêmes valeurs et même ordre que les priorités du serveur : une méthode de priorité {@code HIGH}
 * s'intercale avec les écouteurs Bukkit {@code HIGH} des autres plugins.</p>
 */
public enum HandlerPriority {
    LOWEST,
    LOW,
    NORMAL,
    HIGH,
    HIGHEST,
    /**
     * Pour observer le résultat final, sans modifier l'événement.
     */
    MONITOR
}
