package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameBlock;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.platform.events.BlockExperienceEvent;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.events.CraftPreviewEvent;
import fr.ph1lou.werewolfapi.platform.events.DamageCause;
import fr.ph1lou.werewolfapi.platform.events.DamageEvent;
import fr.ph1lou.werewolfapi.platform.events.EntityDropsEvent;
import fr.ph1lou.werewolfapi.platform.events.LeavesDecayingEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerArrivalEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerBreakBlockEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerClickEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerClickPlayerEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerCloseInventoryEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerConsumeEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerCraftEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerDamageEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerHitEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerKilledEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerMovementEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerPlaceBlockEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerPortalCrossingEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerTeleportationEvent;
import fr.ph1lou.werewolfapi.versions.HandUtils;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExpEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.LeavesDecayEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.projectiles.ProjectileSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Construit les événements de {@code platform.events} à partir de ceux de Bukkit. Chaque vue lit et modifie
 * l'événement d'origine : rien n'est recopié.
 */
final class ServerEvents {

    private ServerEvents() {
    }

    static void register() {
        EventBridges.register(DamageEvent.class, EntityDamageEvent.class, Damage::new);
        EventBridges.register(PlayerDamageEvent.class, EntityDamageEvent.class,
                event -> event.getEntity() instanceof Player ? new PlayerDamage(event) : null);
        EventBridges.register(PlayerHitEvent.class, EntityDamageByEntityEvent.class,
                event -> event.getEntity() instanceof Player ? new PlayerHit(event) : null);
        EventBridges.register(PlayerConsumeEvent.class, PlayerItemConsumeEvent.class, Consume::new);
        EventBridges.register(PlayerCloseInventoryEvent.class, InventoryCloseEvent.class,
                event -> event.getPlayer() instanceof Player ? new CloseInventory((Player) event.getPlayer()) : null);
        EventBridges.register(PlayerBreakBlockEvent.class, BlockBreakEvent.class, BreakBlock::new);
        EventBridges.register(PlayerPlaceBlockEvent.class, BlockPlaceEvent.class, PlaceBlock::new);
        EventBridges.register(LeavesDecayingEvent.class, LeavesDecayEvent.class, LeavesDecaying::new);
        EventBridges.register(PlayerMovementEvent.class, PlayerMoveEvent.class, Movement::new);
        EventBridges.register(PlayerClickEvent.class, PlayerInteractEvent.class, Click::new);
        EventBridges.register(PlayerClickPlayerEvent.class, PlayerInteractAtEntityEvent.class,
                event -> event.getRightClicked() instanceof Player ? new ClickPlayer(event) : null);
        EventBridges.register(PlayerKilledEvent.class, PlayerDeathEvent.class, Killed::new);
        EventBridges.register(EntityDropsEvent.class, EntityDeathEvent.class, Drops::new);
        EventBridges.register(PlayerTeleportationEvent.class, PlayerTeleportEvent.class, Teleportation::new);
        EventBridges.register(PlayerPortalCrossingEvent.class, PlayerPortalEvent.class, PortalCrossing::new);
        EventBridges.register(CraftPreviewEvent.class, PrepareItemCraftEvent.class, CraftPreview::new);
        EventBridges.register(PlayerCraftEvent.class, CraftItemEvent.class,
                event -> event.getWhoClicked() instanceof Player ? new Craft(event) : null);
        EventBridges.register(BlockExperienceEvent.class, BlockExpEvent.class, Experience::new);
        EventBridges.register(PlayerArrivalEvent.class, PlayerJoinEvent.class, event -> new Arrival(event.getPlayer()));
    }

    @Nullable
    private static OnlinePlayer playerOrNull(@Nullable Object source) {
        return source instanceof Player ? BukkitAdapter.player((Player) source) : null;
    }

    private static boolean isType(@Nullable ItemStack item, UniversalMaterial material) {
        return item != null && item.getType() == Materials.type(material);
    }

    private abstract static class Cancelling implements CancellableEvent {

        private final Cancellable source;

        private Cancelling(Cancellable source) {
            this.source = source;
        }

        @Override
        public boolean isCancelled() {
            return this.source.isCancelled();
        }

        @Override
        public void setCancelled(boolean cancelled) {
            this.source.setCancelled(cancelled);
        }
    }

