package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.basekeys.TimerBase;
import fr.ph1lou.werewolfapi.enums.Camp;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.events.roles.renegade.RenegadeJoinCampEvent;
import fr.ph1lou.werewolfapi.events.roles.stud.StudLoverEvent;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import fr.ph1lou.werewolftestkit.Ecoute;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;

import java.util.List;

import static fr.ph1lou.werewolftestkit.PartieTest.verifier;

/**
 * Rôles qui changent de camp ou lient leur sort à un autre joueur.
 */
public class HybridesTest {

    @WereWolfTest
    public void chienLoup(PartieTest partie) {
        partie.composition(RoleBase.WOLF_DOG, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.WEREWOLF_LIST, 600).demarrer();
        JoueurTest chien = partie.joueur(RoleBase.WOLF_DOG);
        verifier(!chien.role(IRole::isWereWolf), "Il commence loup");
        verifier(chien.role(role -> role.isDisplayCamp(Camp.WEREWOLF.getKey())), "Il n'apparaît pas comme loup");
        chien.commande("werewolf.roles.wolf_dog.command");
        verifier(chien.role(IRole::isWereWolf), "Il n'a pas rejoint les loups");
        verifier(chien.role(role -> role.isDisplayCamp(Camp.VILLAGER.getKey())), "Il n'apparaît pas comme villageois");
    }

    @WereWolfTest
    public void enfantSauvage(PartieTest partie) {
        partie.composition(RoleBase.WILD_CHILD, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest enfant = partie.joueur(RoleBase.WILD_CHILD);
        JoueurTest modele = partie.joueur(RoleBase.VILLAGER);
        enfant.commande("werewolf.roles.wild_child.command", modele.nom());
        verifier(!enfant.role(IRole::isWereWolf), "Il est loup avant la mort de son modèle");
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), modele);
        partie.attendre("sa transformation", 5, () -> enfant.joueurWW().getRole().isWereWolf());
    }

    @WereWolfTest
    public void escroc(PartieTest partie) {
        partie.composition(RoleBase.SCAMMER, 1).composition(RoleBase.WEREWOLF, 1).composition(RoleBase.SEER, 1)
                .timer(TimerBase.SCAMMER_DELAY, 1).demarrer();
        JoueurTest escroc = partie.joueur(RoleBase.SCAMMER);
        JoueurTest cible = partie.joueur(RoleBase.SEER);
        cible.placerPresDe(escroc, 5);
        partie.attendre("le vol du rôle", 130, () -> escroc.joueurWW().getRole().isKey(RoleBase.SEER));
        verifier(cible.role(role -> role.isKey(RoleBase.VILLAGER)), "La victime garde son rôle");
    }

    @WereWolfTest
    public void imitateur(PartieTest partie) {
        partie.composition(RoleBase.IMITATOR, 1).composition(RoleBase.SEER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest imitateur = partie.joueur(RoleBase.IMITATOR);
        JoueurTest victime = partie.joueur(RoleBase.SEER);
        imitateur.attendreEffet(UniversalPotionEffectType.STRENGTH, true);
        partie.frapper(imitateur, victime);
        partie.attendre("l'imitation", 20, () -> imitateur.joueurWW().getRole().isKey(RoleBase.SEER));
        verifier(imitateur.role(IRole::isNeutral), "Il ne gagne plus seul");
        partie.attendreMort(victime);
    }

    @WereWolfTest
    public void renegat(PartieTest partie) {
        partie.composition(RoleBase.RENEGADE, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest renegat = partie.joueur(RoleBase.RENEGADE);
        Ecoute<RenegadeJoinCampEvent> ralliement = partie.ecouter(RenegadeJoinCampEvent.class);
        verifier(renegat.role(IRole::isNeutral), "Il a déjà un camp");
        partie.joueur(RoleBase.VILLAGER).placerPresDe(renegat, 5);
        Camp camp = ralliement.attendre(45).getCamp();
        partie.attendre("son nouveau camp", 5, () -> renegat.joueurWW().getRole().isCamp(camp));
    }

    @WereWolfTest
    public void romulusEtRemus(PartieTest partie) {
        partie.composition(RoleBase.ROMULUS_REMUS, 2).composition(RoleBase.WEREWOLF, 1).demarrer();
        List<JoueurTest> freres = partie.joueurs(RoleBase.ROMULUS_REMUS);
        JoueurTest mere = partie.joueur(RoleBase.WEREWOLF);
        partie.attendre("la révélation de la famille", 30, () -> freres.get(0).aPourCible(freres.get(1)) && freres.get(0).aPourCible(mere));
        verifier(freres.stream().allMatch(frere -> frere.role(IRole::isNeutral)), "Ils ont déjà un camp");
        partie.tuer(partie.joueur(RoleBase.VILLAGER), mere);
        partie.attendre("leur transformation", 5, () -> freres.stream().filter(frere -> frere.joueurWW().getRole().isWereWolf()).count() == 1);
        verifier(freres.stream().noneMatch(frere -> frere.role(IRole::isNeutral)), "Ils sont encore solitaires");
    }

    @WereWolfTest
    public void tombeur(PartieTest partie) {
        partie.composition(RoleBase.STUD, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest tombeur = partie.joueur(RoleBase.STUD);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        Ecoute<StudLoverEvent> couple = partie.ecouter(StudLoverEvent.class);
        partie.frapper(loup, tombeur);
        couple.attendre(10);
        partie.attendre("la survie du Tombeur", 10, tombeur::estEnVie);
        verifier(partie.surServeur(() -> loup.joueurWW().getLovers().stream()
                .anyMatch(c -> c.getLovers().contains(tombeur.joueurWW()))), "Le tueur n'est pas en couple avec lui");
    }

    @WereWolfTest
    public void voleur(PartieTest partie) {
        partie.composition(RoleBase.THIEF, 1).composition(RoleBase.SEER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest voleur = partie.joueur(RoleBase.THIEF);
        JoueurTest victime = partie.joueur(RoleBase.SEER);
        voleur.attendreEffet(UniversalPotionEffectType.RESISTANCE, true);
        partie.frapper(voleur, victime);
        partie.attendre("le vol du rôle", 20, () -> voleur.joueurWW().getRole().isKey(RoleBase.SEER));
        verifier(voleur.role(role -> role.isCamp(Camp.VILLAGER)), "Il n'a pas rejoint le camp volé");
        partie.attendreMort(victime);
    }
}
