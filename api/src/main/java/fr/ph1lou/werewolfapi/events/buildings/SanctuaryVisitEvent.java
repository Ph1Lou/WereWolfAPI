package fr.ph1lou.werewolfapi.events.buildings;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.enums.BannerColor;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.sanctuary_visit")
public class SanctuaryVisitEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private final BannerColor color;

    public SanctuaryVisitEvent(IPlayerWW playerWW, BannerColor color) {
        this.playerWW = playerWW;
        this.color = color;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public BannerColor getColor() {
        return color;
    }
}
