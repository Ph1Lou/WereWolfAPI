package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Collectors;

/**
 * L'Aurore Boréale annonce des duos de joueurs qui ont la même aura.
 * Annulé, rien n'est annoncé.
 */
@StatisticsEvent(key = "werewolf.aurora_borealis")
public class AuroraBorealisEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS_LIST = new HandlerList();
    private final List<List<IPlayerWW>> pairs;
    private boolean cancel = false;

    public AuroraBorealisEvent(List<List<IPlayerWW>> pairs) {
        this.pairs = pairs;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return HANDLERS_LIST;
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
