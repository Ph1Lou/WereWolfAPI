package fr.ph1lou.werewolfapi.events.game.life_cycle;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.events.roles.SelectionEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.jetbrains.annotations.Nullable;

@StatisticsEvent(key = "werewolf.kill_event")
@TellableStoryEvent(key = "werewolf.tellable_story.player_kill")
public class PlayerWWKillEvent extends SelectionEvent {

    public PlayerWWKillEvent(@Nullable IPlayerWW killerWW, IPlayerWW playerWW) {
        super(killerWW, playerWW);
    }

}
