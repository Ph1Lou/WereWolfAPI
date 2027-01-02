package fr.ph1lou.werewolfapi.events.roles.elder;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.events.game.life_cycle.ResurrectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.elder_revive")
public class ElderResurrectionEvent extends ResurrectionEvent {

    private boolean killerIsVillager;

    public ElderResurrectionEvent(IPlayerWW playerWW, boolean killerIsVillager) {
        super(playerWW);
        this.killerIsVillager = killerIsVillager;
    }

    public boolean isKillerAVillager() {
        return killerIsVillager;
    }

    public void setKillerAVillager(boolean killerIsVillager) {
        this.killerIsVillager = killerIsVillager;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return this.isKillerAVillager() ? "werewolf.elder_kill_by_villager" :
                "werewolf.elder_not_kill_by_villager";
    }

}