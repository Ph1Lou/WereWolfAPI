package fr.ph1lou.werewolfapi.events.game.utils;

import fr.ph1lou.werewolfapi.platform.GameEvent;

public class WinConditionsCheckEvent extends GameEvent {

    private boolean win = false;
    private String victoryTeam = "";

    public boolean isWin() {
        return win;
    }

    public void setWin() {
        this.win = true;
    }

    public String getVictoryTeam() {
        return victoryTeam;
    }

    public void setVictoryTeam(String victoryTeam) {
        this.victoryTeam = victoryTeam;
    }
}
