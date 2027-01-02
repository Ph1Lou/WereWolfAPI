package fr.ph1lou.werewolfapi.enums;

/**
 * Couleurs du chat. {@link #toString()} donne le code à placer dans un texte :
 * {@code TextColor.RED + "Attention"}.
 */
public enum TextColor {
    BLACK('0'),
    DARK_BLUE('1'),
    DARK_GREEN('2'),
    DARK_AQUA('3'),
    DARK_RED('4'),
    DARK_PURPLE('5'),
    GOLD('6'),
    GRAY('7'),
    DARK_GRAY('8'),
    BLUE('9'),
    GREEN('a'),
    AQUA('b'),
    RED('c'),
    LIGHT_PURPLE('d'),
    YELLOW('e'),
    WHITE('f');

    private static final char SECTION = '§';
    private static final String CODES = "0123456789AaBbCcDdEeFfKkLlMmNnOoRrXx";

    private final String code;

    TextColor(char code) {
        this.code = String.valueOf(SECTION) + code;
    }

    /**
     * Remplace les codes écrits avec un autre symbole, par exemple {@code &c}, par les codes du chat.
     */
    public static String translateCodes(char symbol, String text) {
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length - 1; i++) {
            if (chars[i] == symbol && CODES.indexOf(chars[i + 1]) > -1) {
                chars[i] = SECTION;
                chars[i + 1] = Character.toLowerCase(chars[i + 1]);
            }
        }
        return new String(chars);
    }

    @Override
    public String toString() {
        return this.code;
    }
}
