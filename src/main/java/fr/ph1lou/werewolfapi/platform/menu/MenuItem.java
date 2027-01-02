package fr.ph1lou.werewolfapi.platform.menu;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

/**
 * Une case d'un menu : un item, et ce que fait un clic dessus.
 */
public final class MenuItem {

    private final ItemStack item;
    private final Consumer<MenuClick> action;

    private MenuItem(ItemStack item, Consumer<MenuClick> action) {
        this.item = item;
        this.action = action;
    }

    public static MenuItem of(@NotNull ItemStack item, @NotNull Consumer<MenuClick> action) {
        return new MenuItem(item, action);
    }

    /**
     * Item seulement affiché : un clic ne fait rien.
     */
    public static MenuItem display(@NotNull ItemStack item) {
        return new MenuItem(item, click -> {
        });
    }

    public ItemStack getItem() {
        return this.item;
    }

    void click(MenuClick click) {
        this.action.accept(click);
    }
}
