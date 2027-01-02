package fr.ph1lou.werewolfapi.events.roles.citizen;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Le Citoyen annule les votes d'un bureau de vote.
 * Annulé, les votes sont gardés et il peut recommencer.
 */
@StatisticsEvent(key = "werewolf.citizen_cancel_vote")
public class CitizenCancelVoteEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final int session;
    private boolean cancel = false;

    public CitizenCancelVoteEvent(IPlayerWW playerWW, int session) {
        this.playerWW = playerWW;
        this.session = session;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    /**
     * @return le numéro du vote par urne, de 1 à 3
     */
    @StatisticsExtraInt
    public int getSession() {
        return session;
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
