package fr.ph1lou.werewolftestkit;

import fr.ph1lou.werewolfapi.basekeys.RoleBase;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Lit les annotations d'un test pour préparer sa partie et remplir ses paramètres.
 */
final class Scenario {

    private final Method methode;
    private final WereWolfTest test;

    Scenario(Method methode) {
        this.methode = methode;
        this.test = methode.getAnnotation(WereWolfTest.class);
    }

    int nombreJoueurs() {
        int demandes = Arrays.stream(this.methode.getParameters())
                .filter(parametre -> parametre.isAnnotationPresent(Joue.class))
                .mapToInt(parametre -> parametre.getAnnotation(Joue.class).nombre())
                .sum();
        return Math.max(this.test.joueurs(), demandes);
    }

    void jouer(PartieTest partie) throws ReflectiveOperationException {
        if (!this.test.evenement().isEmpty()) {
            partie.evenementAleatoire(this.test.evenement());
        }
        for (Reglage reglage : this.methode.getAnnotationsByType(Reglage.class)) {
            partie.regler(reglage.cle(), reglage.valeur());
        }
        for (Parameter parametre : this.methode.getParameters()) {
            Joue joue = parametre.getAnnotation(Joue.class);
            if (joue == null && parametre.getType() != PartieTest.class) {
                throw new AssertionError("Il manque @Joue sur un paramètre de " + this.methode.getName());
            }
            if (joue != null && !joue.value().equals(RoleBase.VILLAGER)) {
                partie.composition(joue.value(), joue.nombre());
            }
        }
        if (this.test.demarrer()) {
            partie.ajouterUnAdversaire();
            partie.demarrer();
        }
        this.methode.invoke(this.methode.getDeclaringClass().getConstructor().newInstance(), this.parametres(partie));
    }

    /**
     * Deux paramètres du même rôle reçoivent deux joueurs différents.
     */
    private Object[] parametres(PartieTest partie) {
        Map<String, Integer> donnes = new HashMap<>();
        return Arrays.stream(this.methode.getParameters()).map(parametre -> {
            Joue joue = parametre.getAnnotation(Joue.class);
            if (joue == null) {
                return partie;
            }
            List<JoueurTest> joueurs = partie.joueurs(joue.value());
            int fin = donnes.merge(joue.value(), joue.nombre(), Integer::sum);
            if (fin > joueurs.size()) {
                throw new AssertionError(joueurs.size() + " joueur(s) avec le rôle " + joue.value() + " au lieu de " + fin);
            }
            return parametre.getType() == List.class ? joueurs.subList(fin - joue.nombre(), fin) : joueurs.get(fin - 1);
        }).toArray();
    }
}
