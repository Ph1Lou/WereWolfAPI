package fr.ph1lou.werewolfapi.commands;

import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;

public interface ICommand {

    void execute(WereWolfAPI game, OnlinePlayer player, String[] args);

}
