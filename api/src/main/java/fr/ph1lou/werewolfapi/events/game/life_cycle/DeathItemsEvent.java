package fr.ph1lou.werewolfapi.events.game.life_cycle;

import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.events.CancellableEvent;
import fr.ph1lou.werewolfapi.platform.GameEvent;
import fr.ph1lou.werewolfapi.platform.GameItem;

import java.util.List;

public class DeathItemsEvent extends GameEvent implements CancellableEvent {

    private final IPlayerWW playerWW;
    private final List<GameItem> items;
    private Position position;
    private boolean cancel = false;

    public DeathItemsEvent(IPlayerWW playerWW, List<GameItem> items, Position position) {
        this.playerWW = playerWW;
        this.items = items;
        this.position = position;
    }

    @Override
    public boolean isCancelled() {
        return this.cancel;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public List<GameItem> getItems() {
        return items;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

}
