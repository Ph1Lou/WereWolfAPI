package fr.ph1lou.werewolfapi.events.roles.fox;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.begin_smell")
@TellableStoryEvent(roleKey = RoleBase.FOX, key = "werewolf.tellable_story.begin_sniff")
public class BeginSniffEvent extends SelectionEvent {

    public BeginSniffEvent(IPlayerWW playerWW, IPlayerWW sniffIPlayerWW) {
        super(playerWW, sniffIPlayerWW);
    }

}