package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.ConfigBase;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.basekeys.TimerBase;
import fr.ph1lou.werewolfapi.enums.Camp;
import fr.ph1lou.werewolfapi.events.roles.seer.SeerEvent;
import fr.ph1lou.werewolfapi.role.interfaces.IPower;
import fr.ph1lou.werewolftestkit.Ecoute;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;

public class VoyanteTest {

    private static final String VOIR = "werewolf.roles.seer.command";

    @WereWolfTest
    public void elleVoitLeLoupUneFoisParJour(PartieTest partie) {
        partie.composition(RoleBase.SEER, 1)
                .composition(RoleBase.WEREWOLF, 1)
                .option(ConfigBase.SEER_EVERY_OTHER_DAY, false)
                .timer(TimerBase.DAY_DURATION, 15)
                .timer(TimerBase.POWER_DURATION, 60)
                .demarrer();

        JoueurTest voyante = partie.joueur(RoleBase.SEER);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        Ecoute<SeerEvent> visions = partie.ecouter(SeerEvent.class);

        partie.attendre("le pouvoir de la Voyante", 60, () -> ((IPower) voyante.joueurWW().getRole()).hasPower());
        partie.surServeur(() -> {
            // Dans le même tick : le jour ne peut pas changer entre les deux commandes.
            voyante.commande(VOIR, loup.nom());
            voyante.commande(VOIR, partie.joueur(RoleBase.VILLAGER).nom());
            return null;
        });

        SeerEvent vision = visions.attendre(5);
        PartieTest.verifier(vision.getTargetWW().equals(loup.joueurWW()), "La Voyante a vu quelqu'un d'autre");
        PartieTest.verifier(vision.getCamp().equals(Camp.WEREWOLF.getKey()), "Camp du loup : " + vision.getCamp());
        PartieTest.verifier(visions.recus().size() == 1, "La Voyante a utilisé son pouvoir deux fois le même jour");
    }
}
