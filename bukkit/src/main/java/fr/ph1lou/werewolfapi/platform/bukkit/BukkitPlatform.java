package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.GameWorld;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.platform.menu.MenuProvider;
import fr.ph1lou.werewolfapi.platform.spi.Platform;
import fr.ph1lou.werewolfapi.platform.spi.PlatformEvents;
import fr.ph1lou.werewolfapi.platform.spi.PlatformItems;
import fr.ph1lou.werewolfapi.platform.spi.PlatformScheduler;
import fr.ph1lou.werewolfapi.versions.ServerVersion;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * L'API sur un serveur Spigot, de la 1.8.8 aux dernières versions.
 */
public final class BukkitPlatform implements Platform {

    private static JavaPlugin plugin;

    private final PlatformScheduler scheduler;
    private final PlatformEvents events = new EventBridges();
    private final PlatformItems items = new BukkitItems();
    private final BukkitMenus menus;

    /**
     * @param werewolfPlugin déjà activé
     */
    public BukkitPlatform(@NotNull JavaPlugin werewolfPlugin) {
        plugin = werewolfPlugin;
        this.scheduler = new BukkitTasks(werewolfPlugin);
        this.menus = new BukkitMenus(werewolfPlugin);
    }

    /**
     * @return WereWolfPlugin, au nom de qui parler au serveur
     */
    public static JavaPlugin getPlugin() {
        if (plugin == null) {
            throw new IllegalStateException("WereWolfPlugin not loaded");
        }
        return plugin;
    }

    @Override
    public int getMinecraftVersion() {
        return ServerVersion.get();
    }

    @Override
    public boolean isRunning() {
        return plugin.isEnabled();
    }

    @Override
    public PlatformScheduler getScheduler() {
        return this.scheduler;
    }

    @Override
    public PlatformEvents getEvents() {
        return this.events;
    }

    @Override
    public PlatformItems getItems() {
        return this.items;
    }

    @Override
    public List<OnlinePlayer> getOnlinePlayers() {
        return Bukkit.getOnlinePlayers().stream().map(BukkitAdapter::player).collect(Collectors.toList());
    }

    @Override
    public @Nullable OnlinePlayer getPlayer(@NotNull UUID uuid) {
        return adapt(Bukkit.getPlayer(uuid));
    }

    @Override
    public @Nullable OnlinePlayer getPlayer(@NotNull String name) {
        return adapt(Bukkit.getPlayer(name));
    }

    @Override
    public @Nullable OnlinePlayer getPlayerExact(@NotNull String name) {
        return adapt(Bukkit.getPlayerExact(name));
    }

    @Nullable
    private static OnlinePlayer adapt(@Nullable Player player) {
        return player == null ? null : BukkitAdapter.player(player);
    }

    @Override
    public void broadcast(@NotNull String message) {
        Bukkit.broadcastMessage(message);
    }

    @Override
    public void sendConsoleMessage(@NotNull String message) {
        Bukkit.getConsoleSender().sendMessage(message);
    }

    @Override
    public Logger getLogger() {
        return Bukkit.getLogger();
    }

    @Override
    public GameWorld getLobbyWorld() {
        return BukkitAdapter.world(Bukkit.getWorlds().get(0));
    }

    @Override
    public void playSound(@NotNull String[] names, @NotNull OnlinePlayer player, @NotNull Position position, float volume, float pitch) {
        Sounds.play(names, player, position, volume, pitch);
    }

    @Override
    public void openMenu(@NotNull String id, @NotNull String title, int rows, @NotNull MenuProvider provider,
                         @NotNull OnlinePlayer player, int page) {
        this.menus.open(id, title, rows, provider, player, page);
    }

    @Override
    public void addRecipe(@NotNull String key, @NotNull GameItem result, @NotNull String[] shape,
                          @NotNull Map<Character, UniversalMaterial> ingredients) {
        ShapedRecipe recipe = VersionUtils.getVersionUtils().registerCraft(BukkitAdapter.item(result), key);
        recipe.shape(shape);
        ingredients.forEach((letter, material) -> recipe.setIngredient(letter, Materials.type(material)));
        Bukkit.addRecipe(recipe);
    }
}
