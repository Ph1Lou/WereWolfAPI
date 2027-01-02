package fr.ph1lou.werewolfapi.platform.spi;

import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.addons.IAddonGuard;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Le serveur sur lequel tourne WereWolfPlugin, choisi une seule fois à son démarrage.
 */
public final class Platforms {

    private static volatile Platform platform;
    private static volatile GetWereWolfAPI api;
    private static volatile IAddonGuard addonGuard;

    private Platforms() {
    }

    /**
     * À appeler par WereWolfPlugin avant toute autre classe de l'API.
     */
    public static void install(@NotNull Platform newPlatform) {
        platform = newPlatform;
    }

    /**
     * @param newAddonGuard null pour ne pas isoler les addons
     */
    public static void install(@NotNull GetWereWolfAPI newApi, @Nullable IAddonGuard newAddonGuard) {
        api = newApi;
        addonGuard = newAddonGuard;
    }

    /**
     * @throws IllegalStateException si WereWolfPlugin n'est pas démarré
     */
    public static Platform get() {
        if (platform == null) {
            throw new IllegalStateException("WereWolfPlugin not loaded");
        }
        return platform;
    }

    /**
     * @throws IllegalStateException si WereWolfPlugin n'est pas démarré
     */
    public static GetWereWolfAPI getApi() {
        if (api == null) {
            throw new IllegalStateException("WereWolfPlugin not loaded");
        }
        return api;
    }

    @Nullable
    public static IAddonGuard getAddonGuard() {
        return addonGuard;
    }

    /**
     * Enveloppe l'action pour contenir ses erreurs si elle vient d'un addon.
     */
    public static Runnable guard(@NotNull Class<?> owner, @NotNull String name, @NotNull Runnable action) {
        IAddonGuard guard = addonGuard;
        return guard == null ? action : guard.guard(owner, name, action);
    }
}
