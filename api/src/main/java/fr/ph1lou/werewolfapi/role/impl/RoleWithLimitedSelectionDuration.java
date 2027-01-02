package fr.ph1lou.werewolfapi.role.impl;

import fr.ph1lou.werewolfapi.basekeys.Prefix;
import fr.ph1lou.werewolfapi.enums.StatePlayer;
import fr.ph1lou.werewolfapi.events.roles.SelectionEndEvent;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.interfaces.IPower;
import fr.ph1lou.werewolfapi.annotations.GameEventHandler;

public abstract class RoleWithLimitedSelectionDuration extends RoleImpl implements IPower {

    private boolean power = true;

    public RoleWithLimitedSelectionDuration(WereWolfAPI game, IPlayerWW playerWW) {
        super(game, playerWW);
    }

    @GameEventHandler
    public void onSelectionEnd(SelectionEndEvent event) {

        if (!hasPower()) return;

        setPower(false);

        if (!getPlayerWW().isState(StatePlayer.ALIVE)) {
            return;
        }

        getPlayerWW().sendMessageWithKey(Prefix.RED, "werewolf.check.end_selection");
    }

    @Override
    public final void setPower(boolean power) {
        this.power = power;
    }

    @Override
    public final boolean hasPower() {
        return this.power;
    }
}
