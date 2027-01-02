package fr.ph1lou.werewolfapi.events.roles.rival;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Set;

/**
 * Le Rival désigne les deux joueurs qui forment selon lui le couple.
 * Annulé, il n'apprend rien et peut recommencer tout de suite.
 */
@StatisticsEvent(key = "werewolf.rival_guess")
public class RivalGuessEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final Set<IPlayerWW> targets;
    private final boolean correct;
    private boolean cancel = false;

    public RivalGuessEvent(IPlayerWW playerWW, Set<IPlayerWW> targets, boolean correct) {
        this.playerWW = playerWW;
        this.targets = targets;
        this.correct = correct;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    /**
     * @return les joueurs désignés
     */
    @StatisticsTargets
    public Set<IPlayerWW> getTargets() {
        return targets;
    }

    /**
     * @return {@code true} si c'est bien le couple
     */
    public boolean isCorrect() {
        return correct;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return correct ? "werewolf.statistics_action.results.guess_right" :
                "werewolf.statistics_action.results.guess_wrong";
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
