package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import java.util.UUID;

/**
 * Événement du serveur provoqué ou subi par un joueur connecté, participant ou non.
 */
public interface PlayerEvent {

    OnlinePlayer getPlayer();

    default UUID getPlayerUUID() {
        return this.getPlayer().getUniqueId();
    }
}
