package fr.ph1lou.werewolfapi.events.roles.thug;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInt;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.thug_recover_golden_apple")
public class ThugRecoverGoldenAppleEvent extends SelectionEvent {

    private int goldenApple;

    public ThugRecoverGoldenAppleEvent(IPlayerWW playerWW, IPlayerWW targetWW, int goldenApple) {
        super(playerWW, targetWW);
        this.goldenApple = goldenApple;
    }

    @StatisticsExtraInt
    public int getGoldenApple() {
        return goldenApple;
    }

    public void setGoldenApple(int goldenApple) {
        this.goldenApple = goldenApple;
    }
}