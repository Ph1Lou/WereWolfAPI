package fr.ph1lou.werewolfapi.events.roles.will_o_the_wisp;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.will_o_the_wisp_teleport")
@TellableStoryEvent(roleKey = RoleBase.WILL_O_THE_WISP, key = "werewolf.tellable_story.will_o_the_wisp_teleport")
public class WillOTheWispTeleportEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final int numberUse;
    private boolean cancel = false;

    public WillOTheWispTeleportEvent(IPlayerWW playerWW, int numberUse) {
        this.playerWW = playerWW;
        this.numberUse = numberUse;
    }

    @Override
    public boolean isCancelled() {
        return this.cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    @StatisticsExtraInt
    public int getNumberUse() {
        return numberUse;
    }
}
