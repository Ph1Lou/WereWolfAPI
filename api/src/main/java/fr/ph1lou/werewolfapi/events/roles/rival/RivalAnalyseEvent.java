package fr.ph1lou.werewolfapi.events.roles.rival;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

/**
 * Le Rival analyse des joueurs pour savoir combien font partie du couple.
 * Annulé, il n'apprend rien et peut recommencer tout de suite.
 */
@StatisticsEvent(key = "werewolf.rival_analyse")
public class RivalAnalyseEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final Set<IPlayerWW> targets;
    private final int count;
    private boolean cancel = false;

    public RivalAnalyseEvent(IPlayerWW playerWW, Set<IPlayerWW> targets, int count) {
        this.playerWW = playerWW;
        this.targets = targets;
        this.count = count;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    /**
     * @return les joueurs analysés
     */
    @StatisticsTargets
    public Set<IPlayerWW> getTargets() {
        return targets;
    }

    /**
     * @return le nombre de joueurs analysés qui font partie du couple
     */
    @StatisticsExtraInt
    public int getCount() {
        return count;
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
