package fr.ph1lou.werewolfapi.events.roles.mesquin_werewolf;

import fr.ph1lou.werewolfapi.annotations.TellableStoryEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsEvent;
import fr.ph1lou.werewolfapi.annotations.statistics.StatisticsPlayer;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;

/**
 * Le Loup-Garou Mesquin vient de trafiquer une urne.
 */
@TellableStoryEvent(roleKey = RoleBase.MESQUIN_WEREWOLF, key = "werewolf.tellable_story.mesquin_rig_urn")
@StatisticsEvent(key = "werewolf.mesquin_rig_urn")
public class MesquinRigUrnEvent extends GameEvent {

    private final IPlayerWW playerWW;

    public MesquinRigUrnEvent(IPlayerWW playerWW) {
        this.playerWW = playerWW;
    }

    @StatisticsPlayer
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }
}
