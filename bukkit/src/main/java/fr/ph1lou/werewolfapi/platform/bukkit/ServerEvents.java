package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.platform.GameBlock;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.platform.PotionDose;
import fr.ph1lou.werewolfapi.platform.events.AnvilResultEvent;
import fr.ph1lou.werewolfapi.platform.events.BlockExperienceEvent;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.events.CraftPreviewEvent;
import fr.ph1lou.werewolfapi.platform.events.DamageCause;
import fr.ph1lou.werewolfapi.platform.events.DamageEvent;
import fr.ph1lou.werewolfapi.platform.events.EnchantingTableEvent;
import fr.ph1lou.werewolfapi.platform.events.EntityDropsEvent;
import fr.ph1lou.werewolfapi.platform.events.FurnaceIgniteEvent;
import fr.ph1lou.werewolfapi.platform.events.ItemEnchantingEvent;
import fr.ph1lou.werewolfapi.platform.events.LeavesDecayingEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerArrivalEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerBreakBlockEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerClickEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerClickItemEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerClickPlayerEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerCloseInventoryEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerConnectionEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerConsumeEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerCraftEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerDamageEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerDepartureEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerDropEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerHitEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerKilledEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerMovementEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerOpenChestEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerPlaceBlockEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerPortalCrossingEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerRespawningEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerRideEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerTalkEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerTeleportationEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerToggleFlyingEvent;
import fr.ph1lou.werewolfapi.platform.events.PlayerTypeCommandEvent;
import fr.ph1lou.werewolfapi.platform.events.PotionSplashedEvent;
import fr.ph1lou.werewolfapi.platform.events.ThrownItemEvent;
import fr.ph1lou.werewolfapi.versions.HandUtils;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Chest;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExpEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.LeavesDecayEvent;
import org.bukkit.event.enchantment.EnchantItemEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.PotionSplashEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.FurnaceBurnEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.projectiles.ProjectileSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
        EventBridges.register(PlayerArrivalEvent.class, PlayerJoinEvent.class, Arrival::new);
        EventBridges.register(PlayerDepartureEvent.class, PlayerQuitEvent.class, Departure::new);
        EventBridges.register(PlayerConnectionEvent.class, PlayerLoginEvent.class, Connection::new);
        EventBridges.register(PlayerDropEvent.class, PlayerDropItemEvent.class, Drop::new);
        EventBridges.register(PlayerTalkEvent.class, AsyncPlayerChatEvent.class, Talk::new);
        EventBridges.register(PlayerTypeCommandEvent.class, PlayerCommandPreprocessEvent.class, TypeCommand::new);
        EventBridges.register(PlayerRespawningEvent.class, PlayerRespawnEvent.class, Respawning::new);
        EventBridges.register(PlayerOpenChestEvent.class, InventoryOpenEvent.class,
                event -> event.getPlayer() instanceof Player && event.getInventory().getHolder() instanceof Chest ? new OpenChest(event) : null);
        EventBridges.register(PlayerToggleFlyingEvent.class, PlayerToggleFlightEvent.class, ToggleFlying::new);
        EventBridges.register(ThrownItemEvent.class, ProjectileLaunchEvent.class, ThrownItem::new);
        EventBridges.register(FurnaceIgniteEvent.class, FurnaceBurnEvent.class, FurnaceIgnite::new);
        EventBridges.register(PotionSplashedEvent.class, PotionSplashEvent.class, PotionSplashed::new);
        EventBridges.register(PlayerClickItemEvent.class, InventoryClickEvent.class,
                event -> event.getWhoClicked() instanceof Player ? new ClickItem(event) : null);
        EventBridges.register(EnchantingTableEvent.class, EnchantItemEvent.class, EnchantingTable::new);
        EventBridges.register(AnvilResultEvent.class, InventoryClickEvent.class, AnvilResult::of);
        registerRide();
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

        @Override
        public GameItem getItem() {
            return BukkitAdapter.item(this.event.getItem());
        }

        @Override
        public List<PotionDose> getPotionEffects() {
            return doses(VersionUtils.getVersionUtils().getPotionEffect(this.event.getItem()));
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

        private final PlayerJoinEvent event;

        private Arrival(PlayerJoinEvent event) {
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public void setMessage(@Nullable String message) {
            this.event.setJoinMessage(message);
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

        @Override
        public void keepInventory() {
            this.event.setKeepInventory(true);
        }

        @Override
        public void keepLevel() {
            this.event.setKeepLevel(true);
        }

        @Override
        public void hideMessage() {
            this.event.setDeathMessage(null);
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

        @Override
        public boolean isExactResult(@NotNull UniversalMaterial material) {
            ItemStack result = this.event.getInventory().getResult();
            return result != null && Materials.stack(material, result.getAmount()).equals(result);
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

        @Override
        public @Nullable GameItem getCraftedItem() {
            return this.event.getSlotType() == InventoryType.SlotType.RESULT
                    ? BukkitAdapter.item(this.event.getCurrentItem())
                    : null;
        }

        @Override
        public List<GameItem> takeIngredients() {
            this.event.setResult(Event.Result.ALLOW);
            this.event.getInventory().setResult(null);
            List<GameItem> remaining = new ArrayList<>();
            for (ItemStack item : this.event.getInventory().getMatrix()) {
                if (item != null && item.getAmount() > 1) {
                    remaining.add(BukkitAdapter.item(item).withAmount(item.getAmount() - 1));
                }
            }
            this.event.getInventory().clear();
            return remaining;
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

    private static final class Departure implements PlayerDepartureEvent {

        private final PlayerQuitEvent event;

        private Departure(PlayerQuitEvent event) {
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public void setMessage(@Nullable String message) {
            this.event.setQuitMessage(message);
        }
    }

    private static final class Connection implements PlayerConnectionEvent {

        private final PlayerLoginEvent event;

        private Connection(PlayerLoginEvent event) {
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public void deny(@NotNull String reason) {
            this.event.disallow(PlayerLoginEvent.Result.KICK_OTHER, reason);
        }
    }

    private static final class Drop extends Cancelling implements PlayerDropEvent {

        private final PlayerDropItemEvent event;

        private Drop(PlayerDropItemEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public GameItem getItem() {
            return BukkitAdapter.item(this.event.getItemDrop().getItemStack());
        }
    }

    private static final class Talk extends Cancelling implements PlayerTalkEvent {

        private final AsyncPlayerChatEvent event;

        private Talk(AsyncPlayerChatEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public String getMessage() {
            return this.event.getMessage();
        }

        @Override
        public String getFormat() {
            return this.event.getFormat();
        }

        @Override
        public void setFormat(@NotNull String format) {
            this.event.setFormat(format);
        }
    }

    private static final class TypeCommand extends Cancelling implements PlayerTypeCommandEvent {

        private final PlayerCommandPreprocessEvent event;

        private TypeCommand(PlayerCommandPreprocessEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public String getLine() {
            return this.event.getMessage();
        }
    }

    private static final class Respawning implements PlayerRespawningEvent {

        private final PlayerRespawnEvent event;

        private Respawning(PlayerRespawnEvent event) {
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }

        @Override
        public void setPosition(@NotNull Position position) {
            this.event.setRespawnLocation(BukkitAdapter.location(position));
        }
    }

    private static final class OpenChest extends Cancelling implements PlayerOpenChestEvent {

        private final InventoryOpenEvent event;

        private OpenChest(InventoryOpenEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player((Player) this.event.getPlayer());
        }

        @Override
        public Position getPosition() {
            return BukkitAdapter.position(((Chest) this.event.getInventory().getHolder()).getLocation());
        }
    }

    private static final class ToggleFlying extends Cancelling implements PlayerToggleFlyingEvent {

        private final PlayerToggleFlightEvent event;

        private ToggleFlying(PlayerToggleFlightEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getPlayer());
        }
    }

    private static final class ThrownItem extends Cancelling implements ThrownItemEvent {

        private final ProjectileLaunchEvent event;

        private ThrownItem(ProjectileLaunchEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public boolean isItem(@NotNull UniversalMaterial material) {
            return material == UniversalMaterial.EGG && this.event.getEntity() instanceof Egg
                    || material == UniversalMaterial.SNOWBALL && this.event.getEntity() instanceof Snowball;
        }
    }

    private static final class FurnaceIgnite extends Cancelling implements FurnaceIgniteEvent {

        private final FurnaceBurnEvent event;

        private FurnaceIgnite(FurnaceBurnEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public GameBlock getBlock() {
            return BukkitAdapter.block(this.event.getBlock());
        }
    }

    private static final class PotionSplashed extends Cancelling implements PotionSplashedEvent {

        private final PotionSplashEvent event;

        private PotionSplashed(PotionSplashEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public List<OnlinePlayer> getPlayers() {
            return this.event.getAffectedEntities().stream()
                    .filter(Player.class::isInstance)
                    .map(entity -> BukkitAdapter.player((Player) entity))
                    .collect(Collectors.toList());
        }

        @Override
        public List<PotionDose> getEffects() {
            return doses(this.event.getPotion().getEffects());
        }
    }

    private static final class ClickItem extends Cancelling implements PlayerClickItemEvent {

        private final InventoryClickEvent event;

        private ClickItem(InventoryClickEvent event) {
            super(event);
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player((Player) this.event.getWhoClicked());
        }

        @Override
        public @Nullable GameItem getItem() {
            return BukkitAdapter.item(this.event.getCurrentItem());
        }
    }

    private static List<PotionDose> doses(Collection<PotionEffect> effects) {
        return effects.stream().map(Dose::new).collect(Collectors.toList());
    }

    private static final class Dose implements PotionDose {

        private final PotionEffect effect;

        private Dose(PotionEffect effect) {
            this.effect = effect;
        }

        @Override
        public @Nullable UniversalPotionEffectType getType() {
            return Effects.ofType(this.effect.getType());
        }

        @Override
        public int getDuration() {
            return this.effect.getDuration();
        }

        @Override
        public int getAmplifier() {
            return this.effect.getAmplifier();
        }

        @Override
        public void give(@NotNull OnlinePlayer player) {
            BukkitAdapter.player(player).addPotionEffect(this.effect);
        }
    }

    /**
     * L'item final est refait à partir de l'item d'origine, sans ses enchantements.
     */
    private abstract static class Enchanting implements ItemEnchantingEvent {

        abstract Map<Enchantment, Integer> getAll();

        abstract ItemStack getSource();

        abstract void setResult(ItemStack result);

        private ItemStack getBare() {
            ItemStack bare = new ItemStack(this.getSource());
            this.getAll().keySet().forEach(bare::removeEnchantment);
            return bare;
        }

        @Override
        public GameItem getItem() {
            return BukkitAdapter.item(this.getBare());
        }

        @Override
        public Map<UniversalEnchantment, Integer> getEnchantments() {
            return Effects.ofTypes(this.getAll());
        }

        @Override
        public void setEnchantments(@NotNull Map<UniversalEnchantment, Integer> enchantments) {
            Map<Enchantment, Integer> levels = new HashMap<>(this.getAll());
            levels.keySet().removeIf(enchantment -> Effects.ofType(enchantment) != null);
            enchantments.forEach((enchantment, level) -> {
                if (enchantment.isSupported()) {
                    levels.put(Effects.type(enchantment), level);
                }
            });
            levels.values().removeIf(level -> level <= 0);

            ItemStack result = this.getBare();
            if (result.getType() != Material.ENCHANTED_BOOK && result.getType() != Material.BOOK) {
                result.addUnsafeEnchantments(levels);
            } else if (levels.isEmpty()) {
                result = new ItemStack(Material.BOOK);
            } else {
                result = new ItemStack(Material.ENCHANTED_BOOK);
                EnchantmentStorageMeta meta = (EnchantmentStorageMeta) result.getItemMeta();
                if (meta != null) {
                    levels.forEach((enchantment, level) -> meta.addStoredEnchant(enchantment, level, false));
                    result.setItemMeta(meta);
                }
            }
            this.setResult(result);
        }
    }

    private static final class EnchantingTable extends Enchanting implements EnchantingTableEvent {

        private final EnchantItemEvent event;

        private EnchantingTable(EnchantItemEvent event) {
            this.event = event;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player(this.event.getEnchanter());
        }

        @Override
        Map<Enchantment, Integer> getAll() {
            return this.event.getEnchantsToAdd();
        }

        @Override
        ItemStack getSource() {
            return this.event.getItem();
        }

        @Override
        void setResult(ItemStack result) {
            this.event.getInventory().setItem(0, result);
        }
    }

    private static final class AnvilResult extends Enchanting implements AnvilResultEvent {

        private static final int RESULT_SLOT = 2;
        private final InventoryClickEvent event;
        private final ItemStack source;
        private final Map<Enchantment, Integer> enchantments;

        private AnvilResult(InventoryClickEvent event, Map<Enchantment, Integer> enchantments) {
            this.event = event;
            this.source = event.getCurrentItem();
            this.enchantments = enchantments;
        }

        /**
         * @return null si le joueur ne clique pas sur un item enchanté sorti d'une enclume
         */
        @Nullable
        private static AnvilResult of(InventoryClickEvent event) {
            if (event.getInventory().getType() != InventoryType.ANVIL || event.getSlot() != RESULT_SLOT
                    || event.getCurrentItem() == null) {
                return null;
            }
            ItemStack item = event.getCurrentItem();
            if (!item.getEnchantments().isEmpty()) {
                return new AnvilResult(event, item.getEnchantments());
            }
            return item.getType() == Material.ENCHANTED_BOOK && item.getItemMeta() instanceof EnchantmentStorageMeta
                    ? new AnvilResult(event, ((EnchantmentStorageMeta) item.getItemMeta()).getStoredEnchants())
                    : null;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player((Player) this.event.getWhoClicked());
        }

        @Override
        Map<Enchantment, Integer> getAll() {
            return this.enchantments;
        }

        @Override
        ItemStack getSource() {
            return this.source;
        }

        @Override
        void setResult(ItemStack result) {
            this.event.setCurrentItem(result);
        }
    }

    /**
     * L'événement est passé de Spigot à Bukkit en 1.20.3 : c'est la présence de la classe qui fait foi.
     */
    private static void registerRide() {
        for (String className : new String[]{"org.bukkit.event.entity.EntityMountEvent",
                "org.spigotmc.event.entity.EntityMountEvent"}) {
            try {
                Class<? extends EntityEvent> type = Class.forName(className).asSubclass(EntityEvent.class);
                Method getMount = type.getMethod("getMount");
                EventBridges.register(PlayerRideEvent.class, type,
                        event -> event.getEntity() instanceof Player ? new Ride(event, mount(event, getMount)) : null);
                return;
            } catch (ReflectiveOperationException ignored) {
                // autre version
            }
        }
        Bukkit.getLogger().warning("[WereWolfPlugin] No mount event on this server version");
    }

    private static Object mount(Event event, Method getMount) {
        try {
            return getMount.invoke(event);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    private static final class Ride extends Cancelling implements PlayerRideEvent {

        private final EntityEvent event;
        private final Object mount;

        private Ride(EntityEvent event, Object mount) {
            super((Cancellable) event);
            this.event = event;
            this.mount = mount;
        }

        @Override
        public OnlinePlayer getPlayer() {
            return BukkitAdapter.player((Player) this.event.getEntity());
        }

        @Override
        public boolean isHorse() {
            return this.mount instanceof Horse;
        }
    }
}
