package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.BannerColor;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.BlockGroup;
import fr.ph1lou.werewolfapi.platform.GameBlock;
import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.GameWorld;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.versions.VersionUtils;
import org.bukkit.block.BlockState;
import org.bukkit.block.Chest;
import org.bukkit.block.Furnace;
import org.bukkit.block.Sign;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BukkitGameBlock implements GameBlock {

    private static final int COOK_TIME = 200;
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
            case AIR:
                return Materials.isAir(type);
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
    public boolean setType(@NotNull String typeName, @NotNull Map<String, String> states) {
        Material material = Materials.byName(typeName);
        if (material == null) {
            return false;
        }
        VersionUtils.getVersionUtils().setBlock(this.block, material, states);
        return true;
    }

    @Override
    public void setBanner(@Nullable BannerColor color) {
        VersionUtils.getVersionUtils().placeColoredBanner(this.block, color == null ? null : BukkitAdapter.dye(color));
    }

    @Override
    public boolean addItem(@NotNull GameItem item) {
        BlockState state = this.block.getState();
        if (!(state instanceof Chest)) {
            return false;
        }
        ((Chest) state).getInventory().addItem(BukkitAdapter.item(item));
        return true;
    }

    @Override
    @SuppressWarnings("deprecation")
    public void setSignText(int line, @NotNull String text) {
        BlockState state = this.block.getState();
        if (state instanceof Sign) {
            ((Sign) state).setLine(line, text);
            state.update();
        }
    }

    @Override
    public boolean speedUpFurnace(int ticks) {
        // L'état est une copie figée depuis la 1.12 : le relire à chaque fois, sinon update() remet en place l'ancien
        // contenu du four.
        BlockState state = this.block.getState();
        if (!(state instanceof Furnace)) {
            return false;
        }
        Furnace furnace = (Furnace) state;
        if (furnace.getCookTime() > 0) {
            furnace.setCookTime((short) Math.min(COOK_TIME - 1, furnace.getCookTime() + ticks));
            furnace.update();
            return true;
        }
        return furnace.getBurnTime() > 0;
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
