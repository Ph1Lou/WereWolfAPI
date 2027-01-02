package fr.ph1lou.werewolfapi.events.roles.thug;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.thug_reveal_event")
public class ThugRevealEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private boolean cancel = false;

    public ThugRevealEvent(IPlayerWW playerWW) {
        this.playerWW = playerWW;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    @Override
    public boolean isCancelled() {
        return this.cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}