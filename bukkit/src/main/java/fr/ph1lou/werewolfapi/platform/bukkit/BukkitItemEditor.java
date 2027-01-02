package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.BannerColor;
import fr.ph1lou.werewolfapi.enums.BannerPattern;
import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.spi.ItemEditor;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import fr.ph1lou.werewolfapi.versions.VersionedField;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.block.banner.Pattern;
import org.bukkit.block.banner.PatternType;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

final class BukkitItemEditor implements ItemEditor {

    private final ItemStack item;

    /**
     * @param item n'appartient qu'à cet objet
     */
    BukkitItemEditor(ItemStack item) {
        this.item = item;
    }

    private <M extends ItemMeta> void edit(Class<M> type, Consumer<M> change) {
        M meta = type.cast(this.item.getItemMeta());
        change.accept(meta);
        this.item.setItemMeta(meta);
    }

    @Override
    public void setAmount(int amount) {
        this.item.setAmount(amount);
    }

    @Override
    public void setDisplayName(@NotNull String name) {
        this.edit(ItemMeta.class, meta -> meta.setDisplayName(name));
    }

    @Override
    public void setLore(@NotNull List<String> lines) {
        this.edit(ItemMeta.class, meta -> meta.setLore(new ArrayList<>(lines)));
    }

    @Override
    public void setColor(int rgb) {
        this.edit(LeatherArmorMeta.class, meta -> meta.setColor(Color.fromRGB(rgb)));
    }

    @Override
    public void setUnbreakable(boolean unbreakable) {
        this.edit(ItemMeta.class, meta -> VersionUtils.getVersionUtils().setItemUnbreakable(meta, unbreakable));
    }

    @Override
    public void addPattern(@NotNull BannerColor color, @NotNull BannerPattern pattern) {
        PatternType type = Objects.requireNonNull(VersionedField.resolve(PatternType.class, pattern.name()));
        this.edit(BannerMeta.class, meta -> meta.addPattern(new Pattern(BukkitAdapter.dye(color), type)));
    }

    @Override
    public void setHead(@NotNull String owner, @NotNull UUID uuid) {
        this.edit(SkullMeta.class, meta ->
                VersionUtils.getVersionUtils().setSkullOwner(meta, Bukkit.getOfflinePlayer(uuid), owner));
    }

    @Override
    public void addEnchantment(@NotNull UniversalEnchantment enchantment, int level) {
        Enchantment type = Effects.type(enchantment);
        this.edit(ItemMeta.class, meta -> {
            if (meta instanceof EnchantmentStorageMeta) {
                ((EnchantmentStorageMeta) meta).addStoredEnchant(type, level, true);
            } else {
                meta.addEnchant(type, level, true);
            }
        });
    }

    @Override
    public void removeEnchantment(@NotNull UniversalEnchantment enchantment) {
        this.item.removeEnchantment(Effects.type(enchantment));
    }

    @Override
    public void clearEnchantments() {
        this.edit(ItemMeta.class, meta -> new ArrayList<>(meta.getEnchants().keySet()).forEach(meta::removeEnchant));
    }

    @Override
    public void hideEnchantments() {
        this.edit(ItemMeta.class, meta -> meta.addItemFlags(ItemFlag.HIDE_ENCHANTS));
    }

    @Override
    public GameItem build() {
        return BukkitAdapter.item(this.item);
    }
}
