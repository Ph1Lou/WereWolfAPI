package fr.ph1lou.werewolfapi.events.roles.fruitmerchant;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsTargets;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.Map;
import java.util.Set;

@StatisticsEvent(key = "werewolf.fruit_merchant_recover")
public class FruitMerchantRecoverInformationEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final Map<IPlayerWW, GoldenCount> goldenAppleCount;
    private boolean cancel = false;

    public FruitMerchantRecoverInformationEvent(IPlayerWW playerWW,
                                                Map<IPlayerWW, GoldenCount> goldenAppleCount) {
        this.playerWW = playerWW;
        this.goldenAppleCount = goldenAppleCount;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    @StatisticsTargets
    public Set<IPlayerWW> getPlayerWWS() {
        return this.goldenAppleCount.keySet();
    }

    @Override
    public boolean isCancelled() {
        return cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public GoldenCount getGoldenAppleCount(IPlayerWW playerWW) {
        return goldenAppleCount.get(playerWW);
    }
}

