package fr.ph1lou.werewolfapi.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Réserve une méthode {@link GameEventHandler} ou {@link org.bukkit.event.EventHandler} aux événements qui concernent
 * le joueur possédant le rôle. Sans cette garde, tous les rôles de la partie réagissent
 * à l'événement, quel que soit le joueur visé.
 *
 * <p>Remplace la vérification répétée en tête de méthode :
 * <pre>{@code
 * if (!event.getPlayerWW().equals(getPlayerWW())) return;
 * }</pre>
 *
 * <p>{@link #value()} donne le nom de la méthode de l'événement qui désigne le joueur :
 * <pre>{@code
 * @EventHandler
 * @RequireOwner                       // event.getPlayerWW()
 * public void onDeath(FinalDeathEvent event) { ... }
 *
 * @EventHandler
 * @RequireOwner("getTargetWW")        // event.getTargetWW()
 * public void onHowling(WereWolfHowlingEvent event) { ... }
 * }</pre>
 *
 * <p>Cette méthode doit être publique, sans paramètre, et renvoyer un
 * {@link fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW}, un
 * {@link fr.ph1lou.werewolfapi.platform.OnlinePlayer}, une {@link java.util.UUID}
 * ou une entité (un joueur, par exemple). Si elle renvoie {@code null}, l'événement est
 * ignoré.
 *
 * <p>La garde est appliquée par {@code BukkitUtils.registerListener}, après
 * {@link RequireAbility}, {@link RequireAlive} et {@link RequirePower}, avec lesquelles
 * elle se combine. Elle est vérifiée à l'enregistrement : si l'événement n'a pas de
 * méthode valide de ce nom, ou si l'écouteur n'est pas un
 * {@link fr.ph1lou.werewolfapi.role.interfaces.IRole}, une erreur est écrite dans la
 * console et la méthode n'est <b>pas</b> enregistrée, pour qu'elle ne réagisse pas aux
 * événements des autres joueurs.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface RequireOwner {

    /** Nom de la méthode de l'événement qui désigne le joueur concerné. */
    String value() default "getPlayerWW";
}
