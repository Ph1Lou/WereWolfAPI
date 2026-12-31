package fr.ph1lou.werewolfapi.utils;

import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;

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

    private VersionedField() {
    }

    /**
     * @param type  classe qui porte la constante
     * @param names noms à essayer, dans l'ordre ; les noms nuls ou vides sont ignorés
     * @return la première constante trouvée, ou null si aucune n'existe sur ce serveur
     */
    @Nullable
    public static <T> T resolve(Class<T> type, String... names) {
        for (String name : names) {
            if (name == null || name.isEmpty()) {
                continue;
            }
            try {
                Field field = type.getField(name);
                Object value = field.get(null);
                if (type.isInstance(value)) {
                    return type.cast(value);
                }
            } catch (NoSuchFieldException | IllegalAccessException ignored) {
                // nom absent sur cette version : on essaie le suivant
            }
        }
        return null;
    }
}
