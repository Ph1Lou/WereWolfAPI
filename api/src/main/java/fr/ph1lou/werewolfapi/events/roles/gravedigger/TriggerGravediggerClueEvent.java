package fr.ph1lou.werewolfapi.events.roles.gravedigger;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

import java.util.List;

/**
 * @author havwila
 */

@StatisticsEvent(key = "werewolf.gravedigger_event")
public class TriggerGravediggerClueEvent extends SelectionEvent {

    private final int clueCount;
    private final String roleKey;
    private Position position;
    private int numNearbyPlayers;
    private List<String> playerNames;
    private boolean cancelled = false;

    public TriggerGravediggerClueEvent(IPlayerWW gravedigger, IPlayerWW playerWW, int clueCount, Position position, int numNearbyPlayers, List<String> playerNames, String roleKey) {
        super(gravedigger, playerWW);
        this.clueCount = clueCount;
        this.position = position;
        this.numNearbyPlayers = numNearbyPlayers;
        this.playerNames = playerNames;
        this.roleKey = roleKey;
    }

    @StatisticsExtraInt
    public int getClueCount() {
        return clueCount;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public int getNumNearbyPlayers() {
        return numNearbyPlayers;
    }

    public void setNumNearbyPlayers(int n) {
        this.numNearbyPlayers = n;
    }

    public String getRoleKey() {
        return roleKey;
    }

    public List<String> getPlayerNames() {
        return playerNames;
    }

    public void setPlayerNames(List<String> names) {
        this.playerNames = names;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean b) {
        cancelled = b;
    }
}
