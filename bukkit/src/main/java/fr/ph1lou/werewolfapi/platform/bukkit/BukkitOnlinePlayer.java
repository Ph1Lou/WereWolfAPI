package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.Sound;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.enums.UniversalParticle;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.platform.ChatMessage;
import fr.ph1lou.werewolfapi.platform.GameBlock;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.GameWorld;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.ParticleColor;
import fr.ph1lou.werewolfapi.platform.PlayerMode;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import org.bukkit.Color;
import org.bukkit.Effect;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

final class BukkitOnlinePlayer implements OnlinePlayer {

    private final Player player;

    BukkitOnlinePlayer(Player player) {
        this.player = player;
    }

    Player getHandle() {
        return this.player;
    }

    @Override
    public UUID getUniqueId() {
        return this.player.getUniqueId();
    }

    @Override
    public String getName() {
        return this.player.getName();
    }

    @Override
    public void sendMessage(@NotNull String message) {
        this.player.sendMessage(message);
    }

    @Override
    public void sendMessage(@NotNull ChatMessage message) {
        this.player.spigot().sendMessage(BukkitAdapter.component(message));
    }

    @Override
    public void sendMessage(@NotNull String message, @NotNull String playerName, @Nullable String hover) {
        VersionUtils.getVersionUtils().sendEndMessage(this.player, message, playerName, hover);
    }

    @Override
    public void sendTitle(@Nullable String title, @Nullable String subtitle, int fadeIn, int stay, int fadeOut) {
        VersionUtils.getVersionUtils().sendTitle(this.player, title, subtitle, fadeIn, stay, fadeOut);
    }

    @Override
    public void sendActionBar(@NotNull String message) {
        VersionUtils.getVersionUtils().sendActionBar(this.player, message);
    }

    @Override
    public void playSound(@NotNull Sound sound) {
        sound.play(this);
    }

    @Override
    public void kick(@NotNull String reason) {
        this.player.kickPlayer(reason);
    }

    @Override
    public boolean performCommand(@NotNull String command) {
        return this.player.performCommand(command);
    }

    @Override
    public boolean isOp() {
        return this.player.isOp();
    }

    @Override
    public boolean hasPermission(@NotNull String permission) {
        return this.player.hasPermission(permission);
    }

    @Override
    public @NotNull Position getPosition() {
        return BukkitAdapter.position(this.player.getLocation());
    }

    @Override
    public @NotNull Position getEyePosition() {
        return BukkitAdapter.position(this.player.getEyeLocation());
    }

    @Override
    public @NotNull GameWorld getWorld() {
        return BukkitAdapter.world(this.player.getWorld());
    }

    @Override
    public void teleport(@NotNull Position position) {
        this.player.teleport(BukkitAdapter.location(position));
    }

    @Override
    public void setCompassTarget(@NotNull Position position) {
        this.player.setCompassTarget(BukkitAdapter.location(position));
    }

