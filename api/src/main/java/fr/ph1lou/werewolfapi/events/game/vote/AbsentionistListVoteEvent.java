package fr.ph1lou.werewolfapi.events.game.vote;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.List;

public class AbsentionistListVoteEvent extends GameEvent {

    private final List<IPlayerWW> abstentionistList;

    public AbsentionistListVoteEvent(List<IPlayerWW> abstentionistList) {
        this.abstentionistList = abstentionistList;
    }

    public List<IPlayerWW> getAbstentionistList() {
        return abstentionistList;
    }

}
