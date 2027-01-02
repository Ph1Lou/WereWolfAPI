package fr.ph1lou.werewolfapi.platform.menu;

import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.spi.Platforms;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

/**
 * Une case d'un menu : un item, et ce que fait un clic dessus.
 */
public final class MenuItem {

    private final GameItem item;
    private final Consumer<MenuClick> action;

    private MenuItem(GameItem item, Consumer<MenuClick> action) {
        this.item = item;
        this.action = action;
    }

    public static MenuItem of(@NotNull GameItem item, @NotNull Consumer<MenuClick> action) {
        return new MenuItem(item, action);
    }

    /**
     * Item seulement affiché : un clic ne fait rien.
     */
    public static MenuItem display(@NotNull GameItem item) {
        return new MenuItem(item, click -> {
        });
    }

    public GameItem getItem() {
        return this.item;
    }

    /**
     * Appelée par le serveur quand un joueur clique sur la case.
     */
    public void click(@NotNull MenuClick click) {
        Platforms.guard(this.action.getClass(), "click", () -> this.action.accept(click)).run();
    }
}
