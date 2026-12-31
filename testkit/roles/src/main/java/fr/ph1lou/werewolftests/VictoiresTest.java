package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.enums.Category;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;

public class VictoiresTest {

    @WereWolfTest(joueurs = 3)
    public void leVillageGagneQuandLeLoupMeurt(PartieTest partie) {
        partie.composition(RoleBase.WEREWOLF, 1).demarrer();

        partie.verifierPasDeVictoire();
        partie.tuer(partie.joueur(RoleBase.VILLAGER), partie.joueur(RoleBase.WEREWOLF));

        partie.attendreVictoire(Category.VILLAGER.getKey());
    }

    @WereWolfTest(joueurs = 3)
    public void lesLoupsGagnentQuandLeVillageEstMort(PartieTest partie) {
        partie.composition(RoleBase.WEREWOLF, 1).demarrer();

        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        for (JoueurTest villageois : partie.joueurs(RoleBase.VILLAGER)) {
            partie.verifierPasDeVictoire();
            partie.tuer(loup, villageois);
        }

        partie.attendreVictoire(Category.WEREWOLF.getKey());
    }
}
