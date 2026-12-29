package fr.ph1lou.werewolfapi.enums;

import fr.ph1lou.werewolfapi.utils.VersionedField;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.Nullable;

public enum UniversalPotionEffectType {

    SPEED,
    SLOWNESS("SLOW"),
    HAST("FAST_DIGGING", "HASTE"),
    MINING_FATIGUE("SLOW_DIGGING"),
    STRENGTH("INCREASE_DAMAGE"),
    INSTANT_HEALTH("HEAL"),
    INSTANT_DAMAGE("HARM"),
    JUMP_BOOST("JUMP"),
    NAUSEA("CONFUSION"),
    REGENERATION,
    RESISTANCE("DAMAGE_RESISTANCE"),
    FIRE_RESISTANCE,
    WATER_BREATHING,
    INVISIBILITY,
    BLINDNESS,
    NIGHT_VISION,
    HUNGER,
    WEAKNESS,
    POISON,
    WITHER,
    HEALTH_BOOST,
    ABSORPTION,
    SATURATION,
    GLOWING,
    LEVITATION,
    LUCK,
    UNLUCK,
    SLOW_FALLING,
    CONDUIT_POWER,
    DOLPHINS_GRACE,
    BAD_OMEN,
    HERO_OF_THE_VILLAGE,
    DARKNESS,
    TRIAL_OMEN,
    RAID_OMEN,
    WIND_CHARGED,
    WEAVING,
    OOZING,
    INFESTED;

    /**
     * Autres noms Bukkit de l'effet : la plupart ont été renommés en 1.20.5.
     */
    private final String[] otherNames;
    private boolean loaded = false;
    @Nullable
    private PotionEffectType potionEffectType;

    UniversalPotionEffectType(String... otherNames) {
        this.otherNames = otherNames;
    }

    /**
     * @return l'effet correspondant, ou null s'il n'est pas connu de l'API
     */
    @Nullable
    public static UniversalPotionEffectType getUniversalPotionEffectType(PotionEffectType potionEffectType) {
        for (UniversalPotionEffectType value : values()) {
            PotionEffectType candidate = value.load();
            if (candidate != null && candidate.equals(potionEffectType)) {
                return value;
            }
        }
        return null;
    }

    /**
     * @return true si l'effet existe sur la version du serveur
     */
    public boolean isSupported() {
        return this.load() != null;
    }

    /**
     * @throws IllegalStateException si l'effet n'existe pas sur cette version, voir {@link #isSupported()}
     */
    public PotionEffectType getPotionEffectType() {
        PotionEffectType result = this.load();
        if (result == null) {
            throw new IllegalStateException("Potion effect " + this.name() + " does not exist on this server version");
        }
        return result;
    }

    @Nullable
    private PotionEffectType load() {
        if (!this.loaded) {
            this.potionEffectType = VersionedField.resolve(PotionEffectType.class, this.name());
            if (this.potionEffectType == null) {
                this.potionEffectType = VersionedField.resolve(PotionEffectType.class, this.otherNames);
            }
            this.loaded = true;
        }
        return this.potionEffectType;
    }
}
