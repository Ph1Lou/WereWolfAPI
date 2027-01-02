package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.platform.GameBlock;
import fr.ph1lou.werewolfapi.platform.Position;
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
        return this.block.getType() == material.getType();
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
