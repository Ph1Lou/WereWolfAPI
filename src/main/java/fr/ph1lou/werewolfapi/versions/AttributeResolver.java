package fr.ph1lou.werewolfapi.versions;

import fr.ph1lou.werewolfapi.utils.VersionedField;
import org.bukkit.attribute.Attribute;
import org.jetbrains.annotations.Nullable;

/**
 * Attributs de vie, sans dépendre de la forme de la classe {@link Attribute} :
 * enum jusqu'en 1.21.2 (GENERIC_MAX_HEALTH…), interface à partir de 1.21.3 (MAX_HEALTH…).
 */
final class AttributeResolver {

    private static final Attribute MAX_HEALTH =
            VersionedField.resolve(Attribute.class, "MAX_HEALTH", "GENERIC_MAX_HEALTH");
    private static final Attribute MAX_ABSORPTION =
            VersionedField.resolve(Attribute.class, "MAX_ABSORPTION", "GENERIC_MAX_ABSORPTION");

    private AttributeResolver() {
    }

    @Nullable
    static Attribute maxHealth() {
        return MAX_HEALTH;
    }

    @Nullable
    static Attribute maxAbsorption() {
        return MAX_ABSORPTION;
    }
}
