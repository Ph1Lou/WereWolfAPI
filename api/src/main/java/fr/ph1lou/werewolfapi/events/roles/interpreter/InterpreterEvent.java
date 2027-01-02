package fr.ph1lou.werewolfapi.events.roles.interpreter;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.interpret_event")
public class InterpreterEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;

    private final String roleKey;
    private boolean cancel = false;

    public InterpreterEvent(IPlayerWW playerWW, String roleKey) {
        this.playerWW = playerWW;
        this.roleKey = roleKey;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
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
    public String getRoleKey() {
        return roleKey;
    }
}
