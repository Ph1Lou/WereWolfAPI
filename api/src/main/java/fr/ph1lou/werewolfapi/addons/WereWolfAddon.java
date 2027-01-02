package fr.ph1lou.werewolfapi.addons;

import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.platform.GameServer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.File;
import java.io.InputStream;

/**
 * Classe principale d'un addon, annotée {@link fr.ph1lou.werewolfapi.annotations.ModuleWerewolf}. Le jar se dépose dans
 * {@code plugins/WereWolfPlugin/addons} ; il ne contient ni {@code plugin.yml}, ni code propre au serveur.
 *
 * <pre>{@code
 * @ModuleWerewolf(key = "mon_addon.name",
 *         loreKeys = "mon_addon.description",
 *         item = UniversalMaterial.FEATHER,
 *         defaultLanguage = "fr_FR",
 *         authors = @Author(uuid = "056be797-2a0b-4807-9af5-37faf5384396", name = "Ph1Lou"))
 * public class MonAddon extends WereWolfAddon {
 * }
 * }</pre>
 *
 * <p>Les classes annotées du même paquet et de ses sous-paquets sont enregistrées toutes seules.</p>
 */
public abstract class WereWolfAddon implements IModule {

    private IModule module;

    /**
     * Appelée par WereWolfPlugin, une seule fois, avant {@link #onEnable()}.
     */
    public final void init(@NotNull IModule module) {
        if (this.module != null) {
            throw new IllegalStateException("Already initialized");
        }
        this.module = module;
    }

    /**
     * Appelée au démarrage du serveur, avant la création de la première partie.
     */
    public void onEnable() {
    }

    /**
     * Appelée à l'arrêt du serveur.
     */
    public void onDisable() {
    }

    /**
     * @return le début de sa clef : {@code mon_addon} pour {@code mon_addon.name}. C'est aussi le nom de son dossier.
     */
    @Override
    public final String getName() {
        return this.module.getName();
    }

    @Override
    public final File getDataFolder() {
        return this.module.getDataFolder();
    }

    @Override
    @Nullable
    public final InputStream getResource(String path) {
        return this.module.getResource(path);
    }

    /**
     * @return la partie en cours et le registre des rôles, scénarios…
     */
    public final GetWereWolfAPI getWereWolfAPI() {
        return GameServer.getWereWolfAPI();
    }
}
