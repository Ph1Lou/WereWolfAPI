package fr.ph1lou.werewolftestkit;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;

/**
 * Retient les événements d'un type, même annulés, à partir de l'appel à {@link PartieTest#ecouter}.
 */
public final class Ecoute<E extends Event> implements Listener {

    private final Serveur serveur;
    private final Class<E> type;
    private final List<E> recus = new CopyOnWriteArrayList<>();

    Ecoute(Plugin plugin, Serveur serveur, Class<E> type) {
        this.serveur = serveur;
        this.type = type;
        serveur.executer(() -> {
            Bukkit.getPluginManager().registerEvent(type, this, EventPriority.MONITOR, (listener, event) -> {
                if (type.isInstance(event)) {
                    this.recus.add(type.cast(event));
                }
            }, plugin);
            return null;
        });
    }

    public List<E> recus() {
        return new ArrayList<>(this.recus);
    }

    public E attendre(int secondes) {
        return this.attendre(secondes, event -> true);
    }

    public E attendre(int secondes, Predicate<E> filtre) {
        this.serveur.attendre(this.type.getSimpleName(), secondes, () -> this.recus.stream().anyMatch(filtre));
        return this.recus.stream().filter(filtre).findFirst().orElseThrow(IllegalStateException::new);
    }

    void arreter() {
        HandlerList.unregisterAll(this);
    }
}
