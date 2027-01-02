package fr.ph1lou.werewolfapi.platform.spi;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.GameWorld;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.platform.menu.MenuProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Logger;

/**
 * Tout ce que l'API demande au serveur. Porter WereWolfPlugin sur un autre serveur (Sponge…) commence par écrire cette
 * interface ; le module {@code werewolfapi-bukkit} l'écrit pour Spigot.
 *
 * <p>Un addon n'a pas à s'en servir : il passe par {@link fr.ph1lou.werewolfapi.platform.GameServer},
 * {@link fr.ph1lou.werewolfapi.platform.GameEvents}, {@link fr.ph1lou.werewolfapi.platform.GameScheduler}…</p>
 */
public interface Platform {

    /**
     * @return la version de Minecraft : 8 pour la 1.8.8, 21 pour la 1.21.4, 26 pour la 26.1
     */
    int getMinecraftVersion();

    /**
     * @return faux une fois WereWolfPlugin arrêté
     */
    boolean isRunning();

    PlatformScheduler getScheduler();

    PlatformEvents getEvents();

    PlatformItems getItems();

    List<OnlinePlayer> getOnlinePlayers();

    @Nullable
    OnlinePlayer getPlayer(@NotNull UUID uuid);

    /**
     * @param name le nom du joueur ou son début
     */
    @Nullable
    OnlinePlayer getPlayer(@NotNull String name);

    @Nullable
    OnlinePlayer getPlayerExact(@NotNull String name);

    /**
     * Envoie le message à tous les joueurs et à la console.
     */
    void broadcast(@NotNull String message);

    void sendConsoleMessage(@NotNull String message);

    Logger getLogger();

    GameWorld getLobbyWorld();

    /**
     * @param names noms du son selon les versions, dans l'ordre de préférence, certains null
     */
    void playSound(@NotNull String[] names, @NotNull OnlinePlayer player, @NotNull Position position, float volume, float pitch);

    /**
     * Affiche un menu de 9 colonnes. Appeler le code du menu avec {@link Platforms#guard(Class, String, Runnable)}.
     *
     * @param id   identifie le menu
     * @param page ce que rendra {@link fr.ph1lou.werewolfapi.platform.menu.MenuContents#getPage()}
     */
    void openMenu(@NotNull String id, @NotNull String title, int rows, @NotNull MenuProvider provider,
                  @NotNull OnlinePlayer player, int page);

    /**
     * Ajoute une recette d'établi, pour toute la durée du serveur.
     */
    void addRecipe(@NotNull String key, @NotNull GameItem result, @NotNull String[] shape,
                   @NotNull Map<Character, UniversalMaterial> ingredients);
}
