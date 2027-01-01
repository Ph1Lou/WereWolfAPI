package fr.ph1lou.werewolftestkit;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Met un rôle dans la partie et donne au test le joueur qui l'a reçu.
 * Sur une liste, c'est {@link #nombre} joueurs qui reçoivent ce rôle.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.PARAMETER)
public @interface Joue {

    /**
     * La clé du rôle.
     */
    String value();

    int nombre() default 1;
}