    private static class Damage extends Cancelling implements DamageEvent {

        private final EntityDamageEvent event;

        private Damage(EntityDamageEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public @NotNull DamageCause getCause() {
            try {
                return DamageCause.valueOf(this.event.getCause().name());
            } catch (IllegalArgumentException exception) {
                return DamageCause.OTHER;
            }
        }

        @Override
        public double getDamage() {
            return this.event.getDamage();
        }

        @Override
        public void setDamage(double damage) {
            this.event.setDamage(damage);
        }

        @Override
        public double getFinalDamage() {
            return this.event.getFinalDamage();
        }
    }

    private static class PlayerDamage extends Damage implements PlayerDamageEvent {

        private final OnlinePlayer player;

        private PlayerDamage(EntityDamageEvent event) {
            super(event);
            this.player = BukkitAdapter.player((Player) event.getEntity());
        }

        @Override
        public OnlinePlayer getPlayer() {
            return this.player;
        }
    }

    private static final class PlayerHit extends PlayerDamage implements PlayerHitEvent {

        private final Entity damager;

        private PlayerHit(EntityDamageByEntityEvent event) {
            super(event);
            this.damager = event.getDamager();
        }

        @Override
        public @Nullable OnlinePlayer getMeleeAttacker() {
            return playerOrNull(this.damager);
        }

        @Override
        public @Nullable OnlinePlayer getArrowShooter() {
            if (!(this.damager instanceof Arrow)) {
                return null;
            }
            ProjectileSource shooter = ((Arrow) this.damager).getShooter();
            return playerOrNull(shooter);
        }
    }

    private static final class Consume extends Cancelling implements PlayerConsumeEvent {

        private final PlayerItemConsumeEvent event;

        private Consume(PlayerItemConsumeEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public boolean isItem(@NotNull UniversalMaterial material) {
            return isType(this.event.getItem(), material);
        }

        @Override
        public boolean isExactly(@NotNull UniversalMaterial material) {
            ItemStack item = this.event.getItem();
            return Materials.stack(material, item.getAmount()).equals(item);
        }

        @Override
        public boolean isEdible() {
            return this.event.getItem().getType().isEdible();
        }
    }

    private static final class CloseInventory implements PlayerCloseInventoryEvent {

        private final OnlinePlayer player;

        private CloseInventory(Player player) {
            this.player = BukkitAdapter.player(player);
        }

        @Override
        public OnlinePlayer getPlayer() {
            return this.player;
        }
    }

    private static final class Arrival implements PlayerArrivalEvent {

        private final OnlinePlayer player;

        private Arrival(Player player) {
            this.player = BukkitAdapter.player(player);
        }

        @Override
        public OnlinePlayer getPlayer() {
            return this.player;
        }
    }

    private static final class BreakBlock extends Cancelling implements PlayerBreakBlockEvent {

        private final BlockBreakEvent event;

        private BreakBlock(BlockBreakEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public GameBlock getBlock() {
            return BukkitAdapter.block(this.event.getBlock());
        }

        @Override
        public int getExperience() {
            return this.event.getExpToDrop();
        }
    }

    private static final class PlaceBlock extends Cancelling implements PlayerPlaceBlockEvent {

        private final BlockPlaceEvent event;

        private PlaceBlock(BlockPlaceEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public GameBlock getBlock() {
            return BukkitAdapter.block(this.event.getBlock());
        }
    }

    private static final class LeavesDecaying extends Cancelling implements LeavesDecayingEvent {

        private final LeavesDecayEvent event;

        private LeavesDecaying(LeavesDecayEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public GameBlock getBlock() {
            return BukkitAdapter.block(this.event.getBlock());
        }
    }

    private static final class Movement extends Cancelling implements PlayerMovementEvent {

        private final PlayerMoveEvent event;

        private Movement(PlayerMoveEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public Position getFrom() {
            return BukkitAdapter.position(this.event.getFrom());
        }

        @Override
        public @Nullable Position getTo() {
            return BukkitAdapter.position(this.event.getTo());
        }
    }

    private static final class Click extends Cancelling implements PlayerClickEvent {

        private final PlayerInteractEvent event;

