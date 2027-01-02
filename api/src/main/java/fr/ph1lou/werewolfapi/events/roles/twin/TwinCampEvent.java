package fr.ph1lou.werewolfapi.events.roles.twin;

import fr.ph1lou.werewolfapi.annotations.SpyEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsExtraInfo;
import fr.ph1lou.werewolfapi.enums.Camp;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

/**
 * Un Jumeau apprend un camp auquel n'appartient pas un joueur proche de l'autre Jumeau.
 */
@StatisticsEvent(key = "werewolf.twin_camp")
@SpyEvent
public class TwinCampEvent extends SelectionEvent {

    private final Camp excludedCamp;

    public TwinCampEvent(IPlayerWW playerWW, IPlayerWW targetWW, Camp excludedCamp) {
        super(playerWW, targetWW);
        this.excludedCamp = excludedCamp;
    }

    public Camp getExcludedCamp() {
        return this.excludedCamp;
    }

    @StatisticsExtraInfo
    public String getExtraInfo() {
        return this.excludedCamp.getKey();
    }
}
