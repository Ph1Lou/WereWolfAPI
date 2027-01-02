package fr.ph1lou.werewolfapi.addons;

import org.jetbrains.annotations.Nullable;

import java.io.File;
import java.io.InputStream;

/**
 * Ce qui déclare des rôles, des scénarios, des commandes… : WereWolfPlugin lui-même ou un {@link WereWolfAddon}.
 */
public interface IModule {

    String getName();

    /**
     * @return le dossier de ses fichiers (langues, équipements, réglages), qui n'existe pas forcément encore
     */
    File getDataFolder();

    /**
     * @return un fichier de son jar, ou null s'il n'existe pas
     */
    @Nullable
    InputStream getResource(String path);
}
