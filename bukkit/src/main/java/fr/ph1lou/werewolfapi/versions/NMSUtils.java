package fr.ph1lou.werewolfapi.versions;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class NMSUtils {

    /**
     * Classes déjà cherchées, vides si elles n'existent pas sur ce serveur : en 1.8, chaque barre d'action en demande
     * plusieurs, et chercher une classe absente parcourt tous les plugins.
     */
    private static final Map<String, Optional<Class<?>>> CLASSES = new ConcurrentHashMap<>();
    private static volatile PacketAccess packetAccess = null;

    public static String getVersion() {
        if (version != null) {
            return version;
        } else {
            String name = Bukkit.getServer().getClass().getPackage().getName();
            return name.substring(name.lastIndexOf(46) + 1) + ".";
        }
    }    private static final String version = getVersion();

    public static Method getMethod(Class<?> c, String name) throws ReflectiveOperationException {
        return getMethod(c, name, -1);
    }

    public static Method getMethod(Class<?> c, String name, int args) throws ReflectiveOperationException {
        for (Method method : c.getMethods()) {
            if (method.getName().equals(name) && (args == -1 || method.getParameterCount() == args)) {
                method.setAccessible(true);
                return method;
            }
        }

        for (Method method : c.getDeclaredMethods()) {
            if (method.getName().equals(name)) {
                method.setAccessible(true);
                return method;
            }
        }

        throw new ReflectiveOperationException("Method " + name + " not found in " + c.getName());
    }

    public static Method getMethod(Class<?> c, String name, Class<?>... argTypes) throws ReflectiveOperationException {

        for (Method method : c.getMethods()) {
            if (method.getName().equals(name) && Arrays.equals(method.getParameterTypes(), argTypes)) {
                method.setAccessible(true);
                return method;
            }
        }

        for (Method method : c.getDeclaredMethods()) {
            if (method.getName().equals(name) && Arrays.equals(method.getParameterTypes(), argTypes)) {
                method.setAccessible(true);
                return method;
            }
        }

        throw new ReflectiveOperationException("Method " + name + " not found in " + c.getName());
    }

    public static void sendPacket(Player player, Object packet) {
        try {
            PacketAccess access = packetAccess;
            if (access == null || access.playerClass != player.getClass()) {
                access = new PacketAccess(player.getClass());
                packetAccess = access;
            }
            Object handle = access.getHandle.invoke(player);
            access.sendPacket.invoke(access.playerConnection.get(handle), packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Class<?> getNMSClass(String name) throws ClassNotFoundException {
        Optional<Class<?>> known = CLASSES.get(name);
        if (known == null) {
            known = Optional.ofNullable(findNMSClass(name));
            CLASSES.put(name, known);
        }
        return known.orElseThrow(() -> new ClassNotFoundException(name));
    }

    private static Class<?> findNMSClass(String name) {
        try {
            return getClassWithException(name);
        } catch (ClassNotFoundException ex1) {
            // Continue and try craft class
        }
        try {
            return getCraftClassWithException(name);
        } catch (ClassNotFoundException ex2) {
            return null;
        }
    }

    private static Class<?> getClassWithException(String name) throws ClassNotFoundException {
        String className = "net.minecraft.server." + getVersion() + name;
        return Class.forName(className);
    }

    private static Class<?> getCraftClassWithException(String name) throws ClassNotFoundException {
        String classname = "org.bukkit.craftbukkit." + getVersion() + name;
        return Class.forName(classname);
    }

    /**
     * Chemin d'un joueur à sa connexion, cherché une seule fois.
     */
    private static class PacketAccess {
        private final Class<?> playerClass;
        private final Method getHandle;
        private final Field playerConnection;
        private final Method sendPacket;

        private PacketAccess(Class<?> playerClass) throws ReflectiveOperationException {
            this.playerClass = playerClass;
            this.getHandle = playerClass.getMethod("getHandle");
            this.playerConnection = this.getHandle.getReturnType().getField("playerConnection");
            this.sendPacket = this.playerConnection.getType().getMethod("sendPacket", getNMSClass("Packet"));
        }
    }


}