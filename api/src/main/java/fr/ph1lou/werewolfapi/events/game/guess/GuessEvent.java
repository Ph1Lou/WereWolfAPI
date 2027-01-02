package fr.ph1lou.werewolfapi.events.game.guess;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.guess_event")
@TellableStoryEvent(key = "werewolf.tellable_story.guess")
public class GuessEvent extends SelectionEvent {

    private final String role;

    public GuessEvent(IPlayerWW playerWW, IPlayerWW targetUUID, String role) {
        super(playerWW, targetUUID);
        this.role = role;
    }

    @StatisticsExtraInfo
    public String getRole() {
        return role;
    }
}

