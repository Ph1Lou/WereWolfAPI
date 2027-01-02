package fr.ph1lou.werewolfapi.platform.spi;

import fr.ph1lou.werewolfapi.enums.BannerColor;
import fr.ph1lou.werewolfapi.enums.BannerPattern;
import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.platform.GameItem;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * Item en cours de construction. Les addons utilisent {@link fr.ph1lou.werewolfapi.utils.ItemBuilder}.
 */
public interface ItemEditor {

    void setAmount(int amount);

    void setDisplayName(@NotNull String name);

    void setLore(@NotNull List<String> lines);

    /**
     * Teint une armure en cuir.
     */
    void setColor(int rgb);

    void setUnbreakable(boolean unbreakable);

    void addPattern(@NotNull BannerColor color, @NotNull BannerPattern pattern);

    /**
     * @param uuid l'UUID Mojang du joueur, pour obtenir sa peau
     */
    void setHead(@NotNull String owner, @NotNull UUID uuid);

    /**
     * Sans limite de niveau. Sur un livre enchanté, l'enchantement est celui que donne le livre.
     */
    void addEnchantment(@NotNull UniversalEnchantment enchantment, int level);

    void removeEnchantment(@NotNull UniversalEnchantment enchantment);

    void clearEnchantments();

    void hideEnchantments();

    GameItem build();
}
