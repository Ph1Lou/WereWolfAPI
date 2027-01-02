package fr.ph1lou.werewolfapi.events.game.life_cycle;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

import java.util.Set;

public class SecondDeathEvent extends FirstDeathEvent {

    public SecondDeathEvent(IPlayerWW playerWW, Set<IPlayerWW> lastStrikers) {
        super(playerWW, lastStrikers);
    }

}
