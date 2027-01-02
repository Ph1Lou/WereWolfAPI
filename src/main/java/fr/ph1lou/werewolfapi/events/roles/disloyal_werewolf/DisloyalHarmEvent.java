package fr.ph1lou.werewolfapi.events.roles.disloyal_werewolf;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

@StatisticsEvent(key = "werewolf.disloyal_harm")
@TellableStoryEvent(roleKey = RoleBase.DISLOYAL_WEREWOLF, key = "werewolf.tellable_story.disloyal_harm")
public class DisloyalHarmEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final Set<IPlayerWW> targets;
    private boolean cancel = false;

    public DisloyalHarmEvent(IPlayerWW playerWW, Set<IPlayerWW> targets) {
        this.playerWW = playerWW;
        this.targets = targets;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getTargets() {
        return targets;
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
