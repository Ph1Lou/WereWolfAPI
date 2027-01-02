package fr.ph1lou.werewolfapi.platform;

/**
 * Couleur d'une particule affichée avec {@link OnlinePlayer#showColoredParticle}.
 */
public enum ParticleColor {
    WHITE(0xFFFFFF),
    RED(0xFF0000),
    BLUE(0x0000FF),
    GREEN(0x008000),
    YELLOW(0xFFFF00);

    private final int rgb;

    ParticleColor(int rgb) {
        this.rgb = rgb;
    }

    public int getRgb() {
        return this.rgb;
    }
}
