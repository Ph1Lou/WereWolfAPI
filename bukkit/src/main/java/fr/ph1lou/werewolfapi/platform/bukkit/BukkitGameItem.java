package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameItem;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BukkitGameItem implements GameItem {

    private final ItemStack item;

    BukkitGameItem(ItemStack item) {
        this.item = item.clone();
    }

    /**
     * Copie : un GameItem ne change jamais.
     */
    ItemStack toItemStack() {
        return this.item.clone();
    }

    @Override
    public @Nullable UniversalMaterial getMaterial() {
        return Materials.ofType(this.item.getType());
    }

    @Override
    public boolean is(@NotNull UniversalMaterial material) {
        return this.item.getType() == Materials.type(material);
    }

    @Override
    public String getTypeName() {
        return this.item.getType().name();
    }

    @Override
    public int getAmount() {
        return this.item.getAmount();
    }

    @Override
    public GameItem withAmount(int amount) {
        ItemStack copy = this.item.clone();
        copy.setAmount(amount);
        return new BukkitGameItem(copy);
    }

    @Override
    public @Nullable String getDisplayName() {
        ItemMeta meta = this.item.getItemMeta();
        return meta != null && meta.hasDisplayName() ? meta.getDisplayName() : null;
    }

    @Override
    public boolean isSimilar(@Nullable GameItem other) {
        return other instanceof BukkitGameItem && this.item.isSimilar(((BukkitGameItem) other).item);
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof BukkitGameItem && this.item.equals(((BukkitGameItem) object).item);
    }

    @Override
    public int hashCode() {
        return this.item.hashCode();
    }

    @Override
    public String toString() {
        return this.item.toString();
    }
}
