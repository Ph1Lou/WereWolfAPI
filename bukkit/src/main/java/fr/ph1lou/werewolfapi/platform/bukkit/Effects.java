package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.versions.VersionedField;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Correspondance des effets de potion et des enchantements avec ceux de Bukkit.
 */
public final class Effects {

    private static final Map<UniversalPotionEffectType, Optional<PotionEffectType>> POTIONS = new ConcurrentHashMap<>();
    private static final Map<UniversalEnchantment, Optional<Enchantment>> ENCHANTMENTS = new ConcurrentHashMap<>();

    private Effects() {
    }

    @Nullable
    public static PotionEffectType find(UniversalPotionEffectType type) {
        return POTIONS.computeIfAbsent(type, key -> {
            PotionEffectType found = VersionedField.resolve(PotionEffectType.class, key.name());
            return Optional.ofNullable(found == null
                    ? VersionedField.resolve(PotionEffectType.class, key.getOtherNames())
                    : found);
        }).orElse(null);
    }

    @Nullable
    public static Enchantment find(UniversalEnchantment enchantment) {
        return ENCHANTMENTS.computeIfAbsent(enchantment, key ->
                Optional.ofNullable(VersionedField.resolve(Enchantment.class, key.name(), key.getOldName()))).orElse(null);
    }

    /**
     * @throws IllegalStateException si l'effet n'existe pas sur cette version
     */
    public static PotionEffectType type(UniversalPotionEffectType type) {
        PotionEffectType result = find(type);
        if (result == null) {
            throw new IllegalStateException("Potion effect " + type.name() + " does not exist on this server version");
        }
        return result;
    }

    /**
     * @throws IllegalStateException si l'enchantement n'existe pas sur cette version
     */
    public static Enchantment type(UniversalEnchantment enchantment) {
        Enchantment result = find(enchantment);
        if (result == null) {
            throw new IllegalStateException("Enchantment " + enchantment.name() + " does not exist on this server version");
        }
        return result;
    }

    @Nullable
    public static UniversalPotionEffectType ofType(PotionEffectType type) {
        for (UniversalPotionEffectType value : UniversalPotionEffectType.values()) {
            PotionEffectType candidate = find(value);
            if (candidate != null && candidate.equals(type)) {
                return value;
            }
        }
        return null;
    }

    @Nullable
    public static UniversalEnchantment ofType(Enchantment enchantment) {
        for (UniversalEnchantment value : UniversalEnchantment.values()) {
            Enchantment candidate = find(value);
            if (candidate != null && candidate.equals(enchantment)) {
                return value;
            }
        }
        return null;
    }

    public static Map<UniversalEnchantment, Integer> ofTypes(Map<Enchantment, Integer> enchantments) {
        Map<UniversalEnchantment, Integer> result = new HashMap<>();
        enchantments.forEach((enchantment, level) -> {
            UniversalEnchantment universal = ofType(enchantment);
            if (universal != null) {
                result.put(universal, level);
            }
        });
        return result;
    }
}
