package fr.ph1lou.werewolfapi.enums;

import fr.ph1lou.werewolfapi.utils.BukkitUtils;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;

@SuppressWarnings({"unused"})
public enum UniversalMaterial {
    WHITE_WOOL("WOOL", "WHITE_WOOL", (short) 0),
    ORANGE_WOOL("WOOL", "ORANGE_WOOL", (short) 1),
    MAGENTA_WOOL("WOOL", "MAGENTA_WOOL", (short) 2),
    LIGHT_BLUE_WOOL("WOOL", "LIGHT_BLUE_WOOL", (short) 3),
    YELLOW_WOOL("WOOL", "YELLOW_WOOL", (short) 4),
    LIME_WOOL("WOOL", "LIME_WOOL", (short) 5),
    PINK_WOOL("WOOL", "PINK_WOOL", (short) 6),
    GRAY_WOOL("WOOL", "GRAY_WOOL", (short) 7),
    LIGHT_GRAY_WOOL("WOOL", "LIGHT_GRAY_WOOL", (short) 8),
    CYAN_WOOL("WOOL", "CYAN_WOOL", (short) 9),
    PURPLE_WOOL("WOOL", "PURPLE_WOOL", (short) 10),
    BLUE_WOOL("WOOL", "BLUE_WOOL", (short) 11),
    BROWN_WOOL("WOOL", "BROWN_WOOL", (short) 12),
    GREEN_WOOL("WOOL", "GREEN_WOOL", (short) 13),
    RED_WOOL("WOOL", "RED_WOOL", (short) 14),
    BLACK_WOOL("WOOL", "BLACK_WOOL", (short) 15),

    STATIONARY_WATER("STATIONARY_WATER", "WATER"),
    STATIONARY_LAVA("STATIONARY_LAVA", "LAVA"),
    SUGAR_CANE_BLOCK("SUGAR_CANE_BLOCK", "SUGAR_CANE"),
    CAVE_AIR("CAVE_AIR", "CAVE_AIR"),

    SKELETON_SKULL("SKULL_ITEM", "SKELETON_SKULL", (short) 0),
    WITHER_SKELETON_SKULL("SKULL_ITEM", "WITHER_SKELETON_SKULL", (short) 1),
    ZOMBIE_HEAD("SKULL_ITEM", "ZOMBIE_HEAD", (short) 2),
    PLAYER_HEAD("SKULL_ITEM", "PLAYER_HEAD", (short) 3),
    PLAYER_HEAD_BLOCK("SKULL", "PLAYER_HEAD", (short) 3),
    CREEPER_HEAD("SKULL_ITEM", "CREEPER_HEAD", (short) 4),
    DRAGON_HEAD("SKULL_ITEM", "DRAGON_HEAD", (short) 5),
    GREEN_TERRACOTTA("STAINED_CLAY", "GREEN_TERRACOTTA", (short) 5),
    RED_TERRACOTTA("STAINED_CLAY", "RED_TERRACOTTA", (short) 6),
    WOODEN_AXE("WOOD_AXE", "WOODEN_AXE"),
    OAK_FENCE("FENCE", "OAK_FENCE"),
    GOLDEN_AXE("GOLD_AXE", "GOLDEN_AXE"),
    ENCHANTED_GOLDEN_APPLE("GOLDEN_APPLE", "ENCHANTED_GOLDEN_APPLE", (short) 1),
    GOLDEN_APPLE("GOLDEN_APPLE", "GOLDEN_APPLE"),
    STRING("STRING", "STRING"),
    PUFFERFISH("RAW_FISH", "PUFFERFISH", (short) 3),
    APPLE,
    STONE,
    GRANITE("STONE", "GRANITE", (short) 1),
    POLISHED_GRANITE("STONE", "POLISHED_GRANITE", (short) 2),
    DIORITE("STONE", "DIORITE", (short) 3),
    POLISHED_DIORITE("STONE", "POLISHED_DIORITE", (short) 4),
    ANDESITE("STONE", "ANDESITE", (short) 5),
    POLISHED_ANDESITE("STONE", "POLISHED_ANDESITE", (short) 6),
    /**
     * Bloc d'herbe : GRASS jusqu'en 1.12, GRASS_BLOCK ensuite.
     */
    GRASS("GRASS", "GRASS_BLOCK"),
    DIRT,
    COARSE_DIRT("DIRT", "COARSE_DIRT", (short) 1),
    PODZOL("DIRT", "PODZOL", (short) 2),
    COBBLESTONE,

