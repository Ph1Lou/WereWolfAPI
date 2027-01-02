package fr.ph1lou.werewolfapi.events.roles.devoted_servant;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.devoted_servant_event")
@TellableStoryEvent(roleKey = RoleBase.DEVOTED_SERVANT, key = "werewolf.tellable_story.devoted_servant")
public class DevotedServantEvent extends SelectionEvent {

    public DevotedServantEvent(IPlayerWW playerWW, IPlayerWW targetUUID) {
        super(playerWW, targetUUID);

    }

}

