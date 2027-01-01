package fr.ph1lou.werewolftestkit;

import fr.ph1lou.werewolfapi.annotations.ConfigurationBasic;
import fr.ph1lou.werewolfapi.annotations.IntValue;
import fr.ph1lou.werewolfapi.annotations.Timer;
import fr.ph1lou.werewolfapi.game.IConfiguration;
import fr.ph1lou.werewolfapi.registers.IRegisterManager;
import fr.ph1lou.werewolfapi.utils.Wrapper;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

/**
 * Retrouve, dans les annotations de l'API, si une clé est celle d'un minuteur, d'une valeur ou d'une option.
 */
final class Reglages {

    private final Map<String, Class<? extends Annotation>> types = new HashMap<>();

    static Reglages charger(IRegisterManager registres) {
        Reglages reglages = new Reglages();
        Stream.<Set<? extends Wrapper<?, ? extends Annotation>>>of(registres.getTimersRegister(), registres.getConfigsRegister(),
                        registres.getRolesRegister(), registres.getLoversRegister(), registres.getScenariosRegister(),
                        registres.getRandomEventsRegister(), registres.getModulesRegister())
                .flatMap(Set::stream)
                .forEach(element -> reglages.lire(element.getMetaDatas()));
        return reglages;
    }

    private void lire(Annotation annotation) {
        Class<? extends Annotation> type = annotation.annotationType();
        if (annotation instanceof Timer) {
            this.types.put(((Timer) annotation).key(), type);
        } else if (annotation instanceof IntValue) {
            this.types.put(((IntValue) annotation).key(), type);
        } else if (annotation instanceof ConfigurationBasic) {
            this.types.put(((ConfigurationBasic) annotation).key(), type);
        } else {
            for (Method attribut : type.getDeclaredMethods()) {
                try {
                    Object valeur = attribut.invoke(annotation);
                    if (valeur instanceof Annotation) {
                        this.lire((Annotation) valeur);
                    } else if (valeur instanceof Annotation[]) {
                        Stream.of((Annotation[]) valeur).forEach(this::lire);
                    }
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException(e);
                }
            }
        }
    }

    int lire(IConfiguration config, String cle) {
        Class<? extends Annotation> type = this.type(cle);
        if (type == Timer.class) {
            return config.getTimerValue(cle);
        }
        return type == IntValue.class ? config.getValue(cle) : config.isConfigActive(cle) ? 1 : 0;
    }

    void ecrire(IConfiguration config, String cle, int valeur) {
        Class<? extends Annotation> type = this.type(cle);
        if (type == Timer.class) {
            config.setTimerValue(cle, valeur);
        } else if (type == IntValue.class) {
            config.setValue(cle, valeur);
        } else {
            config.setConfig(cle, valeur != 0);
        }
    }

    private Class<? extends Annotation> type(String cle) {
        Class<? extends Annotation> type = this.types.get(cle);
        if (type == null) {
            throw new AssertionError("Réglage inconnu : " + cle);
        }
        return type;
    }
}
