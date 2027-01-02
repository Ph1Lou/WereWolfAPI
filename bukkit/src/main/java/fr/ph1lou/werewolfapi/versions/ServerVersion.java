package fr.ph1lou.werewolfapi.versions;

import org.bukkit.Bukkit;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ServerVersion {

    /**
     * Dernière version mineure de 1.x prise en charge : valeur de repli si le format est inconnu.
     */
    private static final int LATEST_KNOWN_VERSION = 21;
    private static final Pattern VERSION_PATTERN = Pattern.compile("^(\\d+)\\.(\\d+)");
    private static int serverVersion = 0;

    /**
     * Renvoie un numéro de version comparable :
     * <ul>
     *     <li>{@code 1.x} (ex. 1.21.4) donne {@code x} (21) ;</li>
     *     <li>le numérotage par année de Minecraft (ex. 26.1) donne l'année (26), toujours supérieure à 21.</li>
     * </ul>
     */
    public static int get() {
        if (serverVersion == 0) {
            serverVersion = parseServerVersion(Bukkit.getBukkitVersion());
        }
        return serverVersion;
    }

    static int parseServerVersion(String versionString) {
        Matcher matcher = VERSION_PATTERN.matcher(versionString == null ? "" : versionString);

        if (matcher.find()) {
            int major = Integer.parseInt(matcher.group(1));
            int minor = Integer.parseInt(matcher.group(2));

            if (major == 1 && minor >= 8) {
                return minor;
            }
            if (major > LATEST_KNOWN_VERSION) {
                return major;
            }
        }

        Bukkit.getLogger().warning("[WereWolfPlugin] Failed to detect server version! " + versionString
                + "? Using 1." + LATEST_KNOWN_VERSION + " compatibility.");
        return LATEST_KNOWN_VERSION;
    }

    private ServerVersion() {
    }
}
