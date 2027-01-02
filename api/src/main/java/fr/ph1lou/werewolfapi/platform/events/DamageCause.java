package fr.ph1lou.werewolfapi.platform.events;

/**
 * Cause des dégâts d'un {@link DamageEvent}, commune à toutes les versions prises en charge.
 */
public enum DamageCause {
    CONTACT,
    ENTITY_ATTACK,
    PROJECTILE,
    SUFFOCATION,
    FALL,
    FIRE,
    FIRE_TICK,
    LAVA,
    DROWNING,
    BLOCK_EXPLOSION,
    ENTITY_EXPLOSION,
    VOID,
    LIGHTNING,
    SUICIDE,
    STARVATION,
    POISON,
    MAGIC,
    WITHER,
    FALLING_BLOCK,
    THORNS,
    CUSTOM,
    /**
     * Toute autre cause, en général propre aux versions récentes (balayage à l'épée, sol brûlant, gel…).
     */
    OTHER
}
