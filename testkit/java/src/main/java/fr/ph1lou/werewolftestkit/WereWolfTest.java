package fr.ph1lou.werewolftestkit;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Une méthode de test, avec un seul paramètre : la {@link PartieTest}.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface WereWolfTest {

    /**
     * Nombre de joueurs. Ceux qui n'ont pas de rôle dans la composition sont Simples Villageois.
     */
    int joueurs() default 5;
}
