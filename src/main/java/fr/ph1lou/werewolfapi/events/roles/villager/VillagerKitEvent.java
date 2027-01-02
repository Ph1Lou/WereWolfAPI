package fr.ph1lou.werewolfapi.events.roles.villager;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * @deprecated Le Simple Villageois n'a plus de kit, l'événement n'est plus appelé.
 */
@Deprecated
@StatisticsEvent(key = "werewolf.villager_kit")
public class VillagerKitEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private final String kit;

    public VillagerKitEvent(IPlayerWW playerWW, String kit) {
        this.playerWW = playerWW;
        this.kit = kit;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    @StatisticsExtraInfo
    public String getKit() {
        return kit;
    }
}

