package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.IntValueBase;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.enums.Category;
import fr.ph1lou.werewolfapi.events.roles.infect_father_of_the_wolves.CorruptionCompleteEvent;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import fr.ph1lou.werewolftestkit.Ecoute;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;

import java.util.List;

public class InfectTest {

    private static final String INFECTER = "werewolf.roles.infect_father_of_the_wolves.command";

    @WereWolfTest(joueurs = 4)
    public void laVictimeInfecteeRejointLesLoups(PartieTest partie) {
        Ecoute<CorruptionCompleteEvent> corruption = partie.ecouter(CorruptionCompleteEvent.class);
        partie.composition(RoleBase.INFECT, 1)
                .valeur(IntValueBase.INFECT_CORRUPTION_TIME, 1)
                .valeur(IntValueBase.INFECT_CORRUPTION_DISTANCE, 1000)
                .demarrer();
        corruption.attendre(20);

        JoueurTest infect = partie.joueur(RoleBase.INFECT);
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        JoueurTest victime = villageois.get(0);

        partie.frapper(infect, victime);
        infect.commande(INFECTER, victime.uuid());
        PartieTest.verifier(victime.estEnVie(), "La victime n'a pas été ressuscitée");
        PartieTest.verifier(victime.role(IRole::isWereWolf), "La victime n'est pas devenue loup");

        partie.tuer(infect, villageois.get(1));
        partie.verifierPasDeVictoire();
        partie.tuer(infect, villageois.get(2));
        partie.attendreVictoire(Category.WEREWOLF.getKey());
    }

    @WereWolfTest(joueurs = 4)
    public void sansCorruptionPasDInfection(PartieTest partie) {
        partie.composition(RoleBase.INFECT, 1)
                .valeur(IntValueBase.INFECT_CORRUPTION_TIME, 500)
                .demarrer();

        JoueurTest infect = partie.joueur(RoleBase.INFECT);
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        partie.frapper(infect, victime);
        infect.commande(INFECTER, victime.uuid());

        partie.attendreMort(victime);
    }
}
