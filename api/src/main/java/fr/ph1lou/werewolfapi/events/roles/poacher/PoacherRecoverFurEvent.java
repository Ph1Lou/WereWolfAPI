package fr.ph1lou.werewolfapi.events.roles.poacher;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.poacher_recover_fur")
public class PoacherRecoverFurEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;

    private final int furNumbers;
    private boolean cancelled = false;

    public PoacherRecoverFurEvent(IPlayerWW playerWW, int furNumbers) {
        this.playerWW = playerWW;
        this.furNumbers = furNumbers;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean b) {
        this.cancelled = b;
    }

    @StatisticsExtraInt
    public int getFurNumbers() {
        return furNumbers;
    }
}
