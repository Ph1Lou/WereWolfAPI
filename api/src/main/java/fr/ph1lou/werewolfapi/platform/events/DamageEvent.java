package fr.ph1lou.werewolfapi.platform.events;

import org.jetbrains.annotations.NotNull;

/**
 * Dégâts subis par n'importe quelle entité, animaux et monstres compris. Voir {@link PlayerDamageEvent} pour les joueurs seuls.
 */
public interface DamageEvent extends CancellableEvent {

    @NotNull
    DamageCause getCause();

    /**
     * @return les dégâts avant réduction par l'armure et les effets
     */
    double getDamage();

    void setDamage(double damage);

    /**
     * @return les dégâts réellement subis, après réduction par l'armure et les effets
     */
    double getFinalDamage();
}
