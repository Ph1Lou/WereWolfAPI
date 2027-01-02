package fr.ph1lou.werewolfapi.events.roles.auramancer;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.enums.Aura;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.auramancer_change_aura")
public class AuramancerChangeAuraEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;

    private final Aura aura;

    private boolean cancel = false;

    public AuramancerChangeAuraEvent(IPlayerWW playerWW, Aura aura) {
        this.playerWW = playerWW;
        this.aura = aura;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public Aura getAura() {
        return aura;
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
        return aura.getKey();
    }
}
