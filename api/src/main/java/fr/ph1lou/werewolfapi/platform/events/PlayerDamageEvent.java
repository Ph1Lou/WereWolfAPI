package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;

/**
 * Dégâts subis par un joueur, quelle qu'en soit la cause.
 */
public interface PlayerDamageEvent extends DamageEvent, PlayerEvent {

    /**
     * @return le joueur blessé
     */
    @Override
    OnlinePlayer getPlayer();
}
