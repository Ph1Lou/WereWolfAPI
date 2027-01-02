package fr.ph1lou.werewolfapi.events.random_events;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

@StatisticsEvent(key = "werewolf.event_loot_box")
public class LootBoxEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final int chestNumbers;
    private boolean cancel = false;

    public LootBoxEvent(IPlayerWW playerWW, int chestNumbers) {
        this.playerWW = playerWW;
        this.chestNumbers = chestNumbers;
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    @StatisticsExtraInt
    public int getChestNumbers() {
        return chestNumbers;
    }
}