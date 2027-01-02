package fr.ph1lou.werewolfapi.events.game.spy;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@TellableStoryEvent(key = "werewolf.tellable_story.spy_info")
public class SpyInfoEvent extends SelectionEvent {

    private final String event;

    public SpyInfoEvent(IPlayerWW playerWW, IPlayerWW target, String event) {
        super(playerWW, target);
        this.event = event;
    }

    public String getEvent() {
        return event;
    }

}