    WHITE_STAINED_GLASS_PANE("STAINED_GLASS_PANE", "WHITE_STAINED_GLASS_PANE", (short) 0),
    RED_STAINED_GLASS_PANE("STAINED_GLASS_PANE", "RED_STAINED_GLASS_PANE", (short) 14),
    GREEN_STAINED_GLASS_PANE("STAINED_GLASS_PANE", "GREEN_STAINED_GLASS_PANE", (short) 13),
    BLACK_STAINED_GLASS_PANE("STAINED_GLASS_PANE", "BLACK_STAINED_GLASS_PANE", (short) 15),
    ORANGE_STAINED_GLASS_PANE("STAINED_GLASS_PANE", "ORANGE_STAINED_GLASS_PANE", (short) 1),

    IRON_INGOT,
    LAVA_BUCKET,
    BOW,
    FISHING_ROD,
    SHIELD("SHIELD", "SHIELD"),
    DIAMOND_ORE,
    DIAMOND,
    SADDLE,
    TRAPPED_CHEST,
    FEATHER,
    FURNACE,
    ENDER_PEARL,
    REDSTONE,
    REDSTONE_ORE,
    CHEST,
    QUARTZ,
    DIAMOND_PICKAXE,
    BOOK,
    GOLD_INGOT,
    GOLD_ORE,
    ARROW,
    COAL_ORE,
    GLOWING_REDSTONE_ORE("GLOWING_REDSTONE_ORE", "REDSTONE_ORE"),
    NETHER_QUARTZ_ORE("QUARTZ_ORE", "NETHER_QUARTZ_ORE"),
    LAPIS_LAZULI("INK_SACK", "LAPIS_LAZULI", (short) 4),
    RED_DYE("INK_SACK", "RED_DYE", (short) 1),
    DRAGON_EGG,
    END_PORTAL_FRAME("ENDER_PORTAL_FRAME", "END_PORTAL_FRAME"),
    END_PORTAL("ENDER_PORTAL", "END_PORTAL"),
    NETHER_STAR,
    NAME_TAG,
    BED("BED", "RED_BED"),
    ENCHANTING_TABLE("ENCHANTMENT_TABLE", "ENCHANTING_TABLE"),
    WOLF_SPAWN_EGG("MONSTER_EGG", "WOLF_SPAWN_EGG", (short) 95),
    CLOCK("WATCH", "CLOCK"),
    IRON_SWORD,
    DIAMOND_SWORD,
    EGG,
    ENCHANTED_BOOK,
    PAPER,
    BARRIER,
    AIR,
    COMPASS,
    NETHER_BRICK,
    WHITE_BANNER("BANNER", "WHITE_BANNER", (short) 15),
    ELYTRA,
    CRAFTING_TABLE("WORKBENCH", "CRAFTING_TABLE"),
    EXPERIENCE_BOTTLE("EXP_BOTTLE", "EXPERIENCE_BOTTLE"),
    IRON_DOOR,
    LIGHT_GRAY_STAINED_GLASS_PANE("STAINED_GLASS_PANE", "LIGHT_GRAY_STAINED_GLASS_PANE", (short) 8),
    ANVIL,
    MAP("EMPTY_MAP", "MAP"),

    // Flowers
    POPPY("RED_ROSE", "POPPY", (short) 0),
    BLUE_ORCHID("RED_ROSE", "BLUE_ORCHID", (short) 1),
    ALLIUM("RED_ROSE", "ALLIUM", (short) 2),
    AZURE_BLUET("RED_ROSE", "AZURE_BLUET", (short) 3),
    RED_TULIP("RED_ROSE", "RED_TULIP", (short) 4),
    ORANGE_TULIP("RED_ROSE", "ORANGE_TULIP", (short) 5),
    WHITE_TULIP("RED_ROSE", "WHITE_TULIP", (short) 6),
    PINK_TULIP("RED_ROSE", "PINK_TULIP", (short) 7),
    OXEYE_DAISY("RED_ROSE", "OXEYE_DAISY", (short) 8),
    DANDELION("YELLOW_FLOWER", "DANDELION"),

    SUNFLOWER("DOUBLE_PLANT", "SUNFLOWER", (short) 0),
    LILAC("DOUBLE_PLANT", "LILAC", (short) 1),
    ROSE_BUSH("DOUBLE_PLANT", "ROSE_BUSH", (short) 4),
    PEONY("DOUBLE_PLANT", "PEONY", (short) 5),
    DEAD_BUSH,
    CARROT("CARROT_ITEM", "CARROT"),
    SIGN("SIGN", "SIGN", "OAK_SIGN"),
    WALL_SIGN("WALL_SIGN", "WALL_SIGN", "OAK_WALL_SIGN"),
    MOSSY_STONE_BRICK_WALL("COBBLE_WALL", "MOSSY_COBBLESTONE_WALL", "MOSSY_STONE_BRICK_WALL"),
    /**
     * Netherrack avant la 1.14 (à surmonter d'un feu).
     */
    CAMPFIRE("NETHERRACK", "NETHERRACK", "CAMPFIRE"),

