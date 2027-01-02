package fr.ph1lou.werewolfapi.events.roles.illusionist;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.illusionist_add_player_event")
@TellableStoryEvent(roleKey = RoleBase.ILLUSIONIST, key = "werewolf.tellable_story.illusionist_add")
public class IllusionistAddPlayerOnWerewolfListEvent extends SelectionEvent {

    public IllusionistAddPlayerOnWerewolfListEvent(IPlayerWW playerWW, IPlayerWW sniffIPlayerWW) {
        super(playerWW, sniffIPlayerWW);
    }

}