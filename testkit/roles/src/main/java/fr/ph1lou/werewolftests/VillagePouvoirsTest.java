package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.IntValueBase;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.basekeys.TimerBase;
import fr.ph1lou.werewolfapi.enums.Aura;
import fr.ph1lou.werewolfapi.enums.Camp;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.events.buildings.UrnVoteCastEvent;
import fr.ph1lou.werewolfapi.events.game.life_cycle.AnnouncementDeathEvent;
import fr.ph1lou.werewolfapi.events.game.life_cycle.ThirdDeathEvent;
import fr.ph1lou.werewolfapi.events.roles.auramancer.AuramancerChangeAuraEvent;
import fr.ph1lou.werewolfapi.events.roles.avocat.AvocatDefenseEndEvent;
import fr.ph1lou.werewolfapi.events.roles.benefactor.BenefactorGiveHeartEvent;
import fr.ph1lou.werewolfapi.events.roles.bonesetter.BonesetterHealEvent;
import fr.ph1lou.werewolfapi.events.roles.comedian.UseMaskEvent;
import fr.ph1lou.werewolfapi.events.roles.hunter.HunterShotEvent;
import fr.ph1lou.werewolfapi.events.roles.illusionist.IllusionistAddPlayerOnWerewolfListEvent;
import fr.ph1lou.werewolfapi.events.roles.poacher.PoacherRecoverFurEvent;
import fr.ph1lou.werewolfapi.events.roles.servitor.ServitorMasterChosenEvent;
import fr.ph1lou.werewolfapi.events.roles.twin.AutoTwinEvent;
import fr.ph1lou.werewolfapi.events.roles.twin.TwinRevealEvent;
import fr.ph1lou.werewolfapi.events.roles.witch.WitchCurseEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.player.impl.AuraModifier;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import fr.ph1lou.werewolftestkit.Ecoute;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.List;

import static fr.ph1lou.werewolftestkit.PartieTest.verifier;

/**
 * Rôles du Village qui se battent, protègent ou survivent.
 */
public class VillagePouvoirsTest {

    private static final long GRAINE_ROLE_VISIBLE = 174433; // premiers tirages sous 0,1 : l'Honneur ne cache pas le rôle

    @WereWolfTest
    public void ancien(PartieTest partie) {
        partie.composition(RoleBase.ELDER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest ancien = partie.joueur(RoleBase.ELDER);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);

        ancien.attendreEffet(UniversalPotionEffectType.RESISTANCE, true);
        partie.frapper(loup, ancien);
        partie.attendre("la résurrection de l'Ancien", 20, ancien::estEnVie);
        partie.tuer(loup, ancien);
    }

