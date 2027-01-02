package fr.ph1lou.werewolfapi.buildings;

import fr.ph1lou.werewolfapi.platform.GameWorld;
import fr.ph1lou.werewolfapi.platform.Position;

public interface IBuilding {

    BuildingType getType();

    GameWorld getWorld();

    int getBaseX();

    int getBaseY();

    int getBaseZ();

    Position getBannerPosition();
}
