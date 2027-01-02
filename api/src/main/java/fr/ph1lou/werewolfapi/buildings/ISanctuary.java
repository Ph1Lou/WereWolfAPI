package fr.ph1lou.werewolfapi.buildings;

import fr.ph1lou.werewolfapi.enums.BannerColor;
import fr.ph1lou.werewolfapi.platform.Position;

import java.util.UUID;

public interface ISanctuary extends IBuilding {

    BannerColor getColor();

    Position getCenter();

    boolean hasVisited(UUID player);

    void markVisited(UUID player);
}
