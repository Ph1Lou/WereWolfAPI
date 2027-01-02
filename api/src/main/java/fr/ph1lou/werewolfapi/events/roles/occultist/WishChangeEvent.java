package fr.ph1lou.werewolfapi.events.roles.occultist;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.wish_change")
public class WishChangeEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final String wish;
    private boolean cancelled;

    public WishChangeEvent(IPlayerWW playerWW, String wish) {
        this.playerWW = playerWW;
        this.wish = wish;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    @StatisticsExtraInfo
    public String getWish() {
        return wish;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean b) {
        this.cancelled = b;
    }
}