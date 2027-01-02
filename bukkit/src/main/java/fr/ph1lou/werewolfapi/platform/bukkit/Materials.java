package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.versions.ServerVersion;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;

/**
 * Correspondance entre {@link UniversalMaterial} et les matériaux de Bukkit.
 */
public final class Materials {

    private static final Material[] TYPES = new Material[UniversalMaterial.values().length];

    static {
        for (UniversalMaterial material : UniversalMaterial.values()) {
            try {
                TYPES[material.ordinal()] = Material.valueOf(material.getTypeName());
            } catch (IllegalArgumentException ignored) {
                // N'existe pas sur cette version.
            }
        }
    }

    private Materials() {
    }

    /**
     * @return le matériau, ou null s'il n'existe pas sur cette version (ex. SHIELD en 1.8)
     */
    @Nullable
    public static Material type(UniversalMaterial material) {
        return TYPES[material.ordinal()];
    }

    /**
     * Si le matériau n'existe pas sur cette version, un item proche le remplace.
     */
    @SuppressWarnings("deprecation")
    public static ItemStack stack(UniversalMaterial material, int amount) {
        Material type = type(material);
        if (type == null) {
            return new ItemStack(getReplacement(material), amount);
        }
        return ServerVersion.get() < 13 ? new ItemStack(type, amount, material.getData()) : new ItemStack(type, amount);
    }

    public static ItemStack stack(UniversalMaterial material) {
        return stack(material, 1);
    }

    private static Material getReplacement(UniversalMaterial material) {
        switch (material) {
            case SHIELD:
                return Material.IRON_CHESTPLATE;
            case ELYTRA:
                return Material.FEATHER;
            case NETHERITE_PICKAXE:
                return Material.DIAMOND_PICKAXE;
            case NETHERITE_SHOVEL:
                return type(UniversalMaterial.DIAMOND_SHOVEL);
            default:
                return Material.BARRIER;
        }
    }

    /**
     * Compare aussi la variante (couleur, essence).
     */
    @SuppressWarnings("deprecation")
    public static boolean is(Block block, UniversalMaterial material) {
        // Depuis la 1.13 chaque variante a son propre matériau : la data n'a plus de sens.
        return block.getType() == type(material)
                && (ServerVersion.get() >= 13 || block.getData() == material.getData());
    }

    public static UniversalMaterial ofType(Material material) {
        if (material == null) {
            return null;
        }
        for (UniversalMaterial universalMaterial : UniversalMaterial.values()) {
            if (type(universalMaterial) == material) {
                return universalMaterial;
            }
        }
        return null;
    }

    public static boolean isAir(Material material) {
        return material.name().equals("AIR") || material.name().equals("CAVE_AIR") || material.name().equals("VOID_AIR");
    }

    /**
     * L'eau immobile est un bloc à part (STATIONARY_WATER) jusqu'en 1.12.
     */
    public static boolean isWater(Material material) {
        return material.name().equals("WATER") || material.name().equals("STATIONARY_WATER");
    }

    public static boolean isLog(Material material) {
        // LOG et LOG_2 jusqu'en 1.12, puis un matériau par bois (y compris ceux ajoutés depuis).
        String name = material.name();
        return name.equals("LOG") || name.equals("LOG_2")
                || (name.endsWith("_LOG") && !name.startsWith("STRIPPED_"));
    }

    public static boolean isDiamondOre(Material material) {
        return material.name().contains("DIAMOND_ORE");
    }

    public static boolean isIronOre(Material material) {
        return material.name().contains("IRON_ORE");
    }

    public static boolean isGoldOre(Material material) {
        return material.name().contains("GOLD_ORE");
    }

    public static boolean isCoalOre(Material material) {
        return material.name().contains("COAL_ORE");
    }

    public static boolean isEmeraldOre(Material material) {
        return material.name().contains("EMERALD_ORE");
    }

    public static boolean isLapisOre(Material material) {
        return material.name().contains("LAPIS_ORE");
    }

    public static boolean isRedstoneOre(Material material) {
        return material.name().contains("REDSTONE_ORE");
    }

    public static boolean isLeaves(Material material) {
        String name = material.name();
        return name.equals("LEAVES") || name.equals("LEAVES_2") || name.endsWith("_LEAVES");
    }

    public static boolean isCorrectTool(Material block, Material tool) {


        if(isDiamondOre(block) || isEmeraldOre(block) || isGoldOre(block) || isRedstoneOre(block)){
            return tool == Material.DIAMOND_PICKAXE ||
                   tool == type(UniversalMaterial.GOLDEN_PICKAXE) ||
                   tool == Material.IRON_PICKAXE ||
                   tool == type(UniversalMaterial.NETHERITE_PICKAXE);
        }
        if(isCoalOre(block)){
            return tool == Material.DIAMOND_PICKAXE ||
                   tool == type(UniversalMaterial.GOLDEN_PICKAXE) ||
                   tool == Material.IRON_PICKAXE ||
                   tool == Material.STONE_PICKAXE ||
                   tool == type(UniversalMaterial.WOODEN_PICKAXE) ||
                   tool == type(UniversalMaterial.NETHERITE_PICKAXE);
        }
        if(isIronOre(block)){
            return tool == Material.DIAMOND_PICKAXE ||
                   tool == type(UniversalMaterial.GOLDEN_PICKAXE) ||
                   tool == Material.IRON_PICKAXE ||
                   tool == Material.STONE_PICKAXE ||
                   tool == type(UniversalMaterial.NETHERITE_PICKAXE);
        }
        if(block == Material.SAND ||block == Material.GRAVEL){
            return tool == type(UniversalMaterial.WOODEN_SHOVEL) ||
                   tool == type(UniversalMaterial.STONE_SHOVEL) ||
                   tool == type(UniversalMaterial.IRON_SHOVEL) ||
                   tool == type(UniversalMaterial.GOLDEN_SHOVEL) ||
                   tool == type(UniversalMaterial.DIAMOND_SHOVEL) ||
                   tool == type(UniversalMaterial.NETHERITE_SHOVEL);
        }
        return false;
    }
}
