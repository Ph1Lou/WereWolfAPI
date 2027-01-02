package fr.ph1lou.werewolfapi.commands;

import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitAdapter;
import org.bukkit.entity.Player;

/**
 * {@link ICommand} dont l'exécutant est un {@link OnlinePlayer} : la commande n'a pas besoin de Bukkit.
 * Elle se déclare de la même façon, avec {@code @PlayerCommand} ou {@code @AdminCommand}.
 */
public interface IPlayerCommand extends ICommand {

    void execute(WereWolfAPI game, OnlinePlayer player, String[] args);

    @Override
    default void execute(WereWolfAPI game, Player player, String[] args) {
        this.execute(game, BukkitAdapter.player(player), args);
    }
}