    @WereWolfTest
    public void ancienTueParUnVillageois(PartieTest partie) {
        partie.composition(RoleBase.ELDER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest coupable = partie.joueur(RoleBase.VILLAGER);
        partie.tuer(coupable, partie.joueur(RoleBase.ELDER));
        verifier(!coupable.role(IRole::isAbilityEnabled), "Le villageois garde ses pouvoirs");
    }

    @WereWolfTest
    public void auramancien(PartieTest partie) {
        partie.composition(RoleBase.AURAMANCER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest auramancien = partie.joueur(RoleBase.AURAMANCER);
        Ecoute<AuramancerChangeAuraEvent> changement = partie.ecouter(AuramancerChangeAuraEvent.class);

        verifier(auramancien.role(role -> role.isCamp(Camp.VILLAGER)), "Il ne commence pas au Village");
        partie.surServeur(() -> {
            auramancien.joueurWW().getRole().addAuraModifier(new AuraModifier("test", Aura.DARK, 1, false));
            return null;
        });
        changement.attendre(5);
        verifier(auramancien.role(IRole::isNeutral), "Une aura obscure ne le rend pas solitaire");
    }

    @WereWolfTest
    public void avocat(PartieTest partie) {
        partie.composition(RoleBase.AVOCAT, 1).composition(RoleBase.WEREWOLF, 1).valeur(IntValueBase.AVOCAT_DEFENSE_DURATION, 5).demarrer();
        JoueurTest avocat = partie.joueur(RoleBase.AVOCAT);
        JoueurTest client = partie.joueur(RoleBase.VILLAGER);
        Ecoute<AvocatDefenseEndEvent> fin = partie.ecouter(AvocatDefenseEndEvent.class);

        avocat.commande("werewolf.roles.avocat.command", client.nom());
        partie.surServeur(() -> {
            client.joueurWW().modifyHonor(-1);
            verifier(client.joueurWW().getHonor() == 0, "L'Honneur du client a baissé");
            client.joueurWW().modifyHonor(1);
            verifier(client.joueurWW().getHonor() == 1, "L'Honneur du client ne peut plus monter");
            return null;
        });
        verifier(fin.attendre(15).getHonorAmount() == 1, "Baisse évitée : " + fin.recus().get(0).getHonorAmount());
    }

    @WereWolfTest
    public void bienfaiteur(PartieTest partie) {
        partie.composition(RoleBase.BENEFACTOR, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        JoueurTest bienfaiteur = partie.joueur(RoleBase.BENEFACTOR);
        Ecoute<BenefactorGiveHeartEvent> dons = partie.ecouter(BenefactorGiveHeartEvent.class);

        bienfaiteur.commande("werewolf.roles.benefactor.command", villageois.get(0).nom());
        dons.attendre(5);
        bienfaiteur.commande("werewolf.roles.benefactor.command", villageois.get(1).nom());
        partie.laisserPasser(1);
        verifier(dons.recus().size() == 1, "Deux dons sans attendre 5 minutes");
    }

    @WereWolfTest
    public void braconnier(PartieTest partie) {
        partie.composition(RoleBase.POACHER, 1).composition(RoleBase.WEREWOLF, 2)
                .fixerHasard(AnnouncementDeathEvent.class, GRAINE_ROLE_VISIBLE).demarrer();
        JoueurTest braconnier = partie.joueur(RoleBase.POACHER);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        braconnier.placerPresDe(loup, 4);
        Ecoute<PoacherRecoverFurEvent> fourrure = partie.ecouter(PoacherRecoverFurEvent.class);

        verifier(braconnier.role(role -> role.isDisplayCamp(Camp.VILLAGER.getKey())), "Il apparaît déjà comme loup");
        partie.tuer(partie.joueur(RoleBase.VILLAGER), loup);
        fourrure.attendre(30);
        partie.attendre("l'apparence de loup", 5, () -> braconnier.joueurWW().getRole().isDisplayCamp(Camp.WEREWOLF.getKey()));
        verifier(braconnier.role(IRole::getAura) == Aura.DARK, "Son aura n'est pas obscure");
    }

    @WereWolfTest
    public void chasseur(PartieTest partie) {
        partie.composition(RoleBase.HUNTER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest chasseur = partie.joueur(RoleBase.HUNTER);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<HunterShotEvent> tirs = partie.ecouter(HunterShotEvent.class);

        partie.tuer(loup, chasseur);
        partie.attendre("le droit de tirer", 5, chasseur::aUnPouvoir);
        chasseur.commande("werewolf.roles.hunter.command", loup.nom());
        verifier(tirs.recus().isEmpty(), "Le Chasseur a tiré sur son tueur");
        double avant = cible.vie();
        chasseur.commande("werewolf.roles.hunter.command", cible.nom());
        tirs.attendre(5);
        verifier(cible.vie() == avant - 12, "Vie de la cible : " + cible.vie() + " au lieu de " + (avant - 12));
    }

    @WereWolfTest
    public void comedien(PartieTest partie) {
        partie.composition(RoleBase.COMEDIAN, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest comedien = partie.joueur(RoleBase.COMEDIAN);
        Ecoute<UseMaskEvent> masques = partie.ecouter(UseMaskEvent.class);

        partie.jour(3);
        comedien.commande("werewolf.roles.comedian.command", "1");
        masques.attendre(5);
        comedien.attendreEffet(UniversalPotionEffectType.RESISTANCE, true);
        partie.jour(4);
        comedien.attendreEffet(UniversalPotionEffectType.RESISTANCE, false);
        comedien.commande("werewolf.roles.comedian.command", "1");
        partie.laisserPasser(1);
        verifier(masques.recus().size() == 1, "Il remet un masque déjà porté");
    }

    @WereWolfTest
    public void corbeau(PartieTest partie) {
        partie.composition(RoleBase.RAVEN, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest corbeau = partie.joueur(RoleBase.RAVEN);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        partie.declencher(new UrnVoteCastEvent(corbeau.joueurWW(), cible.joueurWW(), false, 1, null));
        cible.attendreEffet(UniversalPotionEffectType.WEAKNESS, true);
    }

    @WereWolfTest
    public void ermite(PartieTest partie) {
        partie.composition(RoleBase.HERMIT, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest ermite = partie.joueur(RoleBase.HERMIT);
        Ecoute<AnnouncementDeathEvent> annonces = partie.ecouter(AnnouncementDeathEvent.class);

        partie.jour(3);
        ermite.attendreDemiVitesse(true);
        ermite.attendreEffet(UniversalPotionEffectType.STRENGTH, true);
        partie.nuit(3);
        ermite.attendreEffet(UniversalPotionEffectType.STRENGTH, false);
        ermite.attendreEffet(UniversalPotionEffectType.RESISTANCE, true);
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), ermite);
        verifier(annonces.recus().stream().allMatch(AnnouncementDeathEvent::isCancelled), "La mort de l'Ermite est annoncée");
    }

    @WereWolfTest
    public void frereSiamois(PartieTest partie) {
        partie.composition(RoleBase.SIAMESE_TWIN, 2).composition(RoleBase.WEREWOLF, 1).demarrer();
        List<JoueurTest> freres = partie.joueurs(RoleBase.SIAMESE_TWIN);
        freres.get(0).attendreVieMax(24);
        freres.get(0).fixerVie(24);
        freres.get(1).fixerVie(24);
        partie.joueur(RoleBase.WEREWOLF).blesser(freres.get(0), 8);
        partie.attendre("le partage des dégâts", 5, () -> freres.get(1).vie() < 24 && freres.get(1).vie() == freres.get(0).vie());
    }

    @WereWolfTest
    public void garde(PartieTest partie) {
        partie.composition(RoleBase.GUARD, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest garde = partie.joueur(RoleBase.GUARD);
        JoueurTest protege = partie.joueur(RoleBase.VILLAGER);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);

        partie.jour(3);
        garde.commande("werewolf.roles.guard.command", protege.nom());
        partie.frapper(loup, protege);
        partie.attendre("le sauvetage du protégé", 20, protege::estEnVie);
        garde.attendreEffet(UniversalPotionEffectType.RESISTANCE, true);
        partie.tuer(loup, protege);
    }

    @WereWolfTest
    public void idiotDuVillage(PartieTest partie) {
        partie.composition(RoleBase.VILLAGE_IDIOT, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest idiot = partie.joueur(RoleBase.VILLAGE_IDIOT);
        JoueurTest villageois = partie.joueur(RoleBase.VILLAGER);

        partie.frapper(villageois, idiot);
        partie.attendre("la survie de l'Idiot", 20, idiot::estEnVie);
        idiot.attendreVieMax(16);
        partie.tuer(villageois, idiot);
    }

    @WereWolfTest
    public void idiotDuVillageFaceAuxLoups(PartieTest partie) {
        partie.composition(RoleBase.VILLAGE_IDIOT, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), partie.joueur(RoleBase.VILLAGE_IDIOT));
    }

    @WereWolfTest
    public void illusionniste(PartieTest partie) {
        partie.composition(RoleBase.ILLUSIONIST, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<IllusionistAddPlayerOnWerewolfListEvent> ajout = partie.ecouter(IllusionistAddPlayerOnWerewolfListEvent.class);

        partie.joueur(RoleBase.ILLUSIONIST).commande("werewolf.roles.illusionist.command");
        partie.tuer(loup, villageois.get(0));
        IPlayerWW faux = ajout.attendre(5).getTargetWW();
        JoueurTest fauxLoup = partie.joueurs().stream().filter(j -> j.joueurWW().equals(faux)).findFirst().get();
        verifier(!fauxLoup.role(IRole::isWereWolf), "Le joueur ajouté est un vrai loup");
        verifier(partie.voitCommeLoup(loup, fauxLoup), "Le loup ne voit pas le faux loup dans sa liste");
    }

    @WereWolfTest
    public void interprete(PartieTest partie) {
        partie.composition(RoleBase.INTERPRETER, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.DAY_DURATION, 5).demarrer();
        JoueurTest interprete = partie.joueur(RoleBase.INTERPRETER);
        interprete.attendreMessage("werewolf.roles.interpreter.click", 40);
    }

    @WereWolfTest
    public void jumeaux(PartieTest partie) {
        partie.composition(RoleBase.TWIN, 2).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.TWIN_DURATION, 1).demarrer();
        List<JoueurTest> jumeaux = partie.joueurs(RoleBase.TWIN);
        Ecoute<TwinRevealEvent> rencontre = partie.ecouter(TwinRevealEvent.class);
        partie.declencher(new AutoTwinEvent());
        rencontre.attendre(5);
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), jumeaux.get(0));
        jumeaux.get(1).attendreDemiVitesse(true);
        Ecoute<EntityDamageByEntityEvent> coups = partie.ecouter(EntityDamageByEntityEvent.class);
        jumeaux.get(1).blesser(partie.joueur(RoleBase.VILLAGER), 1);
        verifier(coups.attendre(5).getDamage() > 1, "Ses coups ne sont pas plus forts : " + coups.recus().get(0).getDamage());
    }

    @WereWolfTest
    public void lapin(PartieTest partie) {
        partie.composition(RoleBase.RABBIT, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest lapin = partie.joueur(RoleBase.RABBIT);
        partie.nuit(3);
        lapin.attendreEffet(UniversalPotionEffectType.WEAKNESS, true);
        partie.jour(4);
        lapin.attendreEffet(UniversalPotionEffectType.WEAKNESS, false);
    }

    @WereWolfTest
    public void petiteFille(PartieTest partie) {
        partie.composition(RoleBase.LITTLE_GIRL, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest petiteFille = partie.joueur(RoleBase.LITTLE_GIRL);
        partie.jour(3);
        petiteFille.retirerArmure();
        verifier(!petiteFille.aEffet(UniversalPotionEffectType.INVISIBILITY), "Elle est invisible en plein jour");
        partie.nuit(3);
        petiteFille.retirerArmure();
        petiteFille.attendreEffet(UniversalPotionEffectType.INVISIBILITY, true);
        partie.jour(4);
        petiteFille.attendreEffet(UniversalPotionEffectType.INVISIBILITY, false);
    }

    @WereWolfTest
    public void rebouteux(PartieTest partie) {
        partie.composition(RoleBase.BONESETTER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<BonesetterHealEvent> soin = partie.ecouter(BonesetterHealEvent.class);
        partie.joueur(RoleBase.BONESETTER).commande("werewolf.roles.bonesetter.command", cible.nom());
        cible.fixerVie(9);
        partie.joueur(RoleBase.WEREWOLF).blesser(cible, 2);
        soin.attendre(5);
        cible.attendreEffet(UniversalPotionEffectType.REGENERATION, true);
    }

    @WereWolfTest
    public void salvateur(PartieTest partie) {
        partie.composition(RoleBase.PROTECTOR, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest salvateur = partie.joueur(RoleBase.PROTECTOR);
        JoueurTest protege = partie.joueur(RoleBase.VILLAGER);
        partie.jour(3);
        salvateur.commande("werewolf.roles.protector.command", protege.nom());
        protege.attendreEffet(UniversalPotionEffectType.RESISTANCE, true);
        verifier(protege.role(IRole::getAura) == Aura.LIGHT, "L'aura du protégé n'est pas lumineuse");
        partie.jour(5);
        protege.attendreEffet(UniversalPotionEffectType.RESISTANCE, false);
    }

    @WereWolfTest
    public void servanteDevouee(PartieTest partie) {
        partie.composition(RoleBase.DEVOTED_SERVANT, 1).composition(RoleBase.SEER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest servante = partie.joueur(RoleBase.DEVOTED_SERVANT);
        JoueurTest voyante = partie.joueur(RoleBase.SEER);
        partie.frapper(partie.joueur(RoleBase.WEREWOLF), voyante);
        partie.laisserPasser(2);
        servante.commande("werewolf.roles.devoted_servant.command", voyante.uuid());
        partie.attendre("la reprise du rôle", 25, () -> servante.joueurWW().getRole().isKey(RoleBase.SEER));
    }

    @WereWolfTest
    public void serviteur(PartieTest partie) {
        partie.composition(RoleBase.SERVITOR, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest serviteur = partie.joueur(RoleBase.SERVITOR);
        Ecoute<ServitorMasterChosenEvent> choix = partie.ecouter(ServitorMasterChosenEvent.class);
        partie.jour(3);
        IPlayerWW maitreWW = choix.attendre(5).getTargetWW();
        JoueurTest maitre = partie.joueurs().stream().filter(j -> j.joueurWW().equals(maitreWW)).findFirst().get();
        serviteur.placerPresDe(maitre, 5);
        serviteur.attendreEffet(UniversalPotionEffectType.STRENGTH, true);
        partie.frapper(maitre, serviteur);
        partie.attendre("la résurrection du Serviteur", 20, serviteur::estEnVie);
        serviteur.placerPresDe(maitre, 5);
        serviteur.attendreEffet(UniversalPotionEffectType.WEAKNESS, true);
    }

    @WereWolfTest
    public void sorciereMaudit(PartieTest partie) {
        partie.composition(RoleBase.WITCH, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest sorciere = partie.joueur(RoleBase.WITCH);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        Ecoute<ThirdDeathEvent> sursis = partie.ecouter(ThirdDeathEvent.class);
        Ecoute<WitchCurseEvent> malediction = partie.ecouter(WitchCurseEvent.class);
        partie.frapper(loup, victime);
        sursis.attendre(20);
        sorciere.commande("werewolf.roles.witch.command_death", victime.uuid());
        malediction.attendre(5);
        partie.attendreMort(victime);
    }

    @WereWolfTest
    public void trublion(PartieTest partie) {
        partie.composition(RoleBase.TROUBLEMAKER, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.WEREWOLF_LIST, 600).demarrer();
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        JoueurTest villageois = partie.joueur(RoleBase.VILLAGER);
        partie.joueur(RoleBase.TROUBLEMAKER).commande("werewolf.roles.troublemaker.command", loup.nom(), villageois.nom());
        verifier(villageois.role(role -> role.isKey(RoleBase.WEREWOLF)), "Les rôles n'ont pas été échangés");
        verifier(loup.role(role -> role.isKey(RoleBase.VILLAGER)), "Les rôles n'ont pas été échangés");
    }

    @WereWolfTest
    public void simpleVillageois(PartieTest partie) {
        partie.composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest villageois = partie.joueur(RoleBase.VILLAGER);
        verifier(villageois.role(role -> role.isCamp(Camp.VILLAGER)), "Il n'est pas du Village");
        partie.nuit(3);
        for (UniversalPotionEffectType effet : new UniversalPotionEffectType[]{UniversalPotionEffectType.STRENGTH,
                UniversalPotionEffectType.SPEED, UniversalPotionEffectType.RESISTANCE}) {
            verifier(!villageois.aEffet(effet), "Il a l'effet " + effet);
        }
    }
}