    WOODEN_PICKAXE("WOOD_PICKAXE", "WOODEN_PICKAXE"),
    GOLDEN_PICKAXE("GOLD_PICKAXE", "GOLDEN_PICKAXE"),
    NETHERITE_PICKAXE,
    GOLDEN_SWORD("GOLD_SWORD", "GOLDEN_SWORD"),
    IRON_PICKAXE,
    FLINT,
    WOODEN_SHOVEL("WOOD_SPADE", "WOODEN_SHOVEL"),
    STONE_SHOVEL("STONE_SPADE", "STONE_SHOVEL"),
    IRON_SHOVEL("IRON_SPADE", "IRON_SHOVEL"),
    GOLDEN_SHOVEL("GOLD_SPADE", "GOLDEN_SHOVEL"),
    DIAMOND_SHOVEL("DIAMOND_SPADE", "DIAMOND_SHOVEL"),
    NETHERITE_SHOVEL,

    LEAD("LEASH", "LEAD"),
    OAK_LEAVES("LEAVES", "OAK_LEAVES", (short) 0),
    SPRUCE_LEAVES("LEAVES", "SPRUCE_LEAVES", (short) 1),
    BIRCH_LEAVES("LEAVES", "BIRCH_LEAVES", (short) 2),
    JUNGLE_LEAVES("LEAVES", "JUNGLE_LEAVES", (short) 3),
    ACACIA_LEAVES("LEAVES_2", "ACACIA_LEAVES", (short) 0),
    DARK_OAK_LEAVES("LEAVES_2", "DARK_OAK_LEAVES", (short) 1),
    COMPARATOR("REDSTONE_COMPARATOR", "COMPARATOR"),
    OAK_LOG("LOG", "OAK_LOG", (short) 0),
    SPRUCE_LOG("LOG", "SPRUCE_LOG", (short) 1),
    BIRCH_LOG("LOG", "BIRCH_LOG", (short) 2),
    JUNGLE_LOG("LOG", "JUNGLE_LOG", (short) 3),
    ACACIA_LOG("LOG_2", "ACACIA_LOG", (short) 0),
    DARK_OAK_LOG("LOG_2", "DARK_OAK_LOG", (short) 1),
    OAK_BOAT("BOAT", "OAK_BOAT"),
    COOKED_BEEF("COOKED_BEEF", "COOKED_BEEF"),
    COOKED_CHICKEN("COOKED_CHICKEN", "COOKED_CHICKEN"),
    COOKED_MUTTON("COOKED_MUTTON", "COOKED_MUTTON"),
    COOKED_RABBIT("COOKED_RABBIT", "COOKED_RABBIT"),
    COOKED_PORKCHOP("GRILLED_PORK", "COOKED_PORKCHOP"),

    RAW_BEEF("RAW_BEEF", "BEEF"),
    RAW_CHICKEN("RAW_CHICKEN", "CHICKEN"),
    RAW_MUTTON("MUTTON", "MUTTON"),
    RAW_RABBIT("RABBIT", "RABBIT"),
    RAW_PORK("PORK", "PORKCHOP"),

    // Même nom sur toutes les versions
    STONE_BUTTON,
    REDSTONE_BLOCK,
    EMERALD_BLOCK,
    LAPIS_BLOCK,
    STICK,
    POTION,
    JUKEBOX,
    GLASS,
    NETHERRACK,
    FIRE,
    GRAVEL,
    TORCH,
    PUMPKIN,
    BONE,
    BREAD,
    BEACON,
    ROTTEN_FLESH,
    MILK_BUCKET,
    GLASS_BOTTLE,
    GOLD_NUGGET,
    ENDER_CHEST,
    ARMOR_STAND,
    STONE_PICKAXE,
    STONE_AXE,
    IRON_AXE,
    DIAMOND_AXE,
    DIAMOND_HOE,
    IRON_CHESTPLATE,
    DIAMOND_HELMET,
    DIAMOND_CHESTPLATE,
    DIAMOND_LEGGINGS,
    DIAMOND_BOOTS;

