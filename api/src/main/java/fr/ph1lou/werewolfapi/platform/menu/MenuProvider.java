package fr.ph1lou.werewolfapi.platform.menu;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;

/**
 * Contenu d'un {@link Menu}.
 */
public interface MenuProvider {

    /**
     * Appelée une fois, à l'ouverture du menu.
     */
    void init(OnlinePlayer player, MenuContents contents);

    /**
     * Appelée à chaque tick tant que le menu est ouvert, pour les cases qui peuvent changer.
     */
    default void update(OnlinePlayer player, MenuContents contents) {
    }
}
