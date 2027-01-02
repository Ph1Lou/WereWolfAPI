package fr.ph1lou.werewolftestkit;

import fr.ph1lou.werewolfapi.addons.IModule;
import fr.ph1lou.werewolfapi.enums.HandlerPriority;
import fr.ph1lou.werewolfapi.platform.GameEvent;
import fr.ph1lou.werewolfapi.platform.GameEvents;
import fr.ph1lou.werewolfapi.platform.GameListener;
import fr.ph1lou.werewolfapi.registers.IRegisterManager;
import org.bukkit.Bukkit;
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
final class Evenements implements GameListener, Listener {

    private final Plugin plugin;
    private final Set<Class<?>> suivis = new HashSet<>();
    private final List<Object> recus = new ArrayList<>();

    Evenements(Plugin plugin) {
        this.plugin = plugin;
    }

    /**
     * À appeler sur le fil du serveur, une fois tous les plugins chargés.
     */
    void suivreLesPlugins() throws IOException, URISyntaxException {
        this.suivis.add(EntityDamageByEntityEvent.class);
        Bukkit.getPluginManager().registerEvent(EntityDamageByEntityEvent.class, this, EventPriority.MONITOR, (listener, event) -> {
            if (event.getClass() == EntityDamageByEntityEvent.class) {
                this.retenir(event);
            }
        }, this.plugin);
        IRegisterManager registre = PartieTest.api().getRegisterManager();
        for (IModule module : registre.getModulesRegister().stream()
                .map(w -> registre.getAddon(w.getAddonKey()).orElseThrow(IllegalStateException::new))
                .collect(Collectors.toList())) {
            this.suivreLeJar(module);
        }
    }

    private void suivreLeJar(IModule autre) throws IOException, URISyntaxException {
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
                if (GameEvent.class.isAssignableFrom(type) && !Modifier.isAbstract(type.getModifiers())) {
                    this.suivre(type.asSubclass(GameEvent.class));
                }
            } catch (ClassNotFoundException | LinkageError e) {
                // Une classe prévue pour une autre version de Minecraft ou un plugin absent.
            }
        }
    }

    private <E extends GameEvent> void suivre(Class<E> type) {
        if (this.suivis.add(type)) {
            GameEvents.listen(this, type, HandlerPriority.MONITOR, false, event -> {
                // Un événement peut être partagé avec ses parents : chacun ne garde que les siens.
                if (event.getClass() == type) {
                    this.retenir(event);
                }
            });
        }
    }

    private void retenir(Object event) {
        synchronized (this.recus) {
            this.recus.add(event);
        }
    }

    void oublier() {
        synchronized (this.recus) {
            this.recus.clear();
        }
    }

    <E> List<E> recus(Class<E> type) {
        if (!this.suivis.contains(type)) {
            throw new AssertionError(type.getName() + " n'est pas un événement de WereWolfPlugin ou d'un addon");
        }
        synchronized (this.recus) {
            return this.recus.stream().filter(type::isInstance).map(type::cast).collect(Collectors.toList());
        }
    }
}