    private final String name8;
    private final String name13;
    private final short id8;
    private final String name14;
    private boolean loaded;
    private Material material;

    UniversalMaterial(String name8, String name13, short id8) {
        this.name8 = name8;
        this.name13 = name13;
        this.name14 = name13;
        this.id8 = id8;
        loaded = false;
    }

    UniversalMaterial(String name8, String name13) {
        this.name8 = name8;
        this.name13 = name13;
        this.name14 = name13;
        id8 = 0;
        loaded = false;
    }

    UniversalMaterial(String name8, String name13, String name14) {
        this.name8 = name8;
        this.name13 = name13;
        this.name14 = name14;
        id8 = 0;
        loaded = false;
    }

    UniversalMaterial() {
        this.name8 = name();
        this.name13 = name();
        this.name14 = name();
        id8 = 0;
        loaded = false;
    }

    public static UniversalMaterial ofType(Material material) {
        if (material == null) {
            return null;
        }
        for (UniversalMaterial universalMaterial : values()) {
            if (universalMaterial.getType() == material) {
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
                   tool == UniversalMaterial.GOLDEN_PICKAXE.getType() ||
                   tool == Material.IRON_PICKAXE ||
                   tool == UniversalMaterial.NETHERITE_PICKAXE.getType();
        }
        if(isCoalOre(block)){
            return tool == Material.DIAMOND_PICKAXE ||
                   tool == UniversalMaterial.GOLDEN_PICKAXE.getType() ||
                   tool == Material.IRON_PICKAXE ||
                   tool == Material.STONE_PICKAXE ||
                   tool == UniversalMaterial.WOODEN_PICKAXE.getType() ||
                   tool == UniversalMaterial.NETHERITE_PICKAXE.getType();
        }
        if(isIronOre(block)){
            return tool == Material.DIAMOND_PICKAXE ||
                   tool == UniversalMaterial.GOLDEN_PICKAXE.getType() ||
                   tool == Material.IRON_PICKAXE ||
                   tool == Material.STONE_PICKAXE ||
                   tool == UniversalMaterial.NETHERITE_PICKAXE.getType();
        }
        if(block == Material.SAND ||block == Material.GRAVEL){
            return tool == UniversalMaterial.WOODEN_SHOVEL.getType() ||
                   tool == UniversalMaterial.STONE_SHOVEL.getType() ||
                   tool == UniversalMaterial.IRON_SHOVEL.getType() ||
                   tool == UniversalMaterial.GOLDEN_SHOVEL.getType() ||
                   tool == UniversalMaterial.DIAMOND_SHOVEL.getType() ||
                   tool == UniversalMaterial.NETHERITE_SHOVEL.getType();
        }
        return false;
    }

    /**
     * @return le matériau, ou null s'il n'existe pas sur cette version (ex. SHIELD en 1.8)
     */
    @Nullable
    public Material getType() {
        if (!loaded) {
            try {
                material = Material.valueOf(getTypeName());
            } catch (IllegalArgumentException ex) {
                material = null;
            }
            loaded = true;
        }
        return material;
    }

    private String getTypeName() {
        int version = BukkitUtils.loadServerVersion();
        return (version < 13) ? name8 : (version > 13) ? name14 : name13;
    }

    public short getData() {
        return BukkitUtils.loadServerVersion() < 13 ? id8 : 0;
    }

    /**
     * Item utilisable dans un menu : si le matériau n'existe pas sur cette version, un item proche le remplace.
     */
    @SuppressWarnings("deprecation")
    public ItemStack getStack(int amount) {
        Material type = getType();
        if (type == null) {
            return new ItemStack(getReplacement(), amount);
        }
        return BukkitUtils.loadServerVersion() < 13 ? new ItemStack(type, amount, getData()) : new ItemStack(type, amount);
    }

    private Material getReplacement() {
        switch (this) {
            case SHIELD:
                return Material.IRON_CHESTPLATE;
            case ELYTRA:
                return Material.FEATHER;
            case NETHERITE_PICKAXE:
                return Material.DIAMOND_PICKAXE;
            case NETHERITE_SHOVEL:
                return DIAMOND_SHOVEL.getType();
            default:
                return Material.BARRIER;
        }
    }

    public ItemStack getStack() {
        return getStack(1);
    }

    @SuppressWarnings("deprecation")
    public boolean equals(Block block) {
        // Depuis la 1.13 chaque variante a son propre matériau : la data n'a plus de sens.
        return block.getType() == getType()
                && (BukkitUtils.loadServerVersion() >= 13 || block.getData() == id8);
    }

}
