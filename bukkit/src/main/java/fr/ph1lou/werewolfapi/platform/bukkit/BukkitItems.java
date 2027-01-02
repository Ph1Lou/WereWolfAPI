package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.spi.ItemEditor;
import fr.ph1lou.werewolfapi.platform.spi.PlatformItems;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

final class BukkitItems implements PlatformItems {

    @Override
    public GameItem create(@NotNull UniversalMaterial material, int amount) {
        return BukkitAdapter.item(Materials.stack(material, amount));
    }

    @Override
    public ItemEditor edit(@NotNull UniversalMaterial material) {
        return new BukkitItemEditor(new ItemStack(Materials.type(material)));
    }

    @Override
    public ItemEditor edit(@NotNull GameItem item) {
        return new BukkitItemEditor(BukkitAdapter.item(item));
    }

    @Override
    public boolean isSupported(@NotNull UniversalMaterial material) {
        return Materials.type(material) != null;
    }

    @Override
    public boolean isSupported(@NotNull UniversalEnchantment enchantment) {
        return Effects.find(enchantment) != null;
    }

    @Override
    public boolean isSupported(@NotNull UniversalPotionEffectType type) {
        return Effects.find(type) != null;
    }
}
