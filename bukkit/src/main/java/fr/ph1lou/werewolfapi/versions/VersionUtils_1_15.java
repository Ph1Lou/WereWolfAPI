package fr.ph1lou.werewolfapi.versions;


import org.bukkit.World;
import org.bukkit.block.Biome;
import org.bukkit.entity.Player;


public class VersionUtils_1_15 extends VersionUtils_1_14 {

    @Override
    protected Biome getSurfaceBiome(World world, int x, int z) {
        return world.getBiome(x, 100, z);
    }

    @Override
    public void addPlayerAbsorptionHealth(Player player, double health) {
        player.setAbsorptionAmount(health);
    }

    @Override
    public void removePlayerAbsorptionHealth(Player player, double health) {
        player.setAbsorptionAmount(Math.max(0, player.getAbsorptionAmount() - health));
    }
}

