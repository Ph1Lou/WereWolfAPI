package fr.ph1lou.werewolfapi.platform.menu;

import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;

/**
 * Clic d'un joueur sur une case d'un menu.
 */
public interface MenuClick {

    OnlinePlayer getPlayer();

    boolean isLeftClick();

    boolean isRightClick();

    boolean isShiftClick();

    GameItem getCurrentItem();

    /**
     * Change l'item affiché dans la case cliquée, jusqu'à la prochaine mise à jour du menu.
     */
    void setCurrentItem(GameItem item);
}
