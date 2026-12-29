package fr.ph1lou.werewolfapi.enums;

import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Objects;

@SuppressWarnings({"unused"})
public enum PotionUtil {

    REGENERATION("REGEN", "REGENERATION", (byte) 1),
    SWIFTNESS("SPEED", "SWIFTNESS", (byte) 2),
    FIRE_RESISTANCE("FIRE_RESISTANCE", "FIRE_RESISTANCE", (byte) 3),
    POISON("POISON", "POISON", (byte) 4),
    INSTANT_HEAL("INSTANT_HEAL", "HEALING", (byte) 5),
    NIGHT_VISION("NIGHT_VISION", "NIGHT_VISION", (byte) 6),
    WEAKNESS("WEAKNESS", "WEAKNESS", (byte) 8),
    STRENGTH("STRENGTH", "STRENGTH", (byte) 9),
    SLOWNESS("SLOWNESS", "SLOWNESS", (byte) 10),
    LEAPING("JUMP", "LEAPING", (byte) 11),
    HARMING("INSTANT_DAMAGE", "HARMING", (byte) 12),
    WATER_BREATHING("WATER_BREATHING", "WATER_BREATHING", (byte) 13),
    INVISIBILITY("INVISIBILITY", "INVISIBILITY", (byte) 14);

    /**
     * Nom dans PotionType jusqu'en 1.20.4.
     */
    private final String potionType;
    /**
     * Nom dans PotionType à partir de la 1.20.5.
     */
    private final String modernName;
    private final byte id;

    PotionUtil(String potionType, String modernName, byte id) {
        this.potionType = potionType;
        this.modernName = modernName;
        this.id = id;
    }


    public static byte getId(String potionType) {
        return Arrays.stream(PotionUtil.values())
                .filter(potion -> Objects.equals(potion.potionType, potionType)
                        || Objects.equals(potion.modernName, potionType))
                .map(potion -> potion.id).findFirst().orElse((byte) 0);
    }

    public static String getPotion(byte id) {
        return Arrays.stream(PotionUtil.values())
                .filter(potion -> potion.id == id)
                .map(potion -> potion.potionType)
                .findFirst()
                .orElse("UNCRAFTABLE");
    }

    @Nullable
    public static PotionUtil fromId(byte id) {
        return Arrays.stream(PotionUtil.values())
                .filter(potion -> potion.id == id)
                .findFirst()
                .orElse(null);
    }

    public String getPotionType() {
        return this.potionType;
    }

    public String getModernName() {
        return this.modernName;
    }
}
