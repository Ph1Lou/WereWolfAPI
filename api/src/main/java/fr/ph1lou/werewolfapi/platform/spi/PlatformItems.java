package fr.ph1lou.werewolfapi.platform.spi;

import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.platform.GameItem;
import org.jetbrains.annotations.NotNull;

/**
 * Création des items, et ce qui existe sur cette version du serveur.
 */
public interface PlatformItems {

    /**
     * Si le matériau n'existe pas sur cette version, un item proche le remplace.
     */
    GameItem create(@NotNull UniversalMaterial material, int amount);

    /**
     * Commence un item neuf de ce type, sans sa variante (couleur, essence) avant la 1.13.
     */
    ItemEditor edit(@NotNull UniversalMaterial material);

    /**
     * Commence une copie modifiable de cet item.
     */
    ItemEditor edit(@NotNull GameItem item);

    boolean isSupported(@NotNull UniversalMaterial material);

    boolean isSupported(@NotNull UniversalEnchantment enchantment);

    boolean isSupported(@NotNull UniversalPotionEffectType type);
}
