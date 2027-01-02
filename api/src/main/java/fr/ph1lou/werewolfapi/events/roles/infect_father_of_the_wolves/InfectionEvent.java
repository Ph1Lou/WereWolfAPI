package fr.ph1lou.werewolfapi.events.roles.infect_father_of_the_wolves;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.infection")
@TellableStoryEvent(roleKey = RoleBase.INFECT, key = "werewolf.tellable_story.infection")
public class InfectionEvent extends SelectionEvent {

    private boolean informInfectionCancelledMessage = true;

    public InfectionEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

    public boolean isInformInfectionCancelledMessage() {
        return this.informInfectionCancelledMessage;
    }

    public void setInformInfectionCancelledMessage(boolean b) {
        this.informInfectionCancelledMessage = b;
    }
}