package fr.ph1lou.werewolfapi.utils;

import fr.ph1lou.werewolfapi.enums.BannerColor;
import fr.ph1lou.werewolfapi.enums.BannerPattern;
import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@SuppressWarnings("UnusedReturnValue")
public class ItemBuilder {

    private final ItemStack stack;

    public ItemBuilder(Material mat) {
        stack = new ItemStack(mat);
    }

    /**
     * Seul le type compte : avant la 1.13, utiliser {@code new ItemBuilder(material.getStack())} pour garder la variante
     * (couleur d'une laine, d'un colorant…).
     */
    public ItemBuilder(UniversalMaterial material) {
        this(material.getType());
    }

    public ItemBuilder(ItemStack itemStack) {
        stack = itemStack;
    }

    public ItemMeta getItemMeta() {
        return stack.getItemMeta();
    }

    public ItemBuilder setItemMeta(ItemMeta meta) {
        stack.setItemMeta(meta);
        return this;
    }

    public ItemBuilder setColor(Color color) {
        LeatherArmorMeta meta = (LeatherArmorMeta) stack.getItemMeta();
        assert meta != null;
        meta.setColor(color);
        setItemMeta(meta);
        return this;
    }

    public ItemBuilder setGlow(boolean glow) {
        if (glow) {
            addEnchant(Enchantment.KNOCKBACK, 1);
            addItemFlag(ItemFlag.HIDE_ENCHANTS);
        } else {
            ItemMeta meta = getItemMeta();
            for (Enchantment enchantment : new ArrayList<>(meta.getEnchants().keySet())) {
                meta.removeEnchant(enchantment);
            }
            setItemMeta(meta);
        }
        return this;
    }

    public ItemBuilder setUnbreakable(boolean unbreakable) {
        ItemMeta meta = stack.getItemMeta();
        assert meta != null;
        VersionUtils.getVersionUtils().setItemUnbreakable(meta, unbreakable);
        stack.setItemMeta(meta);
        return this;
    }


    public ItemBuilder addPattern(Pattern pattern) {
        BannerMeta meta = (BannerMeta) stack.getItemMeta();
        assert meta != null;
        meta.addPattern(pattern);
        setItemMeta(meta);
        return this;
    }

    public ItemBuilder addPattern(BannerColor color, BannerPattern pattern) {
        PatternType type = Objects.requireNonNull(VersionedField.resolve(PatternType.class, pattern.name()));
        return this.addPattern(new Pattern(DyeColor.valueOf(color.name()), type));
    }

    public ItemBuilder setAmount(int amount) {
        stack.setAmount(amount);
        return this;
    }

    public ItemBuilder setHead(String owner, OfflinePlayer offlinePlayer) {
        SkullMeta meta = (SkullMeta) stack.getItemMeta();
        assert meta != null;
        VersionUtils.getVersionUtils().setSkullOwner(meta, offlinePlayer, owner);
        setItemMeta(meta);
        return this;
    }

    /**
     * @param uuid l'UUID Mojang du joueur, pour obtenir sa peau
     */
    public ItemBuilder setHead(String owner, UUID uuid) {
        return this.setHead(owner, Bukkit.getOfflinePlayer(uuid));
    }

    public ItemBuilder setDisplayName(String displayname) {
        ItemMeta meta = getItemMeta();
        meta.setDisplayName(ChatColor.WHITE + displayname);
        setItemMeta(meta);
        return this;
    }

    public ItemBuilder setLore(List<String> lores) {
        ItemMeta meta = getItemMeta();
        meta.setLore(lores
                .stream()
                .map(lore -> ChatColor.WHITE + lore)
                .collect(Collectors.toList()));
        setItemMeta(meta);
        return this;
    }

    public ItemBuilder setLore(String lore) {
        ArrayList<String> loreList = new ArrayList<>();
        loreList.add(ChatColor.WHITE + lore);
        ItemMeta meta = getItemMeta();
        meta.setLore(loreList);
        setItemMeta(meta);
        return this;
    }

    public ItemBuilder addEnchant(Enchantment enchantment, int level) {
        ItemMeta meta = getItemMeta();
        if (meta instanceof EnchantmentStorageMeta) {
            ((EnchantmentStorageMeta) meta).addStoredEnchant(enchantment, level, true);
        } else meta.addEnchant(enchantment, level, true);
        setItemMeta(meta);
        return this;
    }

    public ItemBuilder addEnchant(UniversalEnchantment enchantment, int level) {
        return this.addEnchant(enchantment.getEnchantment(), level);
    }

    public ItemBuilder addItemFlag(ItemFlag flag) {
        ItemMeta meta = getItemMeta();
        meta.addItemFlags(flag);
        setItemMeta(meta);
        return this;
    }

    public ItemStack build() {
        return stack;
    }
}