package fr.ph1lou.werewolfapi.utils;

import fr.ph1lou.werewolfapi.enums.BannerColor;
import fr.ph1lou.werewolfapi.enums.BannerPattern;
import fr.ph1lou.werewolfapi.enums.TextColor;
import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.spi.ItemEditor;
import fr.ph1lou.werewolfapi.platform.spi.Platforms;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@SuppressWarnings("UnusedReturnValue")
public class ItemBuilder {

    private final ItemEditor editor;

    /**
     * Seul le type compte : avant la 1.13, utiliser {@code new ItemBuilder(material.getStack())} pour garder la variante
     * (couleur d'une laine, d'un colorant…).
     */
    public ItemBuilder(UniversalMaterial material) {
        this.editor = Platforms.get().getItems().edit(material);
    }

    public ItemBuilder(GameItem item) {
        this.editor = Platforms.get().getItems().edit(item);
    }

    /**
     * Teint une armure en cuir.
     *
     * @param rgb par exemple 0xFF0000 pour du rouge
     */
    public ItemBuilder setColor(int rgb) {
        this.editor.setColor(rgb);
        return this;
    }

    public ItemBuilder setGlow(boolean glow) {
        if (glow) {
            return this.addEnchant(UniversalEnchantment.KNOCKBACK, 1).hideEnchantments();
        }
        this.editor.clearEnchantments();
        return this;
    }

    public ItemBuilder setUnbreakable(boolean unbreakable) {
        this.editor.setUnbreakable(unbreakable);
        return this;
    }

    public ItemBuilder addPattern(BannerColor color, BannerPattern pattern) {
        this.editor.addPattern(color, pattern);
        return this;
    }

    public ItemBuilder setAmount(int amount) {
        this.editor.setAmount(amount);
        return this;
    }

    /**
     * @param uuid l'UUID Mojang du joueur, pour obtenir sa peau
     */
    public ItemBuilder setHead(String owner, UUID uuid) {
        this.editor.setHead(owner, uuid);
        return this;
    }

    /**
     * Le nom est blanc s'il ne commence pas par une autre couleur.
     */
    public ItemBuilder setDisplayName(String displayname) {
        this.editor.setDisplayName(TextColor.WHITE + displayname);
        return this;
    }

    public ItemBuilder setLore(List<String> lores) {
        this.editor.setLore(lores.stream().map(lore -> TextColor.WHITE + lore).collect(Collectors.toList()));
        return this;
    }

    public ItemBuilder setLore(String lore) {
        return this.setLore(Collections.singletonList(lore));
    }

    public ItemBuilder addEnchant(UniversalEnchantment universalEnchantment, int level) {
        this.editor.addEnchantment(universalEnchantment, level);
        return this;
    }

    public ItemBuilder removeEnchant(UniversalEnchantment enchantment) {
        this.editor.removeEnchantment(enchantment);
        return this;
    }

    public ItemBuilder hideEnchantments() {
        this.editor.hideEnchantments();
        return this;
    }

    public GameItem build() {
        return this.editor.build();
    }
}
