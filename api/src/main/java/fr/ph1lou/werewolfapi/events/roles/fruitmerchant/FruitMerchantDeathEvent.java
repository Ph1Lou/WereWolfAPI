package fr.ph1lou.werewolfapi.events.roles.fruitmerchant;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.fruit_merchant_death")
public class FruitMerchantDeathEvent extends SelectionEvent {

    private final GoldenCount goldenAppleCount;

    public FruitMerchantDeathEvent(IPlayerWW playerWW, IPlayerWW playerWW1, GoldenCount goldenAppleCount) {
        super(playerWW, playerWW1);
        this.goldenAppleCount = goldenAppleCount;
    }

    public GoldenCount getGoldenAppleCount() {
        return goldenAppleCount;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return String.valueOf(getGoldenAppleCount().getOldCount());
    }

    @StatisticsExtraInt
    public int getExtraInt() {
        return getGoldenAppleCount().getNewCount();
    }
}