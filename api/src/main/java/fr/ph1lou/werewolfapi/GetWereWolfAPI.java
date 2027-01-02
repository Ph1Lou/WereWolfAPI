package fr.ph1lou.werewolfapi;

import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.registers.IRegisterManager;
import fr.ph1lou.werewolfapi.statistics.impl.GameReview;

import java.util.List;

/**
 * @author Ph1Lou
 */

@SuppressWarnings("unused")

public interface GetWereWolfAPI {

    /**
     * Get Current Game
     */
    WereWolfAPI getWereWolfAPI();

    /**
     * Get Register Manager
     */
    IRegisterManager getRegisterManager();

    /**
     * Load Previous Game Stats
     * Not implemented Yet
     */
    List<GameReview> loadPreviousGames();
}