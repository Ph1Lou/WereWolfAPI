package fr.ph1lou.werewolfapi.events.roles.bloodthirsty_werewolf;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

@StatisticsEvent(key = "werewolf.bloodthirsty_werewolf_low_life_list_display")
public class BloodthirstyWereWolfLowLifeListDisplayEvent extends GameEvent {
    private final IPlayerWW playerWW;
    private final Set<IPlayerWW> playersWW;

    public BloodthirstyWereWolfLowLifeListDisplayEvent(IPlayerWW playerWW, Set<IPlayerWW> playersWW){
        this.playerWW = playerWW;
        this.playersWW = playersWW;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW(){
        return this.playerWW;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getPlayersWWSet(){
        return this.playersWW;
    }
}
