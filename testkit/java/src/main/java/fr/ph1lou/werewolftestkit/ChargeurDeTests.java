package fr.ph1lou.werewolftestkit;

import fr.ph1lou.werewolfapi.registers.IRegisterManager;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Donne aux tests les classes des addons : chaque addon a son propre chargeur de classes.
 */
final class ChargeurDeTests extends URLClassLoader {

    ChargeurDeTests(File jar, ClassLoader parent) throws MalformedURLException {
        super(new URL[]{jar.toURI().toURL()}, parent);
    }

    @Override
    protected Class<?> findClass(String nom) throws ClassNotFoundException {
        try {
            return super.findClass(nom);
        } catch (ClassNotFoundException e) {
            for (ClassLoader addon : addons()) {
                try {
                    return addon.loadClass(nom);
                } catch (ClassNotFoundException ignored) {
                    // Dans un autre addon, peut-être.
                }
            }
            throw e;
        }
    }

    private static List<ClassLoader> addons() {
        IRegisterManager registre = PartieTest.api().getRegisterManager();
        return registre.getModulesRegister().stream()
                .map(w -> registre.getAddon(w.getAddonKey()).orElseThrow(IllegalStateException::new))
                .map(module -> module.getClass().getClassLoader())
                .distinct()
                .collect(Collectors.toList());
    }
}
