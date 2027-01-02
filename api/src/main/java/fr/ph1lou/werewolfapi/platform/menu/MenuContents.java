package fr.ph1lou.werewolfapi.platform.menu;

import fr.ph1lou.werewolfapi.platform.GameItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Cases d'un menu ouvert. Les lignes et les colonnes commencent à 0.
 */
public interface MenuContents {

    /**
     * @param item null pour vider la case
     */
    void set(int row, int column, @Nullable MenuItem item);

    /**
     * @return l'item de la case, ou null si elle est vide
     */
    @Nullable
    GameItem getItem(int row, int column);

    void fillBorders(@NotNull MenuItem item);

    /**
     * @return la page demandée à l'ouverture, 0 pour la première
     */
    int getPage();
}
