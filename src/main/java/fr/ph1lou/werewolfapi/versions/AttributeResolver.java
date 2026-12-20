package fr.ph1lou.werewolfapi.versions;

import org.bukkit.attribute.Attribute;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Résout un {@link Attribute} par son nom, sans dépendre de la forme de la classe :
 * enum jusqu'en 1.21.2 (GENERIC_MAX_HEALTH…), interface à partir de 1.21.3 (MAX_HEALTH…).
 * Un accès direct compilé contre l'une des formes échoue sur l'autre
 * (NoSuchFieldError ou IncompatibleClassChangeError).
 */
final class AttributeResolver {

    private static final Map<String, Attribute> CACHE = new ConcurrentHashMap<>();

    private AttributeResolver() {
    }

    /**
     * @param names noms à essayer dans l'ordre (ex. "MAX_HEALTH", "GENERIC_MAX_HEALTH")
     * @return l'attribut, ou null si aucun nom n'existe sur ce serveur
     */
    @Nullable
    static Attribute get(String... names) {
        String cacheKey = String.join("|", names);
        Attribute cached = CACHE.get(cacheKey);
        if (cached != null) {
            return cached;
        }
        for (String name : names) {
            try {
                Field field = Attribute.class.getField(name);
                Object value = field.get(null);
                if (value instanceof Attribute) {
                    CACHE.put(cacheKey, (Attribute) value);
                    return (Attribute) value;
                }
            } catch (NoSuchFieldException | IllegalAccessException ignored) {
                // nom absent sur cette version : on essaie le suivant
            }
        }
        return null;
    }

    @Nullable
    static Attribute maxHealth() {
        return get("MAX_HEALTH", "GENERIC_MAX_HEALTH");
    }

    @Nullable
    static Attribute maxAbsorption() {
        return get("MAX_ABSORPTION", "GENERIC_MAX_ABSORPTION");
    }
}
