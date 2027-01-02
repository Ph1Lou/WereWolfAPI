package fr.ph1lou.werewolfapi.platform;

/**
 * Couleur d'une particule affichée avec {@link OnlinePlayer#showColoredParticle}.
 */
public enum ParticleColor {
    WHITE(0xFFFFFF),
    RED(0xFF0000);

    private final int rgb;

    ParticleColor(int rgb) {
        this.rgb = rgb;
    }

    public int getRgb() {
        return this.rgb;
    }
}
