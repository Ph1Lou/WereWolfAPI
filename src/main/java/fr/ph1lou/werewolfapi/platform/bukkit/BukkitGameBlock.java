package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.BlockGroup;
import fr.ph1lou.werewolfapi.platform.GameBlock;
import fr.ph1lou.werewolfapi.platform.GameWorld;
import fr.ph1lou.werewolfapi.platform.Position;
import java.util.Collection;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

final class BukkitGameBlock implements GameBlock {

    private final Block block;

    BukkitGameBlock(Block block) {
        this.block = block;
    }

    Block getHandle() {
        return this.block;
    }

    @Override
    public Position getPosition() {
        return BukkitAdapter.position(this.block.getLocation());
    }

    @Override
    public boolean is(@NotNull UniversalMaterial material) {
        return this.block.getType() == material.getType();
    }

    @Override
    public GameWorld getWorld() {
        return BukkitAdapter.world(this.block.getWorld());
    }

    @Override
    public Collection<ItemStack> getDrops() {
        return this.block.getDrops();
    }

    @Override
    public boolean isIn(@NotNull BlockGroup group) {
        Material type = this.block.getType();
        switch (group) {
            case LOG:
                return UniversalMaterial.isLog(type);
            case COAL_ORE:
                return UniversalMaterial.isCoalOre(type);
            case IRON_ORE:
                return UniversalMaterial.isIronOre(type);
            case GOLD_ORE:
                return UniversalMaterial.isGoldOre(type);
            case DIAMOND_ORE:
                return UniversalMaterial.isDiamondOre(type);
            case REDSTONE_ORE:
                return UniversalMaterial.isRedstoneOre(type);
            case EMERALD_ORE:
                return UniversalMaterial.isEmeraldOre(type);
            case LAPIS_ORE:
                return UniversalMaterial.isLapisOre(type);
            case WATER:
                return UniversalMaterial.isWater(type);
            default:
                throw new IllegalArgumentException("Unknown block group " + group);
        }
    }

    @Override
    public String getTypeName() {
        return this.block.getType().name();
    }

    @Override
    public boolean isSolid() {
        return this.block.getType().isSolid();
    }

    @Override
    public boolean isLiquid() {
        return this.block.isLiquid();
    }

    @Override
    public void setType(@NotNull UniversalMaterial material) {
        this.block.setType(material.getType());
    }

    @Override
    public void setType(@NotNull UniversalMaterial material, boolean physics) {
        this.block.setType(material.getType(), physics);
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof BukkitGameBlock && this.block.equals(((BukkitGameBlock) object).block);
    }

    @Override
    public int hashCode() {
        return this.block.hashCode();
    }

    @Override
    public String toString() {
        return this.block.toString();
    }
}
