package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.platform.GameBlock;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.GameLabel;
import fr.ph1lou.werewolfapi.platform.GameWorld;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.versions.ServerVersion;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.WorldBorder;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.ExperienceOrb;
import org.jetbrains.annotations.NotNull;

final class BukkitGameWorld implements GameWorld {

    private final World world;

    BukkitGameWorld(World world) {
        this.world = world;
    }

    World getHandle() {
        return this.world;
    }

    @Override
    public String getName() {
        return this.world.getName();
    }

    @Override
    public Position getSpawn() {
        return BukkitAdapter.position(this.world.getSpawnLocation());
    }

    @Override
    public @NotNull GameBlock getBlockAt(int x, int y, int z) {
        return BukkitAdapter.block(this.world.getBlockAt(x, y, z));
    }

    @Override
    public int getHighestBlockY(int x, int z) {
        return this.world.getHighestBlockYAt(x, z);
    }

    @Override
    public int getFirstFreeY(int x, int z) {
        return VersionUtils.getVersionUtils().getFirstFreeY(this.world, x, z);
    }

    @Override
    public double getBorderSize() {
        return this.world.getWorldBorder().getSize();
    }

    @Override
    public void setBorder(double size, int warningDistance) {
        WorldBorder border = this.world.getWorldBorder();
        Location spawn = this.world.getSpawnLocation();
        border.setCenter(spawn.getX(), spawn.getZ());
        border.setSize(size);
        border.setWarningDistance(warningDistance);
    }

    @Override
    public int getBiomeSize(@NotNull Position position) {
        return VersionUtils.getVersionUtils().biomeSize(BukkitAdapter.location(position), this.world);
    }

    @Override
    public void setTime(long time) {
        this.world.setTime(time);
    }

    @Override
    public void setPvp(boolean pvp) {
        this.world.setPVP(pvp);
    }

    @Override
    public void dropItem(@NotNull Position position, @NotNull GameItem item) {
        this.world.dropItem(BukkitAdapter.location(position), BukkitAdapter.item(item));
    }

    @Override
    public void dropItemNaturally(@NotNull Position position, @NotNull GameItem item) {
        this.world.dropItemNaturally(BukkitAdapter.location(position), BukkitAdapter.item(item));
    }

    @Override
    public void dropExperience(@NotNull Position position, int experience) {
        this.world.spawn(BukkitAdapter.location(position), ExperienceOrb.class).setExperience(experience);
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof BukkitGameWorld && this.world.equals(((BukkitGameWorld) object).world);
    }

    @Override
    public int hashCode() {
        return this.world.hashCode();
    }

    @Override
    public String toString() {
        return this.world.getName();
    }

    @Override
    public long getTime() {
        return this.world.getTime();
    }

    @Override
    public void moveBorder(double size, long seconds) {
        this.world.getWorldBorder().setSize(size, seconds);
    }

    @Override
    public void loadChunk(int x, int z) {
        this.world.getChunkAt(x >> 4, z >> 4).load(true);
    }

    @Override
    public boolean isChunkLoaded(int x, int z) {
        return this.world.isChunkLoaded(x >> 4, z >> 4);
    }

    @Override
    public GameLabel createLabel(@NotNull Position position, @NotNull String text) {
        ArmorStand stand = this.world.spawn(BukkitAdapter.location(position), ArmorStand.class);
        stand.setVisible(false);
        stand.setGravity(false);
        stand.setMarker(true);
        if (ServerVersion.get() >= 9) { // absent en 1.8, où un marqueur n'a de toute façon pas de hitbox
            stand.setInvulnerable(true);
        }
        stand.setCustomName(text);
        stand.setCustomNameVisible(true);
        return stand::remove;
    }
}
