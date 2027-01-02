package fr.ph1lou.werewolfapi.game;

import fr.ph1lou.werewolfapi.platform.GameItem;

import java.util.List;
import java.util.UUID;

public interface IStuffManager {

    List<? extends GameItem> getDeathLoot();

    List<? extends GameItem> getStartLoot();

    void clearDeathLoot();

    void clearStartLoot();

    void clearStuffRoles();

    void clearTempStuff();

    void addDeathLoot(GameItem i);

    void addStartLoot(GameItem i);

    List<? extends GameItem> getStuffRole(String key);

    void setStuffRole(String key, List<GameItem> items);

    GameItem[] recoverTempStuff(UUID player);

    void putTempStuff(UUID player, GameItem[] items);

    boolean isInTempStuff(UUID uuid);
}
