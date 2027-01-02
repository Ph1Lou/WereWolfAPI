package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.annotations.SharedWithParent;
import fr.ph1lou.werewolfapi.enums.HandlerPriority;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/**
 * Distribue les événements du jeu : par priorité, puis dans l'ordre d'enregistrement.
 */
final class GameEventBus {

    private static final Handler[] NONE = {};
    private static final Map<Class<?>, List<Handler>> HANDLERS = new HashMap<>();
    /** Écouteurs de chaque événement, triés au premier envoi. Vidé à chaque changement. */
    private static final Map<Class<?>, Handler[]> SORTED = new ConcurrentHashMap<>();
    private static long registered = 0;

    private GameEventBus() {
    }

    static synchronized void register(GameListener listener, Class<?> type, HandlerPriority priority,
                                      boolean ignoreCancelled, HandlerExecutor executor) {
        HANDLERS.computeIfAbsent(type, key -> new ArrayList<>())
                .add(new Handler(listener, priority, ignoreCancelled, executor, registered++));
        SORTED.clear();
    }

    static synchronized void unregister(GameListener listener) {
        boolean changed = false;
        for (List<Handler> handlers : HANDLERS.values()) {
            changed |= handlers.removeIf(handler -> handler.listener == listener);
        }
        if (changed) {
            SORTED.clear();
        }
    }

    static synchronized void addListeners(Set<Object> listeners) {
        HANDLERS.values().forEach(handlers -> handlers.forEach(handler -> listeners.add(handler.listener)));
    }

    /**
     * Un écouteur ajouté ou retiré pendant l'envoi ne compte qu'à partir de l'événement suivant. Une erreur n'empêche
     * pas les autres de recevoir l'événement.
     */
    static void call(GameEvent event) {
        Handler[] handlers = SORTED.get(event.getClass());
        if (handlers == null) {
            handlers = sort(event.getClass());
        }
        for (Handler handler : handlers) {
            if (handler.ignoreCancelled && event instanceof CancellableEvent && ((CancellableEvent) event).isCancelled()) {
                continue;
            }
            try {
                handler.executor.execute(handler.listener, event);
            } catch (Throwable throwable) {
                GameServer.getLogger().log(Level.SEVERE, String.format("[WereWolfPlugin] Could not pass event %s to %s",
                        event.getClass().getSimpleName(), handler.listener.getClass().getName()), throwable);
            }
        }
    }

    private static synchronized Handler[] sort(Class<?> event) {
        List<Handler> handlers = new ArrayList<>();
        for (Class<?> type = event; type != null; type = type.getSuperclass()) {
            handlers.addAll(HANDLERS.getOrDefault(type, new ArrayList<>()));
            if (!type.isAnnotationPresent(SharedWithParent.class)) {
                break;
            }
        }
        handlers.sort(Comparator.comparing((Handler handler) -> handler.priority).thenComparingLong(handler -> handler.order));
        Handler[] sorted = handlers.toArray(NONE);
        SORTED.put(event, sorted);
        return sorted;
    }

    private static final class Handler {

        private final GameListener listener;
        private final HandlerPriority priority;
        private final boolean ignoreCancelled;
        private final HandlerExecutor executor;
        private final long order;

        private Handler(GameListener listener, HandlerPriority priority, boolean ignoreCancelled,
                        HandlerExecutor executor, long order) {
            this.listener = listener;
            this.priority = priority;
            this.ignoreCancelled = ignoreCancelled;
            this.executor = executor;
            this.order = order;
        }
    }
}
