package fr.ph1lou.werewolfapi.events.roles.renegade;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.enums.Camp;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.renegade_join_camp")
public class RenegadeJoinCampEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private final Camp camp;

    public RenegadeJoinCampEvent(IPlayerWW playerWW, Camp camp) {
        this.playerWW = playerWW;
        this.camp = camp;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public Camp getCamp() {
        return camp;
    }

    @StatisticsExtraInfo
    public String getCampKey() {
        return camp.getKey();
    }
}
