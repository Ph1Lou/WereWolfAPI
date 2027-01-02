package fr.ph1lou.werewolfapi.enums;

import fr.ph1lou.werewolfapi.platform.spi.Platforms;

public enum UniversalEnchantment {
    PROTECTION("PROTECTION_ENVIRONMENTAL"),
    FIRE_PROTECTION("PROTECTION_FIRE"),
    FEATHER_FALLING("PROTECTION_FALL"),
    BLAST_PROTECTION("PROTECTION_EXPLOSIONS"),
    PROJECTILE_PROTECTION("PROTECTION_PROJECTILE"),
    RESPIRATION("OXYGEN"),
    AQUA_AFFINITY("WATER_WORKER"),
    THORNS,
    DEPTH_STRIDER,
    FROST_WALKER,
    BINDING_CURSE,
    SHARPNESS("DAMAGE_ALL"),
    SMITE("DAMAGE_UNDEAD"),
    BANE_OF_ARTHROPODS("DAMAGE_ARTHROPODS"),
    KNOCKBACK,
    FIRE_ASPECT,
    LOOTING("LOOT_BONUS_MOBS"),
    SWEEPING_EDGE,
    EFFICIENCY("DIG_SPEED"),
    SILK_TOUCH,
    UNBREAKING("DURABILITY"),
    FORTUNE("LOOT_BONUS_BLOCKS"),
    POWER("ARROW_DAMAGE"),
    PUNCH("ARROW_KNOCKBACK"),
    FLAME("ARROW_FIRE"),
    INFINITY("ARROW_INFINITE"),
    LUCK_OF_THE_SEA("LUCK"),
    LURE,
    LOYALTY,
    IMPALING,
    RIPTIDE,
    CHANNELING,
    MULTISHOT,
    QUICK_CHARGE,
    PIERCING,
    DENSITY,
    BREACH,
    WIND_BURST,
    MENDING,
    VANISHING_CURSE,
    SOUL_SPEED,
    SWIFT_SNEAK;

    /**
     * Nom Bukkit avant la 1.20.5, vide s'il n'a pas changé.
     */
    private final String oldName;

    UniversalEnchantment() {
        this("");
    }

    UniversalEnchantment(String oldName) {
        this.oldName = oldName;
    }

    /**
     * @return le nom avant la 1.20.5, vide s'il n'a pas changé
     */
    public String getOldName() {
        return this.oldName;
    }

    /**
     * @return false si cet enchantement n'existe pas sur cette version
     */
    public boolean isSupported() {
        return Platforms.get().getItems().isSupported(this);
    }
}
