package fr.ph1lou.werewolfapi.buildings;

import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.platform.bukkit.BukkitAdapter;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import org.bukkit.Location;

import java.util.Map;

public interface IVoteOffice extends IBuilding {

    Location getUrnLocation();

    Location getChestLocation();

    int getBaseCapacity();

    int getCapacity();

    int getVotesCast();

    int getRemaining();

    boolean isFull();

    void reduceCapacity(int amount);

    boolean hasBlankVoted(IPlayerWW player);

    void recordVoteAgainst(IPlayerWW target);

    void recordBlank(IPlayerWW player);

    Map<IPlayerWW, Integer> getVotesAgainst();

    int getBlankVotes();

    void resetSession();

    default Position getUrnPosition() {
        return BukkitAdapter.position(this.getUrnLocation());
    }

    default Position getChestPosition() {
        return BukkitAdapter.position(this.getChestLocation());
    }
}
