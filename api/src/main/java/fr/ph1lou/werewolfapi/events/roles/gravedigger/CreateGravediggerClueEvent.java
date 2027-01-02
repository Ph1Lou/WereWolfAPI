package fr.ph1lou.werewolfapi.events.roles.gravedigger;

import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

/**
 * @author havwila
 */

public class CreateGravediggerClueEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final IPlayerWW gravedigger;
    private final Position position;
    private Set<IPlayerWW> nearbyPlayers;
    private String roleKey;
    private boolean cancelled = false;

    public CreateGravediggerClueEvent(IPlayerWW gravedigger, IPlayerWW playerWW, Position position, Set<IPlayerWW> nearbyPlayers, String roleKey) {
        this.gravedigger = gravedigger;
        this.playerWW = playerWW;
        this.position = position;
        this.nearbyPlayers = nearbyPlayers;
        this.roleKey = roleKey;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public Position getDeathPosition() {
        return position;
    }

    public Set<IPlayerWW> getNearbyPlayers() {
        return nearbyPlayers;
    }

    public void setNearbyPlayers(Set<IPlayerWW> playersWW) {
        this.nearbyPlayers = playersWW;
    }

    public void addNearbyPlayer(IPlayerWW p) {
        nearbyPlayers.add(p);
    }

    public void removeNearbyPlayer(IPlayerWW p) {
        nearbyPlayers.remove(p);
    }

    public String getRoleKey() {
        return roleKey;
    }

    public void setRoleKey(String key) {
        this.roleKey = key;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean b) {
        cancelled = b;
    }

    public IPlayerWW getGravedigger() {
        return gravedigger;
    }
}
