package fr.ph1lou.werewolfapi.events.roles.detective;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Le Détective tente de deviner la couleur qui désigne deux joueurs du même camp.
 * Annulé, il peut encore tenter sa chance.
 */
@StatisticsEvent(key = "werewolf.detective_guess")
public class DetectiveGuessEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS_LIST = new HandlerList();
    private final IPlayerWW playerWW;
    private final boolean correct;
    private boolean cancel = false;

    public DetectiveGuessEvent(IPlayerWW playerWW, boolean correct) {
        this.playerWW = playerWW;
        this.correct = correct;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return HANDLERS_LIST;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    /**
     * @return {@code true} s'il a trouvé la bonne couleur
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
