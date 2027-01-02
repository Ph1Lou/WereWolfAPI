package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.addons.IAddonGuard;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.Nullable;

/**
 * Accès à WereWolfPlugin et à ses services.
 */
public final class BukkitServer {

    private static Plugin plugin;

    private BukkitServer() {
    }

    /**
     * @throws IllegalStateException si WereWolfPlugin n'est pas chargé
     */
    public static Plugin getPlugin() {
        if (plugin == null) {
            plugin = (Plugin) Bukkit.getServer().getServicesManager().load(GetWereWolfAPI.class);
            if (plugin == null) {
                throw new IllegalStateException("WereWolfPlugin not loaded");
            }
        }
        return plugin;
    }

    public static boolean isPluginEnabled() {
        return getPlugin().isEnabled();
    }

    @Nullable
    public static IAddonGuard getAddonGuard() {
        return Bukkit.getServer().getServicesManager().load(IAddonGuard.class);
    }
}
