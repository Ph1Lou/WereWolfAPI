package fr.ph1lou.werewolfapi.events.game.vote;

import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.vote")
public class VoteEvent extends SelectionEvent {

    public VoteEvent(IPlayerWW voterWW, IPlayerWW voteWW) {
        super(voterWW, voteWW);
    }

}

