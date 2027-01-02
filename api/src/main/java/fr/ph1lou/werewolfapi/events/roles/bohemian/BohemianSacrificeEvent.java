package fr.ph1lou.werewolfapi.events.roles.bohemian;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@TellableStoryEvent(roleKey = RoleBase.BOHEMIAN, key = "werewolf.tellable_story.bohemian_sacrifice")
@StatisticsEvent(key = "werewolf.bohemian_sacrifice")
public class BohemianSacrificeEvent extends SelectionEvent {

    private final int amount;

    public BohemianSacrificeEvent(IPlayerWW playerWW, IPlayerWW targetWW, int amount) {
        super(playerWW, targetWW);
        this.amount = amount;
    }

    @StatisticsExtraInt
    public int getAmount() {
        return amount;
    }
}
