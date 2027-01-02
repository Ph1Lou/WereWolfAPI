package fr.ph1lou.werewolfapi.events.game.game_cycle;

import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.platform.GameEvent;

public class StartEvent extends GameEvent {

    private final WereWolfAPI wereWolfAPI;

    public StartEvent(WereWolfAPI wereWolfAPI) {
        this.wereWolfAPI = wereWolfAPI;
    }

    public WereWolfAPI getWereWolfAPI() {
        return wereWolfAPI;
    }
}
