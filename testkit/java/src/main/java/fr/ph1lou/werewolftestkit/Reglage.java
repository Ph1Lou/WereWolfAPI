package fr.ph1lou.werewolftestkit;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Change un réglage de la partie : un minuteur en secondes, une valeur, ou une option (1 pour l'activer, 0 pour la couper).
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Repeatable(Reglage.Liste.class)
public @interface Reglage {

    String cle();

    int valeur();

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface Liste {
        Reglage[] value();
    }
}
