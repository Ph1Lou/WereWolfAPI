package fr.ph1lou.werewolfapi.platform.bukkit;

import fr.ph1lou.werewolfapi.enums.HandlerPriority;
import fr.ph1lou.werewolfapi.platform.GameListener;
import fr.ph1lou.werewolfapi.platform.HandlerExecutor;
import fr.ph1lou.werewolfapi.platform.spi.PlatformEvents;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.EventException;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.jetbrains.annotations.NotNull;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * Correspondance entre les événements du serveur vus par l'API ({@code platform.events}) et ceux de Bukkit.
 *
 * <p>Une méthode {@code @GameEventHandler} qui demande une de ces vues est enregistrée directement sur l'événement
 * Bukkit correspondant : elle garde donc exactement sa priorité et son {@code ignoreCancelled}, y compris face aux
 * autres plugins. Aucun second événement n'est envoyé.</p>
 *
 * <p>WereWolfPlugin peut aussi demander directement un événement Bukkit.</p>
 */
public final class EventBridges implements PlatformEvents {

    private static final Map<Class<?>, Bridge<?>> BRIDGES = new ConcurrentHashMap<>();
    /** Ce que Bukkit connaît de chaque écouteur. */
    private static final Map<GameListener, Listener> PROXIES = new IdentityHashMap<>();

    static {
        ServerEvents.register();
    }

    EventBridges() {
    }

    /**
     * @param view    le type demandé par les méthodes {@code @GameEventHandler}
     * @param source  l'événement Bukkit à écouter
     * @param adapter construit la vue, ou renvoie null si cet événement ne la concerne pas
     */
    public static <E extends Event, V> void register(Class<V> view, Class<E> source, Function<? super E, ? extends V> adapter) {
        BRIDGES.put(view, new Bridge<>(source, adapter));
    }

    @Override
    public boolean isServerEvent(@NotNull Class<?> type) {
        return BRIDGES.containsKey(type) || Event.class.isAssignableFrom(type);
    }

    @Override
    public void listen(@NotNull GameListener listener, @NotNull Class<?> type, @NotNull HandlerPriority priority,
                       boolean ignoreCancelled, @NotNull HandlerExecutor executor) {
        Bridge<?> bridge = BRIDGES.get(type);
        if (bridge == null) {
            bridge = new Bridge<>(type.asSubclass(Event.class), Function.identity());
        }
        Bridge<?> source = bridge;
        Listener proxy;
        synchronized (PROXIES) {
            proxy = PROXIES.computeIfAbsent(listener, key -> new Listener() {
            });
        }
        Bukkit.getPluginManager().registerEvent(source.source, proxy, EventPriority.valueOf(priority.name()), (ignored, event) -> {
            // Une HandlerList est partagée par toute une famille d'événements (EntityDamageEvent et
            // EntityDamageByEntityEvent…) : Bukkit transmet aussi ceux qui ne sont pas du type attendu.
            Object view = source.adapt(event);
            if (view == null) {
                return;
            }
            try {
                executor.execute(listener, view);
            } catch (Throwable throwable) {
                throw new EventException(throwable);
            }
        }, BukkitPlatform.getPlugin(), ignoreCancelled);
    }

    @Override
    public void unregister(@NotNull GameListener listener) {
        Listener proxy;
        synchronized (PROXIES) {
            proxy = PROXIES.remove(listener);
        }
        if (proxy != null) {
            HandlerList.unregisterAll(proxy);
        }
    }

    @Override
    public void addListeners(@NotNull Set<Object> listeners) {
        synchronized (PROXIES) {
            listeners.addAll(PROXIES.keySet());
        }
    }

    private static final class Bridge<E extends Event> {

        private final Class<E> source;
        private final Function<? super E, ?> adapter;

        private Bridge(Class<E> source, Function<? super E, ?> adapter) {
            this.source = source;
            this.adapter = adapter;
        }

        /**
         * @return la vue, ou null si l'événement ne concerne pas la méthode
         */
        private Object adapt(Event event) {
            return this.source.isInstance(event) ? this.adapter.apply(this.source.cast(event)) : null;
        }
    }
}
