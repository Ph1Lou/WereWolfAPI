package fr.ph1lou.werewolfapi.platform.menu;

import fr.minuskube.inv.ClickableItem;
import fr.minuskube.inv.InventoryManager;
import fr.minuskube.inv.SmartInventory;
import fr.minuskube.inv.content.InventoryContents;
import fr.minuskube.inv.content.InventoryProvider;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.addons.IAddonGuard;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitAdapter;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitServer;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import fr.ph1lou.werewolfapi.platform.GameItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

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

    private static final int COLUMNS = 9;

    private final SmartInventory inventory;

    private Menu(SmartInventory inventory) {
        this.inventory = inventory;
    }

    private static InventoryManager getManager() {
        InventoryManager manager = Bukkit.getServer().getServicesManager().load(InventoryManager.class);
        if (manager == null) {
            throw new IllegalStateException("WereWolfPlugin not loaded");
        }
        return manager;
    }

    /**
     * Exécute le code d'un menu, en contenant ses erreurs s'il vient d'un addon.
     */
    static void guard(Class<?> owner, String name, Runnable action) {
        IAddonGuard addonGuard = BukkitServer.getAddonGuard();
        (addonGuard == null ? action : addonGuard.guard(owner, name, action)).run();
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
        this.inventory.open(BukkitAdapter.player(player), page);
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
            return new Menu(SmartInventory.builder()
                    .id(this.id)
                    .manager(getManager())
                    .provider(new ProviderAdapter(this.provider))
                    .size(this.rows, COLUMNS)
                    .title(VersionUtils.getVersionUtils().limitInventoryTitle(this.title))
                    .closeable(true)
                    .build());
        }
    }

    private static final class ProviderAdapter implements InventoryProvider {

        private final MenuProvider provider;

        private ProviderAdapter(MenuProvider provider) {
            this.provider = provider;
        }

        @Override
        public void init(Player player, InventoryContents contents) {
            guard(this.provider.getClass(), "init", () -> this.provider.init(BukkitAdapter.player(player), new ContentsAdapter(contents)));
        }

        @Override
        public void update(Player player, InventoryContents contents) {
            guard(this.provider.getClass(), "update", () -> this.provider.update(BukkitAdapter.player(player), new ContentsAdapter(contents)));
        }
    }

    private static final class ContentsAdapter implements MenuContents {

        private final InventoryContents contents;

        private ContentsAdapter(InventoryContents contents) {
            this.contents = contents;
        }

        @Nullable
        private static ClickableItem adapt(@Nullable MenuItem item) {
            return item == null ? null : ClickableItem.of(BukkitAdapter.item(item.getItem()), event -> item.click(new MenuClick(event)));
        }

        @Override
        public void set(int row, int column, @Nullable MenuItem item) {
            this.contents.set(row, column, adapt(item));
        }

        @Override
        public @Nullable GameItem getItem(int row, int column) {
            return this.contents.get(row, column).map(item -> BukkitAdapter.item(item.getItem())).orElse(null);
        }

        @Override
        public void fillBorders(@NotNull MenuItem item) {
            this.contents.fillBorders(adapt(item));
        }

        @Override
        public int getPage() {
            return this.contents.pagination().getPage();
        }
    }
}
