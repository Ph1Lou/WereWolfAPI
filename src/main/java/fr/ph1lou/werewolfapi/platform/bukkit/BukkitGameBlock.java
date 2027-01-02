package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.BlockGroup;
import fr.ph1lou.werewolfapi.platform.GameBlock;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.GameWorld;
import fr.ph1lou.werewolfapi.platform.Position;
import java.util.Collection;
import java.util.stream.Collectors;
import org.bukkit.Material;
import org.bukkit.block.Block;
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
        return this.block.getType() == Materials.type(material);
    }

    @Override
    public GameWorld getWorld() {
        return BukkitAdapter.world(this.block.getWorld());
    }

    @Override
    public Collection<GameItem> getDrops() {
        return this.block.getDrops().stream().map(BukkitAdapter::item).collect(Collectors.toList());
    }

    @Override
    public boolean isIn(@NotNull BlockGroup group) {
        Material type = this.block.getType();
        switch (group) {
            case LOG:
                return Materials.isLog(type);
            case COAL_ORE:
                return Materials.isCoalOre(type);
            case IRON_ORE:
                return Materials.isIronOre(type);
            case GOLD_ORE:
                return Materials.isGoldOre(type);
            case DIAMOND_ORE:
                return Materials.isDiamondOre(type);
            case REDSTONE_ORE:
                return Materials.isRedstoneOre(type);
            case EMERALD_ORE:
                return Materials.isEmeraldOre(type);
            case LAPIS_ORE:
                return Materials.isLapisOre(type);
            case WATER:
                return Materials.isWater(type);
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
        this.block.setType(Materials.type(material));
    }

    @Override
    public void setType(@NotNull UniversalMaterial material, boolean physics) {
        this.block.setType(Materials.type(material), physics);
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
