package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.spi.Platforms;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Logger;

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
        return Platforms.get().getOnlinePlayers();
    }

    /**
     * @return le joueur, ou null s'il n'est pas connecté
     */
    @Nullable
    public static OnlinePlayer getPlayer(@NotNull UUID uuid) {
        return Platforms.get().getPlayer(uuid);
    }

    /**
     * @param name le nom du joueur ou son début
     */
    @Nullable
    public static OnlinePlayer getPlayer(@NotNull String name) {
        return Platforms.get().getPlayer(name);
    }

    /**
     * @param name le nom complet du joueur, sans tenir compte des majuscules
     */
    @Nullable
    public static OnlinePlayer getPlayerExact(@NotNull String name) {
        return Platforms.get().getPlayerExact(name);
    }

    /**
     * Envoie le message à tous les joueurs et à la console.
     */
    public static void broadcast(@NotNull String message) {
        Platforms.get().broadcast(message);
    }

    /**
     * Envoie le message à tous les joueurs, pas à la console.
     */
    public static void broadcast(@NotNull ChatMessage message) {
        getOnlinePlayers().forEach(player -> player.sendMessage(message));
    }

    public static void sendConsoleMessage(@NotNull String message) {
        Platforms.get().sendConsoleMessage(message);
    }

    public static Logger getLogger() {
        return Platforms.get().getLogger();
    }

    /**
     * Ajoute une recette d'établi, pour toute la durée du serveur.
     *
     * @param key         unique, en minuscules
     * @param shape       de une à trois lignes, par exemple {@code {"OOO", "OSO", "OOO"}}
     * @param ingredients ce que vaut chaque lettre
     */
    public static void addRecipe(@NotNull String key, @NotNull GameItem result, @NotNull String[] shape,
                                 @NotNull Map<Character, UniversalMaterial> ingredients) {
        Platforms.get().addRecipe(key, result, shape, ingredients);
    }

    /**
     * @return le monde d'attente, hors partie
     */
    public static GameWorld getLobbyWorld() {
        return Platforms.get().getLobbyWorld();
    }

    /**
     * @return le point d'entrée du plugin WereWolf
     * @throws IllegalStateException s'il n'est pas chargé
     */
    public static GetWereWolfAPI getWereWolfAPI() {
        return Platforms.getApi();
    }
}
