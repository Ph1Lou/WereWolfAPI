package fr.ph1lou.werewolfapi.versions;

import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Lecture d'une constante Bukkit par son nom, quelle que soit la forme de sa classe.
 *
 * <p>De nombreuses constantes ont été renommées au fil des versions (SLOW → SLOWNESS en 1.20.5,
 * REDSTONE → DUST…) et plusieurs enums sont devenus des interfaces (Attribute, Sound, Biome en 1.21.3).
 * Un accès direct compilé contre une version échoue sur une autre (NoSuchFieldError ou
 * IncompatibleClassChangeError) ; essayer les noms connus ne dépend ni de l'une ni de l'autre,
 * ni du numéro de version exact.
 */
public final class VersionedField {

    /**
     * Constantes déjà cherchées, vides si le nom est absent : les particules en demandent une à chaque envoi.
     */
    private static final Map<Class<?>, Map<String, Optional<Object>>> KNOWN = new ConcurrentHashMap<>();

    private VersionedField() {
    }

    /**
     * @param type  classe qui porte la constante
     * @param names noms à essayer, dans l'ordre ; les noms nuls ou vides sont ignorés
     * @return la première constante trouvée, ou null si aucune n'existe sur ce serveur
     */
    @Nullable
    public static <T> T resolve(Class<T> type, String... names) {
        Map<String, Optional<Object>> known = KNOWN.computeIfAbsent(type, key -> new ConcurrentHashMap<>());
        for (String name : names) {
            if (name == null || name.isEmpty()) {
                continue;
            }
            Optional<Object> constant = known.get(name);
            if (constant != null) {
                if (constant.isPresent()) {
                    return type.cast(constant.get());
                }
                continue;
            }
            try {
                Field field = type.getField(name);
                Object value = field.get(null);
                if (type.isInstance(value)) {
                    known.put(name, Optional.of(value));
                    return type.cast(value);
                }
            } catch (NoSuchFieldException | IllegalAccessException ignored) {
                // nom absent sur cette version : on essaie le suivant
                known.put(name, Optional.empty());
            }
        }
        return null;
    }
}
