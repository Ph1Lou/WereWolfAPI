package fr.ph1lou.werewolfapi.platform;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Message du chat dont certaines parties réagissent au clic ou au survol.
 *
 * <pre>{@code
 * ChatMessage.text("Choisissez : ")
 *         .append(ChatMessage.runCommand("[sauver]", "/ww sauver Ph1Lou", "Une seule fois par partie"));
 * }</pre>
 */
public final class ChatMessage {

    private final String text;
    private final Click click;
    private final String value;
    @Nullable
    private final String hover;
    private final List<ChatMessage> parts = new ArrayList<>();

    private ChatMessage(String text, Click click, String value, @Nullable String hover) {
        this.text = text;
        this.click = click;
        this.value = value;
        this.hover = hover;
    }

    public static ChatMessage text(@NotNull String text) {
        return new ChatMessage(text, Click.NONE, "", null);
    }

    /**
     * @param command la commande exécutée au clic, avec son /
     */
    public static ChatMessage runCommand(@NotNull String text, @NotNull String command) {
        return runCommand(text, command, null);
    }

    public static ChatMessage runCommand(@NotNull String text, @NotNull String command, @Nullable String hover) {
        return new ChatMessage(text, Click.RUN_COMMAND, command, hover);
    }

    /**
     * @param command la commande écrite dans le chat du joueur au clic, sans être envoyée
     */
    public static ChatMessage suggestCommand(@NotNull String text, @NotNull String command) {
        return suggestCommand(text, command, null);
    }

    public static ChatMessage suggestCommand(@NotNull String text, @NotNull String command, @Nullable String hover) {
        return new ChatMessage(text, Click.SUGGEST_COMMAND, command, hover);
    }

    public static ChatMessage openUrl(@NotNull String text, @NotNull String url) {
        return new ChatMessage(text, Click.OPEN_URL, url, null);
    }

    /**
     * Ajoute une partie à la suite du message.
     *
     * @return ce message
     */
    public ChatMessage append(@NotNull ChatMessage part) {
        this.parts.add(part);
        return this;
    }

    public ChatMessage append(@NotNull String text) {
        return this.append(text(text));
    }

    public String getText() {
        return this.text;
    }

    public Click getClick() {
        return this.click;
    }

    /**
     * @return la commande ou l'adresse du clic, vide s'il n'y en a pas
     */
    public String getValue() {
        return this.value;
    }

    @Nullable
    public String getHover() {
        return this.hover;
    }

    public List<ChatMessage> getParts() {
        return Collections.unmodifiableList(this.parts);
    }

    public enum Click {
        NONE,
        RUN_COMMAND,
        SUGGEST_COMMAND,
        OPEN_URL
    }
}
