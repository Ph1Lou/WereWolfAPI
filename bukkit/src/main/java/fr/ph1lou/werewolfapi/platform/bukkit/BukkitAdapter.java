package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.platform.ChatMessage;
import fr.ph1lou.werewolfapi.enums.BannerColor;
import fr.ph1lou.werewolfapi.enums.TextColor;
import fr.ph1lou.werewolfapi.platform.GameBlock;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.GameWorld;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.ChatColor;
import org.bukkit.DyeColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Passage entre les types de l'API et ceux de Bukkit, dans les deux sens.
 *
 * <p>À réserver au code qui a encore besoin de Bukkit : chercher « BukkitAdapter » dans un projet donne la liste de
 * ce qu'il reste à migrer.</p>
 */
public final class BukkitAdapter {

    private BukkitAdapter() {
    }

    public static OnlinePlayer player(@NotNull Player player) {
        return new BukkitOnlinePlayer(player);
    }

    public static Player player(@NotNull OnlinePlayer player) {
        return ((BukkitOnlinePlayer) player).getHandle();
    }

    public static GameWorld world(@NotNull World world) {
        return new BukkitGameWorld(world);
    }

    /**
     * @return null si {@code world} est null
     */
    public static World world(@Nullable GameWorld world) {
        return world == null ? null : ((BukkitGameWorld) world).getHandle();
    }

    public static GameBlock block(@NotNull Block block) {
        return new BukkitGameBlock(block);
    }

    public static Block block(@NotNull GameBlock block) {
        return ((BukkitGameBlock) block).getHandle();
    }

    /**
     * @return null si {@code location} est null
     */
    public static Position position(@Nullable Location location) {
        if (location == null) {
            return null;
        }
        World world = location.getWorld();
        return new Position(world == null ? null : world(world), location.getX(), location.getY(), location.getZ(),
                location.getYaw(), location.getPitch());
    }

    /**
     * @return null si {@code position} est null
     */
    public static Location location(@Nullable Position position) {
        if (position == null) {
            return null;
        }
        GameWorld world = position.getWorld();
        return new Location(world == null ? null : world(world), position.getX(), position.getY(), position.getZ(),
                position.getYaw(), position.getPitch());
    }

    /**
     * @return null si {@code item} est null
     */
    public static GameItem item(@Nullable ItemStack item) {
        return item == null ? null : new BukkitGameItem(item);
    }

    /**
     * @return une copie, ou null si {@code item} est null
     */
    public static ItemStack item(@Nullable GameItem item) {
        return item == null ? null : ((BukkitGameItem) item).toItemStack();
    }

    public static ChatColor color(@NotNull TextColor color) {
        return ChatColor.valueOf(color.name());
    }

    public static TextColor color(@NotNull ChatColor color) {
        return TextColor.valueOf(color.name());
    }

    public static DyeColor dye(@NotNull BannerColor color) {
        return DyeColor.valueOf(color.name());
    }

    public static TextComponent component(@NotNull ChatMessage message) {
        TextComponent component = message.getClick() == ChatMessage.Click.NONE
                ? new TextComponent(message.getText())
                : VersionUtils.getVersionUtils().createClickableText(message.getText(), message.getValue(),
                        ClickEvent.Action.valueOf(message.getClick().name()), message.getHover());
        message.getParts().forEach(part -> component.addExtra(component(part)));
        return component;
    }
}
