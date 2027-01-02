package fr.ph1lou.werewolfapi.events.roles.librarian;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

@StatisticsEvent(key = "werewolf.give_book")
@TellableStoryEvent(roleKey = RoleBase.LIBRARIAN, key = "werewolf.tellable_story.librarian_request")
public class LibrarianRequestEvent extends SelectionEvent {

    public LibrarianRequestEvent(IPlayerWW playerWW, IPlayerWW targetWW) {
        super(playerWW, targetWW);
    }

}