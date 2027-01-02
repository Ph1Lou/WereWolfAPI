package fr.ph1lou.werewolfapi.enums;

/**
 * Particules sans couleur utilisables de la 1.8.8 aux dernières versions.
 * Les noms sont essayés dans l'ordre : {@code Particle} à partir de la 1.9, {@code EnumParticle} (NMS) en 1.8.
 */
public enum UniversalParticle {

    FLAME("FLAME"),
    LAVA("LAVA"),
    /**
     * Encre du poulpe à partir de la 1.13, fumée noire avant.
     */
    SQUID_INK("SQUID_INK", "LARGE_SMOKE", "SMOKE_LARGE");

    private final String[] names;

    UniversalParticle(String... names) {
        this.names = names;
    }

    public String[] getNames() {
        return this.names.clone();
    }
}
