package fr.ph1lou.werewolfapi.utils;

import fr.ph1lou.werewolfapi.enums.BannerColor;
import fr.ph1lou.werewolfapi.enums.BannerPattern;
import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitAdapter;
import fr.ph1lou.werewolfapi.platform.bukkit.Effects;
import fr.ph1lou.werewolfapi.platform.bukkit.Materials;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@SuppressWarnings("UnusedReturnValue")
public class ItemBuilder {

    private final ItemStack stack;

    /**
     * Seul le type compte : avant la 1.13, utiliser {@code new ItemBuilder(material.getStack())} pour garder la variante
     * (couleur d'une laine, d'un colorant…).
     */
    public ItemBuilder(UniversalMaterial material) {
        stack = new ItemStack(Materials.type(material));
    }

    public ItemBuilder(GameItem item) {
        stack = BukkitAdapter.item(item);
    }

    private ItemMeta getItemMeta() {
        return stack.getItemMeta();
    }

    private void setItemMeta(ItemMeta meta) {
        stack.setItemMeta(meta);
    }

    /**
     * Teint une armure en cuir.
     *
     * @param rgb par exemple 0xFF0000 pour du rouge
     */
    public ItemBuilder setColor(int rgb) {
        LeatherArmorMeta meta = (LeatherArmorMeta) stack.getItemMeta();
        assert meta != null;
        meta.setColor(Color.fromRGB(rgb));
        setItemMeta(meta);
        return this;
    }

    public ItemBuilder setGlow(boolean glow) {
        if (glow) {
            addEnchant(UniversalEnchantment.KNOCKBACK, 1);
            hideEnchantments();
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


    public ItemBuilder addPattern(BannerColor color, BannerPattern pattern) {
        PatternType type = Objects.requireNonNull(VersionedField.resolve(PatternType.class, pattern.name()));
        BannerMeta meta = (BannerMeta) stack.getItemMeta();
        assert meta != null;
        meta.addPattern(new Pattern(BukkitAdapter.dye(color), type));
        setItemMeta(meta);
        return this;
    }

    public ItemBuilder setAmount(int amount) {
        stack.setAmount(amount);
        return this;
    }

    /**
     * @param uuid l'UUID Mojang du joueur, pour obtenir sa peau
     */
    public ItemBuilder setHead(String owner, UUID uuid) {
        SkullMeta meta = (SkullMeta) stack.getItemMeta();
        assert meta != null;
        VersionUtils.getVersionUtils().setSkullOwner(meta, Bukkit.getOfflinePlayer(uuid), owner);
        setItemMeta(meta);
        return this;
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

    public ItemBuilder addEnchant(UniversalEnchantment universalEnchantment, int level) {
        Enchantment enchantment = Effects.type(universalEnchantment);
        ItemMeta meta = getItemMeta();
        if (meta instanceof EnchantmentStorageMeta) {
            ((EnchantmentStorageMeta) meta).addStoredEnchant(enchantment, level, true);
        } else meta.addEnchant(enchantment, level, true);
        setItemMeta(meta);
        return this;
    }

    public ItemBuilder removeEnchant(UniversalEnchantment enchantment) {
        stack.removeEnchantment(Effects.type(enchantment));
        return this;
    }

    public ItemBuilder hideEnchantments() {
        ItemMeta meta = getItemMeta();
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        setItemMeta(meta);
        return this;
    }

    public GameItem build() {
        return BukkitAdapter.item(stack);
    }
}