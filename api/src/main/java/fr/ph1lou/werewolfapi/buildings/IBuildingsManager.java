package fr.ph1lou.werewolfapi.buildings;

import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.vote.IUrnVoteManager;

import java.util.List;

public interface IBuildingsManager {

    List<? extends IVoteOffice> getVoteOffices();

    List<? extends ICouncilChamber> getCouncilChambers();

    List<? extends ISanctuary> getSanctuaries();

    IUrnVoteManager getUrnVoteManager();

    IVoteOffice getVoteOffice(Position position);

    boolean isDisabled(IBuilding office);

    boolean isProtected(Position position);

    void revealBuildings();
}
