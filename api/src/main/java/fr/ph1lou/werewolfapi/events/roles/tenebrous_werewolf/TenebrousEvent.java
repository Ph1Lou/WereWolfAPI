package fr.ph1lou.werewolfapi.events.roles.tenebrous_werewolf;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@StatisticsEvent(key = "werewolf.tenebrous")
@TellableStoryEvent(roleKey = RoleBase.TENEBROUS_WEREWOLF, key = "werewolf.tellable_story.tenebrous_blind")
public class TenebrousEvent extends GameEvent implements CancellableEvent {

    private final List<IPlayerWW> affectedPlayers;
    private final IPlayerWW playerWW;
    private boolean cancelled = false;

    public TenebrousEvent(IPlayerWW playerWW, List<IPlayerWW> affectedPlayers) {
        this.playerWW = playerWW;
        this.affectedPlayers = affectedPlayers;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean b) {
        cancelled = b;
    }

    public List<IPlayerWW> getAffectedPlayers() {
        return affectedPlayers;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getTargets() {
        return new HashSet<>(getAffectedPlayers());
    }

    public void removeAffectedPlayer(IPlayerWW playerWW) {
        affectedPlayers.remove(playerWW);
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }
}