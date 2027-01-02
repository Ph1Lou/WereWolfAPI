package fr.ph1lou.werewolfapi.events.roles.rival;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Le Rival choisit son bonus après avoir tué un Amoureux.
 * Annulé, il peut encore choisir.
 */
@StatisticsEvent(key = "werewolf.rival_bonus")
public class RivalBonusEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final int choice;
    private boolean cancel = false;

    public RivalBonusEvent(IPlayerWW playerWW, int choice) {
        this.playerWW = playerWW;
        this.choice = choice;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    /**
     * @return le numéro du bonus, de 1 à 4 : pommes d'or, Vitesse, Force, Régénération
     */
    public int getChoice() {
        return choice;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return "werewolf.statistics_action.results.rival_bonus_" + choice;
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
