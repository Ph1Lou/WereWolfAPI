package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.minuskube.inv.ClickableItem;
import fr.minuskube.inv.InventoryManager;
import fr.minuskube.inv.SmartInventory;
import fr.minuskube.inv.content.InventoryContents;
import fr.minuskube.inv.content.InventoryProvider;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.menu.MenuClick;
import fr.ph1lou.werewolfapi.platform.menu.MenuContents;
import fr.ph1lou.werewolfapi.platform.menu.MenuItem;
import fr.ph1lou.werewolfapi.platform.menu.MenuProvider;
import fr.ph1lou.werewolfapi.platform.spi.Platforms;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Menus affichés dans un coffre, avec SmartInvs.
 */
final class BukkitMenus {

    private static final int COLUMNS = 9;
    private final InventoryManager manager;

    BukkitMenus(JavaPlugin plugin) {
        this.manager = new InventoryManager(plugin);
        this.manager.init();
    }

    void open(String id, String title, int rows, MenuProvider provider, OnlinePlayer player, int page) {
        SmartInventory.builder()
                .id(id)
                .manager(this.manager)
                .provider(new ProviderAdapter(provider))
                .size(rows, COLUMNS)
                .title(VersionUtils.getVersionUtils().limitInventoryTitle(title))
                .closeable(true)
                .build()
                .open(BukkitAdapter.player(player), page);
    }

    private static final class ProviderAdapter implements InventoryProvider {

        private final MenuProvider provider;

        private ProviderAdapter(MenuProvider provider) {
            this.provider = provider;
        }

        @Override
        public void init(Player player, InventoryContents contents) {
            Platforms.guard(this.provider.getClass(), "init",
                    () -> this.provider.init(BukkitAdapter.player(player), new ContentsAdapter(contents))).run();
        }

        @Override
        public void update(Player player, InventoryContents contents) {
            Platforms.guard(this.provider.getClass(), "update",
                    () -> this.provider.update(BukkitAdapter.player(player), new ContentsAdapter(contents))).run();
        }
    }

    private static final class ContentsAdapter implements MenuContents {

        private final InventoryContents contents;

        private ContentsAdapter(InventoryContents contents) {
            this.contents = contents;
        }

        @Nullable
        private static ClickableItem adapt(@Nullable MenuItem item) {
            return item == null ? null : ClickableItem.of(BukkitAdapter.item(item.getItem()), event -> item.click(new Click(event)));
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

    private static final class Click implements MenuClick {

        private final InventoryClickEvent event;

        private Click(InventoryClickEvent event) {
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player((Player) this.event.getWhoClicked());
        }

        @Override
        public boolean isLeftClick() {
            return this.event.isLeftClick();
        }

        @Override
        public boolean isRightClick() {
            return this.event.isRightClick();
        }

        @Override
        public boolean isShiftClick() {
            return this.event.isShiftClick();
        }

        @Override
        public GameItem getCurrentItem() {
            return BukkitAdapter.item(this.event.getCurrentItem());
        }

        @Override
        public void setCurrentItem(GameItem item) {
            this.event.setCurrentItem(BukkitAdapter.item(item));
        }
    }
}
