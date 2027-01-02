package fr.ph1lou.werewolfapi.events.roles.comedian;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.mask")
@TellableStoryEvent(roleKey = RoleBase.COMEDIAN, key = "werewolf.tellable_story.use_mask")
public class UseMaskEvent extends GameEvent implements CancellableEvent {

    private static final String[] masks = {"werewolf.mask_strength", "werewolf.mask_speed", "werewolf.mask_resistance"};
    private final IPlayerWW playerWW;
    private final int mask;
    private boolean cancel = false;

    public UseMaskEvent(IPlayerWW playerWW, int mask) {
        this.playerWW = playerWW;
        this.mask = mask;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    public int getMask() {
        return mask;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return masks[getMask()];
    }
}