        private Click(PlayerInteractEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public boolean isRightClick() {
            return this.event.getAction() == Action.RIGHT_CLICK_AIR || this.event.getAction() == Action.RIGHT_CLICK_BLOCK;
        }

        @Override
        public @Nullable GameBlock getRightClickedBlock() {
            return this.event.getAction() == Action.RIGHT_CLICK_BLOCK && this.event.getClickedBlock() != null
                    ? BukkitAdapter.block(this.event.getClickedBlock())
                    : null;
        }

        @Override
        public boolean isItem(@NotNull UniversalMaterial material) {
            return isType(this.event.getItem(), material);
        }

        @Override
        public boolean isOffHand() {
            return HandUtils.isOffHand(this.event);
        }
    }

    private static final class ClickPlayer extends Cancelling implements PlayerClickPlayerEvent {

        private final PlayerInteractAtEntityEvent event;

        private ClickPlayer(PlayerInteractAtEntityEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public OnlinePlayer getTarget() {
            return BukkitAdapter.player((Player) this.event.getRightClicked());
        }

        @Override
        public boolean isOffHand() {
            return HandUtils.isOffHand(this.event);
        }
    }

    private static final class Killed implements PlayerKilledEvent {

        private final PlayerDeathEvent event;

        private Killed(PlayerDeathEvent event) {
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getEntity());
        }

        @Override
        public @Nullable OnlinePlayer getKiller() {
            return playerOrNull(this.event.getEntity().getKiller());
        }
    }

    private static final class Drops implements EntityDropsEvent {

        private final EntityDeathEvent event;

        private Drops(EntityDeathEvent event) {
            this.event = event;
        }

        @Override
        public String getEntityName() {
            return this.event.getEntity().getType().name();
        }

        @Override
        public void clearDrops() {
            this.event.getDrops().clear();
        }

        @Override
        public void addDrop(@NotNull GameItem item) {
            this.event.getDrops().add(BukkitAdapter.item(item));
        }

        @Override
        public void replaceDrops(@NotNull UniversalMaterial from, @NotNull UniversalMaterial to) {
            List<ItemStack> drops = this.event.getDrops();
            for (int i = drops.size() - 1; i >= 0; i--) {
                ItemStack drop = drops.get(i);
                if (isType(drop, from)) {
                    drops.remove(i);
                    drops.add(Materials.stack(to, drop.getAmount()));
                }
            }
        }
    }

    private static class Teleportation extends Cancelling implements PlayerTeleportationEvent {

        private final PlayerTeleportEvent event;

        private Teleportation(PlayerTeleportEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public boolean isNetherPortal() {
            return this.event.getCause() == PlayerTeleportEvent.TeleportCause.NETHER_PORTAL;
        }

        @Override
        public boolean isEndPortal() {
            return this.event.getCause() == PlayerTeleportEvent.TeleportCause.END_PORTAL;
        }
    }

    private static final class PortalCrossing extends Teleportation implements PlayerPortalCrossingEvent {

        private PortalCrossing(PlayerPortalEvent event) {
            super(event);
        }
    }

    private static final class CraftPreview implements CraftPreviewEvent {

        private final PrepareItemCraftEvent event;

        private CraftPreview(PrepareItemCraftEvent event) {
            this.event = event;
        }

        @Override
        public boolean isResult(@NotNull UniversalMaterial... materials) {
            ItemStack result = this.event.getInventory().getResult();
            for (UniversalMaterial material : materials) {
                if (isType(result, material)) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public @Nullable UniversalMaterial getResultType() {
            ItemStack result = this.event.getInventory().getResult();
            return result == null ? null : Materials.ofType(result.getType());
        }

        @Override
        public void setResult(@Nullable GameItem result) {
            this.event.getInventory().setResult(BukkitAdapter.item(result));
        }
    }

    private static final class Craft extends Cancelling implements PlayerCraftEvent {

        private final CraftItemEvent event;

        private Craft(CraftItemEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player((Player) this.event.getWhoClicked());
        }

        @Override
        public boolean isResult(@NotNull UniversalMaterial material) {
            return isType(this.event.getRecipe().getResult(), material);
        }
    }

    private static final class Experience implements BlockExperienceEvent {

        private final BlockExpEvent event;

        private Experience(BlockExpEvent event) {
            this.event = event;
        }

        @Override
        public int getExperience() {
            return this.event.getExpToDrop();
        }

        @Override
        public void setExperience(int experience) {
            this.event.setExpToDrop(experience);
        }
    }
}
