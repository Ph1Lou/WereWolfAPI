package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.events.game.life_cycle.ThirdDeathEvent;
import fr.ph1lou.werewolftestkit.Ecoute;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;

import java.util.List;

public class SorciereTest {

    private static final String SAUVER = "werewolf.roles.witch.command_life";

    @WereWolfTest
    public void elleSauveUnSeulJoueur(PartieTest partie) {
        partie.composition(RoleBase.WITCH, 1).composition(RoleBase.WEREWOLF, 1).demarrer();

        JoueurTest sorciere = partie.joueur(RoleBase.WITCH);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<ThirdDeathEvent> sursis = partie.ecouter(ThirdDeathEvent.class);

        JoueurTest premier = villageois.get(0);
        partie.frapper(loup, premier);
        sursis.attendre(20, event -> event.getPlayerWW().equals(premier.joueurWW()));
        sorciere.commande(SAUVER, premier.uuid());
        PartieTest.verifier(premier.estEnVie(), "La Sorcière n'a pas sauvé la première victime");

        JoueurTest second = villageois.get(1);
        partie.frapper(loup, second);
        sursis.attendre(20, event -> event.getPlayerWW().equals(second.joueurWW()));
        sorciere.commande(SAUVER, second.uuid());
        partie.attendreMort(second);
        PartieTest.verifier(premier.estEnVie(), "Le joueur sauvé est finalement mort");
    }

    @WereWolfTest
    public void elleSeRessusciteUneSeuleFois(PartieTest partie) {
        partie.composition(RoleBase.WITCH, 1).composition(RoleBase.WEREWOLF, 1).demarrer();

        JoueurTest sorciere = partie.joueur(RoleBase.WITCH);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);

        partie.frapper(loup, sorciere);
        partie.attendre("la résurrection de la Sorcière", 30, sorciere::estEnVie);

        partie.tuer(loup, sorciere);
    }
}
