package fr.ph1lou.werewolfapi.enums;

import fr.ph1lou.werewolfapi.platform.GameItem;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitAdapter;
import fr.ph1lou.werewolfapi.platform.bukkit.Materials;
import fr.ph1lou.werewolfapi.versions.ServerVersion;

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

    UniversalMaterial(String name8, String name13, short id8) {
        this.name8 = name8;
        this.name13 = name13;
        this.name14 = name13;
        this.id8 = id8;
    }

    UniversalMaterial(String name8, String name13) {
        this.name8 = name8;
        this.name13 = name13;
        this.name14 = name13;
        id8 = 0;
    }

    UniversalMaterial(String name8, String name13, String name14) {
        this.name8 = name8;
        this.name13 = name13;
        this.name14 = name14;
        id8 = 0;
    }

    UniversalMaterial() {
        this.name8 = name();
        this.name13 = name();
        this.name14 = name();
        id8 = 0;
    }

    /**
     * @return false si ce matériau n'existe pas sur cette version (ex. SHIELD en 1.8)
     */
    public boolean isSupported() {
        return Materials.type(this) != null;
    }

    /**
     * @return le nom du type sur cette version du serveur
     */
    public String getTypeName() {
        int version = ServerVersion.get();
        return (version < 13) ? name8 : (version > 13) ? name14 : name13;
    }

    /**
     * @return la variante du type jusqu'en 1.12 (couleur, essence…), toujours 0 ensuite
     */
    public short getData() {
        return ServerVersion.get() < 13 ? id8 : 0;
    }

    public GameItem getStack() {
        return getStack(1);
    }

    /**
     * Item utilisable dans un menu : si le matériau n'existe pas sur cette version, un item proche le remplace.
     */
    public GameItem getStack(int amount) {
        return BukkitAdapter.item(Materials.stack(this, amount));
    }
}
