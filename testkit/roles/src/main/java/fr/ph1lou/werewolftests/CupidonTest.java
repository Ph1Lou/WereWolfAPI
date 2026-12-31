package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.LoverBase;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.basekeys.TimerBase;
import fr.ph1lou.werewolfapi.events.lovers.RevealLoversEvent;
import fr.ph1lou.werewolftestkit.Ecoute;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;

import java.util.List;

public class CupidonTest {

    private static final String COUPLE = "werewolf.roles.cupid.command";

    private void demarrer(PartieTest partie) {
        partie.composition(RoleBase.CUPID, 1)
                .composition(RoleBase.WEREWOLF, 1)
                .timer(TimerBase.LOVER_DURATION, 15)
                .demarrer();
    }

    private void unir(PartieTest partie, JoueurTest premier, JoueurTest second) {
        Ecoute<RevealLoversEvent> annonce = partie.ecouter(RevealLoversEvent.class);
        partie.joueur(RoleBase.CUPID).commande(COUPLE, premier.nom(), second.nom());
        annonce.attendre(40);
        PartieTest.verifier(partie.surServeur(() -> premier.joueurWW().getLovers().stream()
                        .anyMatch(couple -> couple.getLovers().contains(second.joueurWW()))),
                "Cupidon n'a pas uni les deux joueurs choisis");
    }

    @WereWolfTest
    public void lesAmoureuxMeurentEnsemble(PartieTest partie) {
        this.demarrer(partie);
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        this.unir(partie, villageois.get(0), villageois.get(1));

        partie.tuer(partie.joueur(RoleBase.WEREWOLF), villageois.get(0));

        partie.attendreMort(villageois.get(1));
        PartieTest.verifier(villageois.get(2).estEnVie(), "Un joueur hors du couple est mort");
    }

    @WereWolfTest
    public void unCoupleMixteGagneAvecCupidon(PartieTest partie) {
        this.demarrer(partie);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        this.unir(partie, loup, villageois.get(0));

        partie.tuer(loup, villageois.get(1));
        partie.verifierPasDeVictoire();
        partie.tuer(loup, villageois.get(2));

        partie.attendreVictoire(LoverBase.LOVER);
    }
}
