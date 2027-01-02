package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.versions.VersionedField;
import org.bukkit.Sound;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class Sounds {

    private static final Map<String, Optional<Sound>> SOUNDS = new ConcurrentHashMap<>();

    private Sounds() {
    }

    /**
     * @param names noms du son selon les versions, dans l'ordre de préférence
     */
    public static void play(String[] names, OnlinePlayer player, Position position, float volume, float pitch) {
        SOUNDS.computeIfAbsent(String.join(",", names), key -> find(names)).ifPresent(sound ->
                BukkitAdapter.player(player).playSound(BukkitAdapter.location(position), sound, volume, pitch));
    }

    private static Optional<Sound> find(String[] names) {
        Sound sound = VersionedField.resolve(Sound.class, names);
        if (sound == null) {
            // Son propre aux versions récentes : même repli qu'avant.
            sound = VersionedField.resolve(Sound.class, "ENTITY_IRON_GOLEM_DEATH", "ENTITY_IRONGOLEM_DEATH", "IRONGOLEM_DEATH");
        }
        return Optional.ofNullable(sound);
    }
}
