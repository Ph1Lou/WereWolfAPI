package fr.ph1lou.werewolfapi.enums;

import fr.ph1lou.werewolfapi.utils.VersionedField;
import org.bukkit.enchantments.Enchantment;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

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
    private boolean loaded = false;
    @Nullable
    private Enchantment enchantment;

    UniversalEnchantment() {
        this("");
    }

    UniversalEnchantment(String oldName) {
        this.oldName = oldName;
    }

    /**
     * Les enchantements inconnus (datapacks, versions plus récentes) sont ignorés.
     */
    public static Map<UniversalEnchantment, Integer> getUniversalEnchantment(Map<Enchantment, Integer> tempEnchant) {
        Map<UniversalEnchantment, Integer> universalEnchantmentIntegerMap = new HashMap<>();
        tempEnchant.forEach((enchantment, integer) -> {
            UniversalEnchantment universalEnchantment = getUniversalEnchantment(enchantment);
            if (universalEnchantment != null) {
                universalEnchantmentIntegerMap.put(universalEnchantment, integer);
            }
        });
        return universalEnchantmentIntegerMap;
    }

    /**
     * @return l'enchantement correspondant, ou null s'il n'est pas connu de l'API
     */
    @Nullable
    public static UniversalEnchantment getUniversalEnchantment(Enchantment enchantment) {
        for (UniversalEnchantment value : values()) {
            Enchantment candidate = value.load();
            if (candidate != null && candidate.equals(enchantment)) {
                return value;
            }
        }
        return null;
    }

    /**
     * @return true si l'enchantement existe sur la version du serveur
     */
    public boolean isSupported() {
        return this.load() != null;
    }

    /**
     * @throws IllegalStateException si l'enchantement n'existe pas sur cette version, voir {@link #isSupported()}
     */
    public Enchantment getEnchantment() {
        Enchantment result = this.load();
        if (result == null) {
            throw new IllegalStateException("Enchantment " + this.name() + " does not exist on this server version");
        }
        return result;
    }

    @Nullable
    private Enchantment load() {
        if (!this.loaded) {
            this.enchantment = VersionedField.resolve(Enchantment.class, this.name(), this.oldName);
            this.loaded = true;
        }
        return this.enchantment;
    }
}
