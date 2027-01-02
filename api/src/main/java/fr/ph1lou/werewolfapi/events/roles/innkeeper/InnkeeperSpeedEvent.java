package fr.ph1lou.werewolfapi.events.roles.innkeeper;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * @deprecated L'Aubergiste n'obtient plus de vitesse, l'événement n'est plus appelé.
 */
@Deprecated
@StatisticsEvent(key = "werewolf.innkeeper.speed")
public class InnkeeperSpeedEvent extends GameEvent implements CancellableEvent {
    private final IPlayerWW playerWW;
    private boolean cancel = false;

    public InnkeeperSpeedEvent(IPlayerWW playerWW) {
        this.playerWW = playerWW;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean b) {
        this.cancel = b;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }
}
