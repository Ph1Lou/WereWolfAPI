package fr.ph1lou.werewolfapi.events.roles.angel;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.enums.AngelForm;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.angel_choice")
public class AngelChoiceEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private final AngelForm choice;

    public AngelChoiceEvent(IPlayerWW playerWW, AngelForm choice) {
        this.playerWW = playerWW;
        this.choice = choice;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    public AngelForm getChoice() {
        return choice;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return choice.toString();
    }
}

