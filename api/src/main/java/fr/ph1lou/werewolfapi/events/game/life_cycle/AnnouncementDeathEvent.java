package fr.ph1lou.werewolfapi.events.game.life_cycle;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.player.utils.Formatter;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.ArrayList;
import java.util.List;

public class AnnouncementDeathEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final IPlayerWW targetPlayer;
    private final List<Formatter> formatters = new ArrayList<>();
    private String playerName;
    private String role;
    private String format;
    private boolean cancel = false;

    /**
     * @param playerWW     the player dead
     * @param targetPlayer the player who will show the message
     * @param format       the message
     */
    public AnnouncementDeathEvent(IPlayerWW playerWW, IPlayerWW targetPlayer, String format) {
        this.playerWW = playerWW;
        this.playerName = playerWW.getName();
        this.role = playerWW.getDeathRole();
        this.targetPlayer = targetPlayer;
        this.format = format;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    /**
     * Récuperez le joueur décédé
     *
     * @return le joueur
     */
    public IPlayerWW getPlayerWW() {
        return this.playerWW;
    }

    /**
     * Recupérez le joueur a qui est adressé l'annonce de mort
     *
     * @return le joueur
     */
    public IPlayerWW getTargetPlayer() {
        return this.targetPlayer;
    }

    public List<? extends Formatter> getFormatters() {
        return formatters;
    }

    public void addFormatter(Formatter formatter) {
        this.formatters.add(formatter);
    }

    @Override
    public boolean isCancelled() {
        return this.cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}