package fr.ph1lou.werewolftestkit;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Une méthode de test. Ses paramètres sont des joueurs, annotés avec {@link Joue}, et au besoin la {@link PartieTest}.
 * Quand elle commence, la partie est lancée et les rôles sont distribués.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface WereWolfTest {

    /**
     * Nombre de joueurs, augmenté si les rôles en demandent plus. Ceux qui n'ont pas de rôle sont Simples Villageois.
     */
    int joueurs() default 5;

    /**
     * La clé d'un événement aléatoire à activer. Les autres sont coupés.
     */
    String evenement() default "";

    /**
     * Mettre à false pour composer et démarrer la partie dans le test.
     */
    boolean demarrer() default true;
}
