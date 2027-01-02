package fr.ph1lou.werewolfapi.events.roles.wise_elder;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.reveal_aura_amount")
public class WiseElderRevealAuraAmountEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final int neutral;
    private final int dark;
    private final int light;
    private boolean cancel = false;

    public WiseElderRevealAuraAmountEvent(IPlayerWW playerWW, int neutral, int dark, int light) {
        this.playerWW = playerWW;
        this.neutral = neutral;
        this.dark = dark;
        this.light = light;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public int getNeutral() {
        return neutral;
    }

    public int getDark() {
        return dark;
    }

    public int getLight() {
        return light;
    }

    @Override
    public boolean isCancelled() {
        return this.cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return String.format("Neutral: %s; Dark: %s; Light: %s",
                getNeutral(), getDark(), getLight());
    }
}
