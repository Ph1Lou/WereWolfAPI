package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.PotionDose;

import java.util.List;

/**
 * Une potion jetable éclate.
 */
public interface PotionSplashedEvent extends CancellableEvent {

    /**
     * @return les joueurs touchés
     */
    List<OnlinePlayer> getPlayers();

    List<PotionDose> getEffects();
}
