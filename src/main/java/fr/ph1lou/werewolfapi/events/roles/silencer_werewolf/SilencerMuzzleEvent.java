package fr.ph1lou.werewolfapi.events.roles.silencer_werewolf;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.silencer_muzzle")
@TellableStoryEvent(key = "werewolf.tellable_story.silencer_muzzle")
public class SilencerMuzzleEvent extends SelectionEvent {

    public SilencerMuzzleEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}
