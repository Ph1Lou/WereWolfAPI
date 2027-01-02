package fr.ph1lou.werewolfapi.platform;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

/**
 * Un point d'un monde et la direction du regard. Immuable : {@link #add} et {@link #withY} renvoient une nouvelle
 * position, il n'y a donc jamais besoin de la copier avant de la garder.
 */
public final class Position {

    @Nullable
    private final GameWorld world;
    private final double x;
    private final double y;
    private final double z;
    private final float yaw;
    private final float pitch;

    public Position(@Nullable GameWorld world, double x, double y, double z) {
        this(world, x, y, z, 0, 0);
    }

    public Position(@Nullable GameWorld world, double x, double y, double z, float yaw, float pitch) {
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.pitch = pitch;
    }

    /**
     * @return le monde, ou null s'il n'est pas précisé
     */
    public GameWorld getWorld() {
        return this.world;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public double getZ() {
        return this.z;
    }

    public float getYaw() {
        return this.yaw;
    }

    public float getPitch() {
        return this.pitch;
    }

    public int getBlockX() {
        return (int) Math.floor(this.x);
    }

    public int getBlockY() {
        return (int) Math.floor(this.y);
    }

    public int getBlockZ() {
        return (int) Math.floor(this.z);
    }

    public boolean isSameWorld(@NotNull Position other) {
        return Objects.equals(this.world, other.world);
    }

    /**
     * @throws IllegalArgumentException si les deux positions ne sont pas dans le même monde, voir {@link #isSameWorld}
     */
    public double distance(@NotNull Position other) {
        return Math.sqrt(this.distanceSquared(other));
    }

    /**
     * Le carré de la distance : suffit pour comparer, et évite une racine carrée.
     *
     * @throws IllegalArgumentException si les deux positions ne sont pas dans le même monde
     */
    public double distanceSquared(@NotNull Position other) {
        if (this.world == null || !this.isSameWorld(other)) {
            throw new IllegalArgumentException("Cannot measure distance between " + this.world + " and " + other.world);
        }
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        double dz = this.z - other.z;
        return dx * dx + dy * dy + dz * dz;
    }

    /**
     * @return true si les deux positions sont dans le même monde, à moins de {@code radius} blocs (exclu)
     */
    public boolean isNear(@NotNull Position other, double radius) {
        return this.isSameWorld(other) && this.distance(other) < radius;
    }

    public Position add(double x, double y, double z) {
        return new Position(this.world, this.x + x, this.y + y, this.z + z, this.yaw, this.pitch);
    }

    public Position withY(double y) {
        return new Position(this.world, this.x, y, this.z, this.yaw, this.pitch);
    }

    /**
     * @return le bloc qui contient ce point
     */
    public GameBlock getBlock() {
        return this.world.getBlockAt(this.getBlockX(), this.getBlockY(), this.getBlockZ());
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Position)) {
            return false;
        }
        Position other = (Position) object;
        return Objects.equals(this.world, other.world)
                && Double.compare(this.x, other.x) == 0
                && Double.compare(this.y, other.y) == 0
                && Double.compare(this.z, other.z) == 0
                && Float.compare(this.yaw, other.yaw) == 0
                && Float.compare(this.pitch, other.pitch) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.world, this.x, this.y, this.z, this.yaw, this.pitch);
    }

    @Override
    public String toString() {
        return "Position{" + this.world + ", " + this.x + ", " + this.y + ", " + this.z + "}";
    }
}
