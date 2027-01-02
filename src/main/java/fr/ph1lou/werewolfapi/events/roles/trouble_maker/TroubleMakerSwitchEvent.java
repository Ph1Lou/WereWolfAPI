package fr.ph1lou.werewolfapi.events.roles.trouble_maker;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTarget;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Déclenché par le Trublion lors d'un échange des rôles de deux joueurs
 * (commande {@code /lg switch}). Annulable : un listener peut empêcher l'échange.
 */
@StatisticsEvent(key = "werewolf.trouble_maker_switch")
public class TroubleMakerSwitchEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final IPlayerWW target1;
    private final IPlayerWW target2;
    private boolean cancel = false;

    public TroubleMakerSwitchEvent(IPlayerWW playerWW, IPlayerWW target1, IPlayerWW target2) {
        this.playerWW = playerWW;
        this.target1 = target1;
        this.target2 = target2;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    @StatisticsTarget
    public IPlayerWW getTarget1() {
        return target1;
    }

    @StatisticsTarget
    public IPlayerWW getTarget2() {
        return target2;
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
