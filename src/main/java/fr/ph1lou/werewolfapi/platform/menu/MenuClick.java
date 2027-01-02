package fr.ph1lou.werewolfapi.platform.menu;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitAdapter;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import fr.ph1lou.werewolfapi.platform.GameItem;

/**
 * Clic d'un joueur sur une case d'un menu.
 */
public final class MenuClick {

    private final InventoryClickEvent event;

    MenuClick(InventoryClickEvent event) {
        this.event = event;
    }

    public OnlinePlayer getPlayer() {
        return BukkitAdapter.player((Player) this.event.getWhoClicked());
    }

    public boolean isLeftClick() {
        return this.event.isLeftClick();
    }

    public boolean isRightClick() {
        return this.event.isRightClick();
    }

    public boolean isShiftClick() {
        return this.event.isShiftClick();
    }

    public GameItem getCurrentItem() {
        return BukkitAdapter.item(this.event.getCurrentItem());
    }

    /**
     * Change l'item affiché dans la case cliquée, jusqu'à la prochaine mise à jour du menu.
     */
    public void setCurrentItem(GameItem item) {
        this.event.setCurrentItem(BukkitAdapter.item(item));
    }
}
