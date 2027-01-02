package fr.ph1lou.werewolfapi.platform.bukkit;

import org.bukkit.event.Event;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * Correspondance entre les événements du serveur vus par l'API ({@code platform.events}) et ceux de Bukkit.
 *
 * <p>Une méthode {@code @GameEventHandler} qui demande une de ces vues est enregistrée directement sur l'événement
 * Bukkit correspondant : elle garde donc exactement sa priorité et son {@code ignoreCancelled}, y compris face aux
 * autres plugins. Aucun second événement n'est envoyé.</p>
 */
public final class EventBridges {

    private static final Map<Class<?>, Bridge<?>> BRIDGES = new ConcurrentHashMap<>();

    static {
        ServerEvents.register();
    }

    private EventBridges() {
    }

    /**
     * @param view    le type demandé par les méthodes {@code @GameEventHandler}
     * @param source  l'événement Bukkit à écouter
     * @param adapter construit la vue, ou renvoie null si cet événement ne la concerne pas
     */
    public static <E extends Event, V> void register(Class<V> view, Class<E> source, Function<? super E, ? extends V> adapter) {
        BRIDGES.put(view, new Bridge<>(source, adapter));
    }

    @Nullable
    public static Bridge<?> get(Class<?> view) {
        return BRIDGES.get(view);
    }

    public static final class Bridge<E extends Event> {

        private final Class<E> source;
        private final Function<? super E, ?> adapter;

        private Bridge(Class<E> source, Function<? super E, ?> adapter) {
            this.source = source;
            this.adapter = adapter;
        }

        public Class<E> getSource() {
            return this.source;
        }

        /**
         * @return la vue, ou null si l'événement ne concerne pas la méthode
         */
        @Nullable
        public Object adapt(Event event) {
            return this.source.isInstance(event) ? this.adapter.apply(this.source.cast(event)) : null;
        }
    }
}
