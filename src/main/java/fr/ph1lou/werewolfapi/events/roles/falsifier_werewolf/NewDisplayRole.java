package fr.ph1lou.werewolfapi.events.roles.falsifier_werewolf;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.new_display_role")
public class NewDisplayRole extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final String newDisplayRole;
    private final String newDisplayCamp;
    private boolean cancel = false;

    public NewDisplayRole(IPlayerWW playerWW, String newDisplayRole1, String newDisplayCamp) {
        this.playerWW = playerWW;
        this.newDisplayRole = newDisplayRole1;

        this.newDisplayCamp = newDisplayCamp;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    public String getNewDisplayCamp() {
        return newDisplayCamp;
    }

    @StatisticsExtraInfo
    public String getNewDisplayRole() {
        return newDisplayRole;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}

