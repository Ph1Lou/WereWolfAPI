package fr.ph1lou.werewolfapi.events.elections;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.enums.MayorState;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.elections.mayor_selection")
public class MayorSelectionEvent extends GameEvent {

    private final MayorState state;
    private final IPlayerWW playerWW;
    private final int numberVotes;

    public MayorSelectionEvent(IPlayerWW playerWW, MayorState state, int numberVotes) {
        this.playerWW = playerWW;
        this.state = state;
        this.numberVotes = numberVotes;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public MayorState getState() {
        return state;
    }

    @StatisticsExtraInt
    public int getNumberVotes() {
        return this.numberVotes;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return state.getKey();
    }
}
