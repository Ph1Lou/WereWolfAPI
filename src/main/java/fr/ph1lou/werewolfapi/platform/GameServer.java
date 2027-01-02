package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitAdapter;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * Le serveur : joueurs connectés, annonces, console.
 */
public final class GameServer {

    private GameServer() {
    }

    /**
     * @return les joueurs connectés à cet instant : la liste ne change pas si l'un d'eux part pendant le parcours
     */
    public static List<OnlinePlayer> getOnlinePlayers() {
        return Bukkit.getOnlinePlayers().stream().map(BukkitAdapter::player).collect(Collectors.toList());
    }

    /**
     * @return le joueur, ou null s'il n'est pas connecté
     */
    @Nullable
    public static OnlinePlayer getPlayer(@NotNull UUID uuid) {
        return adapt(Bukkit.getPlayer(uuid));
    }

    /**
     * @param name le nom du joueur ou son début
     */
    @Nullable
    public static OnlinePlayer getPlayer(@NotNull String name) {
        return adapt(Bukkit.getPlayer(name));
    }

    /**
     * @param name le nom complet du joueur, sans tenir compte des majuscules
     */
    @Nullable
    public static OnlinePlayer getPlayerExact(@NotNull String name) {
        return adapt(Bukkit.getPlayerExact(name));
    }

    @Nullable
    private static OnlinePlayer adapt(@Nullable Player player) {
        return player == null ? null : BukkitAdapter.player(player);
    }

    /**
     * Envoie le message à tous les joueurs et à la console.
     */
    public static void broadcast(@NotNull String message) {
        Bukkit.broadcastMessage(message);
    }

    /**
     * Envoie le message à tous les joueurs, pas à la console.
     */
    public static void broadcast(@NotNull ChatMessage message) {
        getOnlinePlayers().forEach(player -> player.sendMessage(message));
    }

    public static void sendConsoleMessage(@NotNull String message) {
        Bukkit.getConsoleSender().sendMessage(message);
    }

    public static Logger getLogger() {
        return Bukkit.getLogger();
    }

    /**
     * @return le monde d'attente, hors partie
     */
    public static GameWorld getLobbyWorld() {
        return BukkitAdapter.world(Bukkit.getWorlds().get(0));
    }

    /**
     * @return le point d'entrée du plugin WereWolf
     * @throws IllegalStateException s'il n'est pas chargé
     */
    public static GetWereWolfAPI getWereWolfAPI() {
        GetWereWolfAPI api = Bukkit.getServer().getServicesManager().load(GetWereWolfAPI.class);
        if (api == null) {
            throw new IllegalStateException("WereWolfPlugin not loaded");
        }
        return api;
    }
}
