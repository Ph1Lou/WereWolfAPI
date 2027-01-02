package fr.ph1lou.werewolfapi.events.lovers;

import fr.ph1lou.werewolfapi.lovers.ILover;
import fr.ph1lou.werewolfapi.platform.GameEvent;

import java.util.List;

public class RevealLoversEvent extends GameEvent {

    private final List<ILover> lovers;

    public RevealLoversEvent(List<ILover> lovers) {
        this.lovers = lovers;
    }

    public List<? extends ILover> getLovers() {
        return lovers;
    }
}

