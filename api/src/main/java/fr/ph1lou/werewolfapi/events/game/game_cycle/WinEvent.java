package fr.ph1lou.werewolfapi.events.game.game_cycle;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

@StatisticsEvent(key = "werewolf.win")
public class WinEvent extends GameEvent {

    private final String role;
    private final Set<IPlayerWW> players;

    public WinEvent(String role, Set<IPlayerWW> players) {
        this.role = role;
        this.players = players;
    }

    @StatisticsExtraInfo
    public String getRole() {
        return role;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getPlayers() {
        return players;
    }
}
