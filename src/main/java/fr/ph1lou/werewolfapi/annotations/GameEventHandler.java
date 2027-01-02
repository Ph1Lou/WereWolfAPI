package fr.ph1lou.werewolfapi.annotations;

import fr.ph1lou.werewolfapi.enums.HandlerPriority;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Méthode appelée à chaque événement du type de son unique paramètre : un événement du jeu
 * ({@code fr.ph1lou.werewolfapi.events}) ou un événement du serveur vu par l'API
 * ({@code fr.ph1lou.werewolfapi.platform.events}).
 *
 * <p>Équivaut à {@code org.bukkit.event.EventHandler}, qui continue de fonctionner : les deux peuvent cohabiter
 * dans une même classe. Elle se combine avec {@link RequireAbility}, {@link RequireAlive},
 * {@link RequirePower} et {@link RequireOwner}.</p>
 *
 * <p>Seul {@code BukkitUtils.registerListener} la connaît (rôles, scénarios, événements aléatoires, configurations,
 * timers et couples y passent tous) : elle est ignorée par {@code PluginManager.registerEvents}.</p>
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface GameEventHandler {

    HandlerPriority priority() default HandlerPriority.NORMAL;

    /**
     * @return true pour ne pas être appelé si l'événement a déjà été annulé
     */
    boolean ignoreCancelled() default false;
}
