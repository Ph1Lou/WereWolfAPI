package fr.ph1lou.werewolftestkit;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.stream.Collectors;

/**
 * Retient tous les événements de WereWolfPlugin et de ses addons depuis le début du test.
 */
final class Evenements implements Listener {

    private static final String PLUGIN = "WereWolfPlugin";

    private final Plugin plugin;
    private final Set<Class<?>> suivis = new HashSet<>();
    private final List<Event> recus = new ArrayList<>();

    Evenements(Plugin plugin) {
        this.plugin = plugin;
    }

    /**
     * À appeler sur le fil du serveur, une fois tous les plugins chargés.
     */
    void suivreLesPlugins() throws IOException, URISyntaxException {
        this.suivre(EntityDamageByEntityEvent.class);
        for (Plugin autre : Bukkit.getPluginManager().getPlugins()) {
            if (autre != this.plugin && (autre.getName().equals(PLUGIN) || autre.getDescription().getDepend().contains(PLUGIN))) {
                this.suivreLeJar(autre);
            }
        }
    }

    private void suivreLeJar(Plugin autre) throws IOException, URISyntaxException {
        List<String> classes;
        try (JarFile jar = new JarFile(new File(autre.getClass().getProtectionDomain().getCodeSource().getLocation().toURI()))) {
            classes = jar.stream()
                    .map(entree -> entree.getName())
                    .filter(nom -> nom.endsWith("Event.class") || nom.matches("fr/ph1lou/werewolfapi/events/.*\\.class"))
                    .map(nom -> nom.substring(0, nom.length() - ".class".length()).replace('/', '.'))
                    .collect(Collectors.toList());
        }
        for (String classe : classes) {
            try {
                Class<?> type = Class.forName(classe, false, autre.getClass().getClassLoader());
                if (Event.class.isAssignableFrom(type) && !Modifier.isAbstract(type.getModifiers())) {
                    this.suivre(type.asSubclass(Event.class));
                }
            } catch (ClassNotFoundException | LinkageError e) {
                // Une classe prévue pour une autre version de Minecraft ou un plugin absent.
            }
        }
    }

    private void suivre(Class<? extends Event> type) {
        if (this.suivis.add(type)) {
            // Un événement et ses parents peuvent partager la même liste : chacun ne garde que les siens.
            Bukkit.getPluginManager().registerEvent(type, this, EventPriority.MONITOR, (listener, event) -> {
                if (event.getClass() == type) {
                    synchronized (this.recus) {
                        this.recus.add(event);
                    }
                }
            }, this.plugin);
        }
    }

    void oublier() {
        synchronized (this.recus) {
            this.recus.clear();
        }
    }

    <E extends Event> List<E> recus(Class<E> type) {
        if (!this.suivis.contains(type)) {
            throw new AssertionError(type.getName() + " n'est pas un événement de WereWolfPlugin ou d'un addon");
        }
        synchronized (this.recus) {
            return this.recus.stream().filter(type::isInstance).map(type::cast).collect(Collectors.toList());
        }
    }
}
