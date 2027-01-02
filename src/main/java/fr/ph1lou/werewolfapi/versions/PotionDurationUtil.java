package fr.ph1lou.werewolfapi.versions;

import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.platform.bukkit.Effects;

import org.bukkit.potion.PotionEffectType;

@SuppressWarnings({"unused"})
public enum PotionDurationUtil {
    SPEED(3600, 9600, 1800),
    INCREASE_DAMAGE(3600, 9600, 1800),
    HEAL(1, 0, 1),
    JUMP(3600, 9600, 1800),
    REGENERATION(900, 1800, 440),
    FIRE_RESISTANCE(3600, 9600),
    WATER_BREATHING(3600, 9600),
    INVISIBILITY(3600, 9600),
    NIGHT_VISION(3600, 9600),
    WEAKNESS(1800, 4800),
    HARM(5, 0, 5),
    POISON(900, 1800, 432),
    SLOW(1800, 4800, 400),
    LUCK(6000),
    SLOW_FALLING(1800, 4800);

    private final int base;
    private final int extended;
    private final int upgraded;

    PotionDurationUtil(int base, int extended, int upgraded) {
        this.base = base;
        this.extended = extended;
        this.upgraded = upgraded;
    }

    PotionDurationUtil(int base, int extended) {
        this(base, extended, 0);
    }

    PotionDurationUtil(int base) {
        this(base, 0);
    }

    /**
     * Get Potion duration
     *
     * @param potionEffectType type
     * @param isExtended       level II potion
     * @param isUpgraded       level + potion
     * @return duration in tick
     */
    public static int getDuration(PotionEffectType potionEffectType, boolean isExtended, boolean isUpgraded) {
        PotionDurationUtil potionDurationUtil = of(potionEffectType);
        if (potionDurationUtil == null) {
            return 0;
        }
        if (isExtended) {
            return potionDurationUtil.extended;
        }
        if (isUpgraded) {
            return potionDurationUtil.upgraded;
        }
        return potionDurationUtil.base;
    }

    private static PotionDurationUtil of(PotionEffectType potionEffectType) {
        UniversalPotionEffectType universal = Effects.ofType(potionEffectType);
        if (universal == null) {
            return null;
        }
        switch (universal) {
            case STRENGTH:
                return INCREASE_DAMAGE;
            case INSTANT_HEALTH:
                return HEAL;
            case INSTANT_DAMAGE:
                return HARM;
            case JUMP_BOOST:
                return JUMP;
            case SLOWNESS:
                return SLOW;
            case SPEED:
                return SPEED;
            case REGENERATION:
                return REGENERATION;
            case FIRE_RESISTANCE:
                return FIRE_RESISTANCE;
            case WATER_BREATHING:
                return WATER_BREATHING;
            case INVISIBILITY:
                return INVISIBILITY;
            case NIGHT_VISION:
                return NIGHT_VISION;
            case WEAKNESS:
                return WEAKNESS;
            case POISON:
                return POISON;
            case LUCK:
                return LUCK;
            case SLOW_FALLING:
                return SLOW_FALLING;
            default:
                return null;
        }
    }

    public static int getAmplifier(PotionEffectType type, boolean upgraded) {

        if (upgraded) {
            if (Effects.type(UniversalPotionEffectType.SLOWNESS).equals(type)) {
                return 3;
            }
            return 1;
        }
        return 0;
    }
}
