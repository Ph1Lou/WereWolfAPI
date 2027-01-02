package fr.ph1lou.werewolfapi.events.roles;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.invisible")
public class InvisibleEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private final boolean invisible;

    public InvisibleEvent(IPlayerWW playerWW, boolean invisible) {
        this.playerWW = playerWW;
        this.invisible = invisible;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    public boolean isInvisible() {
        return invisible;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return isInvisible() ? "invisible" : "visible";
    }
}