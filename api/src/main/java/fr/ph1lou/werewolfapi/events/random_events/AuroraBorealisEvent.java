package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.List;
import java.util.stream.Collectors;

/**
 * L'Aurore Boréale annonce des duos de joueurs qui ont la même aura.
 * Annulé, rien n'est annoncé.
 */
@StatisticsEvent(key = "werewolf.aurora_borealis")
public class AuroraBorealisEvent extends GameEvent implements CancellableEvent {

    private final List<List<IPlayerWW>> pairs;
    private boolean cancel = false;

    public AuroraBorealisEvent(List<List<IPlayerWW>> pairs) {
        this.pairs = pairs;
    }

    /**
     * @return les duos annoncés
     */
    public List<List<IPlayerWW>> getPairs() {
        return pairs;
    }

    /**
     * @return les duos en texte, par exemple « Alice &amp; Bob, Chloé &amp; David »
     */
    @StatisticsExtraInfo
    public String getExtraInfo() {
        return pairs.stream()
                .map(pair -> pair.stream().map(IPlayerWW::getName).collect(Collectors.joining(" & ")))
                .collect(Collectors.joining(", "));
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
