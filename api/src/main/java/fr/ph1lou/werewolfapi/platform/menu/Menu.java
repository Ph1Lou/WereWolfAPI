package fr.ph1lou.werewolfapi.platform.menu;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.spi.Platforms;
import org.jetbrains.annotations.NotNull;

/**
 * Menu de 1 à 6 lignes de 9 cases, affiché dans un inventaire.
 *
 * <pre>{@code
 * Menu.builder("map", new MapsGUI())
 *         .rows(3)
 *         .title(game.translate("werewolf.menus.map.name"))
 *         .build()
 *         .open(player);
 * }</pre>
 */
public final class Menu {

    private final String id;
    private final MenuProvider provider;
    private final String title;
    private final int rows;

    private Menu(Builder builder) {
        this.id = builder.id;
        this.provider = builder.provider;
        this.title = builder.title;
        this.rows = builder.rows;
    }

    public static Builder builder(@NotNull String id, @NotNull MenuProvider provider) {
        return new Builder(id, provider);
    }

    public void open(@NotNull OnlinePlayer player) {
        this.open(player, 0);
    }

    /**
     * @param page la page à afficher, que le contenu lit avec {@link MenuContents#getPage()} ; 0 pour la première
     */
    public void open(@NotNull OnlinePlayer player, int page) {
        Platforms.get().openMenu(this.id, this.title, this.rows, this.provider, player, page);
    }

    public static final class Builder {

        private final String id;
        private final MenuProvider provider;
        private String title = "";
        private int rows = 6;

        private Builder(String id, MenuProvider provider) {
            this.id = id;
            this.provider = provider;
        }

        public Builder rows(int rows) {
            this.rows = rows;
            return this;
        }

        /**
         * Un titre trop long est coupé à ce que la version du serveur accepte.
         */
        public Builder title(@NotNull String title) {
            this.title = title;
            return this;
        }

        public Menu build() {
            return new Menu(this);
        }
    }
}