    @Override
    public boolean isSneaking() {
        return this.player.isSneaking();
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean isOnGround() {
        return this.player.isOnGround();
    }

    @Override
    public PlayerMode getMode() {
        return PlayerMode.valueOf(this.player.getGameMode().name());
    }

    @Override
    public void setMode(@NotNull PlayerMode mode) {
        this.player.setGameMode(GameMode.valueOf(mode.name()));
    }

    @Override
    public double getHealth() {
        return this.player.getHealth();
    }

    @Override
    public void setHealth(double health) {
        this.player.setHealth(health);
    }

    @Override
    public double getMaxHealth() {
        return VersionUtils.getVersionUtils().getPlayerMaxHealth(this.player);
    }

    @Override
    public void damage(double amount) {
        this.player.damage(amount);
    }

    @Override
    public int getFoodLevel() {
        return this.player.getFoodLevel();
    }

    @Override
    public void setFoodLevel(int foodLevel) {
        this.player.setFoodLevel(foodLevel);
    }

    @Override
    public void setSaturation(float saturation) {
        this.player.setSaturation(saturation);
    }

    @Override
    public void setFireTicks(int ticks) {
        this.player.setFireTicks(ticks);
    }

    @Override
    public boolean hasPotionEffect(@NotNull UniversalPotionEffectType type) {
        return this.player.hasPotionEffect(Effects.type(type));
    }

    @Override
    public int getPotionAmplifier(@NotNull UniversalPotionEffectType type) {
        for (PotionEffect effect : this.player.getActivePotionEffects()) {
            if (effect.getType().equals(Effects.type(type))) {
                return effect.getAmplifier();
            }
        }
        return -1;
    }

    @Override
    public void addPotionEffect(@NotNull UniversalPotionEffectType type, int duration, int amplifier) {
        this.player.addPotionEffect(new PotionEffect(Effects.type(type), duration, amplifier, false, false));
    }

    @Override
    public void removePotionEffect(@NotNull UniversalPotionEffectType type) {
        this.player.removePotionEffect(Effects.type(type));
    }

    @Override
    public void removeAbsorptionHealth(double health) {
        VersionUtils.getVersionUtils().removePlayerAbsorptionHealth(this.player, health);
    }

    @Override
    public @Nullable GameItem getItem(int slot) {
        return BukkitAdapter.item(this.player.getInventory().getItem(slot));
    }

    @Override
    public void setItem(int slot, @Nullable GameItem item) {
        this.player.getInventory().setItem(slot, BukkitAdapter.item(item));
    }

    @Override
    public void giveItem(@NotNull GameItem item) {
        this.player.getInventory().addItem(BukkitAdapter.item(item));
    }

    @Override
    public int countItems(@NotNull UniversalMaterial material) {
        int count = 0;
        for (ItemStack item : this.player.getInventory().getContents()) {
            if (item != null && item.getType() == Materials.type(material)) {
                count += item.getAmount();
            }
        }
        return count;
    }

    private Material getHeldType() {
        ItemStack item = VersionUtils.getVersionUtils().getItemInHand(this.player);
        return item == null ? Material.AIR : item.getType();
    }

    @Override
    public boolean isHolding(@NotNull UniversalMaterial... materials) {
        Material held = this.getHeldType();
        for (UniversalMaterial material : materials) {
            if (held == Materials.type(material)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean canHarvest(@NotNull GameBlock block) {
        return Materials.isCorrectTool(BukkitAdapter.block(block).getType(), this.getHeldType());
    }

    @Override
    public void clearInventory() {
        this.player.getInventory().clear();
    }

    @Override
    public void clearArmor() {
        this.player.getInventory().setHelmet(null);
        this.player.getInventory().setChestplate(null);
        this.player.getInventory().setLeggings(null);
        this.player.getInventory().setBoots(null);
    }

    @Override
    public List<GameItem> getItems() {
        List<GameItem> items = new ArrayList<>();
        for (int slot = 0; slot < 40; slot++) {
            ItemStack item = this.player.getInventory().getItem(slot);
            if (item != null) {
                items.add(BukkitAdapter.item(item));
            }
        }
        ItemStack offHand = VersionUtils.getVersionUtils().getItemInOffHand(this.player);
        if (offHand != null && offHand.getType() != Material.AIR) {
            items.add(BukkitAdapter.item(offHand));
        }
        return items;
    }

    @Override
    public void giveOrDropItem(@NotNull GameItem item) {
        if (this.player.getInventory().firstEmpty() == -1) {
            this.player.getWorld().dropItem(this.player.getLocation(), BukkitAdapter.item(item));
        } else {
            this.player.getInventory().addItem(BukkitAdapter.item(item));
            this.player.updateInventory();
        }
    }

    @Override
    public void removeItem(@NotNull GameItem item) {
        this.player.getInventory().remove(BukkitAdapter.item(item));
    }

    @Override
    public boolean takeFromHand(@NotNull GameItem item) {
        return VersionUtils.getVersionUtils().consumeItemInHand(this.player, BukkitAdapter.item(item));
    }

    @Override
    public boolean isAllowedToFly() {
        return this.player.getAllowFlight();
    }

    @Override
    public void setAllowedToFly(boolean allowed) {
        this.player.setAllowFlight(allowed);
    }

    @Override
    public boolean isFlying() {
        return this.player.isFlying();
    }

    @Override
    public void setFlying(boolean flying) {
        this.player.setFlying(flying);
    }

    @Override
    public void launch(double horizontalSpeed, double verticalSpeed) {
        this.player.setVelocity(this.player.getLocation().getDirection().multiply(horizontalSpeed).setY(verticalSpeed));
    }

    @Override
    public void respawn() {
        this.player.spigot().respawn();
    }

    @Override
    public void setMaxHealth(double maxHealth) {
        VersionUtils.getVersionUtils().setPlayerMaxHealth(this.player, maxHealth);
    }

    @Override
    public void addAbsorptionHealth(double health) {
        VersionUtils.getVersionUtils().addPlayerAbsorptionHealth(this.player, health);
    }

    @Override
    public void resetExperience() {
        this.player.setExp(0);
        this.player.setLevel(0);
    }

    @Override
    public void setWalkSpeed(float speed) {
        this.player.setWalkSpeed(speed);
    }

    @Override
    public float getSaturation() {
        return this.player.getSaturation();
    }

    @Override
    public void addPotionEffectWithParticles(@NotNull UniversalPotionEffectType type, int duration, int amplifier) {
        this.player.addPotionEffect(new PotionEffect(Effects.type(type), duration, amplifier));
    }

    @Override
    public void addPotionEffectWithoutIcon(@NotNull UniversalPotionEffectType type, int duration, int amplifier) {
        VersionUtils.getVersionUtils().addPotionEffect(this.player, Effects.type(type), duration, amplifier, false, false, false);
    }

    @Override
    public void clearPotionEffects() {
        this.player.getActivePotionEffects().forEach(effect -> this.player.removePotionEffect(effect.getType()));
    }

    @Override
    public void showParticle(@NotNull UniversalParticle particle, @NotNull Position position, int count,
                             double offsetX, double offsetY, double offsetZ, double speed) {
        VersionUtils.getVersionUtils().spawnParticle(this.player, particle, BukkitAdapter.location(position), count,
                offsetX, offsetY, offsetZ, speed);
    }

    @Override
    public void showColoredParticle(@NotNull Position position, @NotNull ParticleColor color) {
        VersionUtils.getVersionUtils().spawnColoredParticle(this.player, BukkitAdapter.location(position),
                Color.fromRGB(color.getRgb()));
    }

    @Override
    public void showColoredParticle(@NotNull Position position, @NotNull ParticleColor color, int count, double spread, float size) {
        VersionUtils.getVersionUtils().spawnColoredParticle(this.player, BukkitAdapter.location(position),
                Color.fromRGB(color.getRgb()), count, spread, size);
    }

    @Override
    public void showFlames(@NotNull Position position) {
        this.player.playEffect(BukkitAdapter.location(position), Effect.MOBSPAWNER_FLAMES, null);
    }

    @Override
    public void showBlockBreak(@NotNull Position position, @NotNull UniversalMaterial material) {
        this.player.playEffect(BukkitAdapter.location(position), Effect.STEP_SOUND, Materials.type(material));
    }

    @Override
    public boolean isWearingArmor() {
        for (int slot = 36; slot < 40; slot++) {
            if (this.player.getInventory().getItem(slot) != null) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void closeInventory() {
        this.player.closeInventory();
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof BukkitOnlinePlayer && this.player.equals(((BukkitOnlinePlayer) object).player);
    }

    @Override
    public int hashCode() {
        return this.player.hashCode();
    }

    @Override
    public String toString() {
        return this.player.toString();
    }
}
