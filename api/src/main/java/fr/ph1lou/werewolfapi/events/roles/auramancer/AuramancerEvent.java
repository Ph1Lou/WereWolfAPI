package fr.ph1lou.werewolfapi.events.roles.auramancer;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.enums.Aura;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.auramancer_event")
public class AuramancerEvent extends SelectionEvent {

    private Aura aura;

    public AuramancerEvent(IPlayerWW playerWW, IPlayerWW targetWW, Aura aura) {
        super(playerWW, targetWW);
        this.aura = aura;
    }

    public Aura getAura() {
        return aura;
    }

    public void setAura(Aura aura) {
        this.aura = aura;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return aura.getKey();
    }
}
