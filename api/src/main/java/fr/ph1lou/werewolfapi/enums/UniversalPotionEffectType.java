package fr.ph1lou.werewolfapi.enums;

import fr.ph1lou.werewolfapi.platform.spi.Platforms;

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

    UniversalPotionEffectType(String... otherNames) {
        this.otherNames = otherNames;
    }

    /**
     * @return les noms de l'effet sur les autres versions
     */
    public String[] getOtherNames() {
        return this.otherNames.clone();
    }

    /**
     * @return false si cet effet n'existe pas sur cette version
     */
    public boolean isSupported() {
        return Platforms.get().getItems().isSupported(this);
    }
}
