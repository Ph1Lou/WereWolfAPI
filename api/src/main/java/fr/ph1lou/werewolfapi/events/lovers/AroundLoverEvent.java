package fr.ph1lou.werewolfapi.events.lovers;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

public class AroundLoverEvent extends GameEvent {

    private final Set<IPlayerWW> playerWWS;

    public AroundLoverEvent(Set<IPlayerWW> playerWWS) {
        this.playerWWS = playerWWS;
    }

    public Set<? extends IPlayerWW> getPlayerWWS() {
        return playerWWS;
    }

    public void addPlayer(IPlayerWW playerWW) {
        this.playerWWS.add(playerWW);
    }

}

