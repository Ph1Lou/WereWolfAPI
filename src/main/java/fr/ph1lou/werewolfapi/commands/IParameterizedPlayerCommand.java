package fr.ph1lou.werewolfapi.commands;

import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitAdapter;
import org.bukkit.entity.Player;

/**
 * {@link IParameterizedCommand} dont l'exécutant est un {@link OnlinePlayer} : la commande n'a pas besoin de Bukkit.
 * Un joueur passé en paramètre se lit avec {@link CommandContext#onlinePlayer(int)}.
 */
public interface IParameterizedPlayerCommand extends IParameterizedCommand {

    void execute(WereWolfAPI game, OnlinePlayer player, CommandContext ctx);

    @Override
    default void execute(WereWolfAPI game, Player player, CommandContext ctx) {
        this.execute(game, BukkitAdapter.player(player), ctx);
    }
}
