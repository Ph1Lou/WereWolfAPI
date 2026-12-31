package fr.ph1lou.werewolftestkit;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Les tests ont leur propre fil d'exécution, ce qui leur permet d'attendre ;
 * tout ce qui touche au jeu passe par celui du serveur.
 */
final class Serveur {

    private final Plugin plugin;

    Serveur(Plugin plugin) {
        this.plugin = plugin;
    }

    <T> T executer(Callable<T> action) {
        if (Bukkit.isPrimaryThread()) {
            try {
                return action.call();
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
        try {
            return Bukkit.getScheduler().callSyncMethod(this.plugin, action).get(60, TimeUnit.SECONDS);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof AssertionError) {
                throw (AssertionError) e.getCause();
            }
            throw new IllegalStateException(e.getCause());
        } catch (TimeoutException e) {
            throw new AssertionError("Le serveur est figé depuis 60 s");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    void attendre(String quoi, int secondes, Callable<Boolean> condition) {
        long limite = System.nanoTime() + TimeUnit.SECONDS.toNanos(secondes);
        while (!this.executer(condition)) {
            if (System.nanoTime() > limite) {
                throw new AssertionError(String.format("Délai dépassé (%d s) en attendant : %s", secondes, quoi));
            }
            this.pause(100);
        }
    }

    void pause(long millisecondes) {
        try {
            Thread.sleep(millisecondes);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }
}
