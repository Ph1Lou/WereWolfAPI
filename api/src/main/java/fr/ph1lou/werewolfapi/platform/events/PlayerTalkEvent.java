package fr.ph1lou.werewolfapi.platform.events;

import org.jetbrains.annotations.NotNull;

/**
 * Un joueur écrit dans le chat. Peut arriver hors du fil principal : ne pas toucher au monde.
 */
public interface PlayerTalkEvent extends PlayerEvent, CancellableEvent {

    String getMessage();

    /**
     * @return le message affiché, avec {@code %s} pour le nom du joueur puis {@code %s} pour ce qu'il a écrit
     */
    String getFormat();

    void setFormat(@NotNull String format);
}
