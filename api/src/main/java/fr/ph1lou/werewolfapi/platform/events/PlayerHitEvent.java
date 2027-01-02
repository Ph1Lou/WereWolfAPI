package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import org.jetbrains.annotations.Nullable;

/**
 * Dégâts infligés à un joueur par une entité : un autre joueur, un monstre, un projectile, une explosion…
 *
 * <p>{@link #getMeleeAttacker()} et {@link #getArrowShooter()} sont tous les deux null si aucun joueur n'en est l'auteur.</p>
 */
public interface PlayerHitEvent extends PlayerDamageEvent {

    /**
     * @return le joueur qui a frappé au corps-à-corps, sinon null
     */
    @Nullable
    OnlinePlayer getMeleeAttacker();

    /**
     * @return le joueur qui a tiré la flèche, sinon null
     */
    @Nullable
    OnlinePlayer getArrowShooter();

    /**
     * @return le joueur qui a porté le coup, au corps-à-corps ou à la flèche, sinon null
     */
    @Nullable
    default OnlinePlayer getAttacker() {
        OnlinePlayer attacker = this.getMeleeAttacker();
        return attacker == null ? this.getArrowShooter() : attacker;
    }
}
