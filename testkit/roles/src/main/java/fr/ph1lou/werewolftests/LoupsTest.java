package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.ConfigBase;
import fr.ph1lou.werewolfapi.basekeys.IntValueBase;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.basekeys.TimerBase;
import fr.ph1lou.werewolfapi.enums.Aura;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.events.game.life_cycle.AnnouncementDeathEvent;
import fr.ph1lou.werewolfapi.events.game.life_cycle.SecondDeathEvent;
import fr.ph1lou.werewolfapi.events.roles.alerter_werewolf.AlerterEvent;
import fr.ph1lou.werewolfapi.events.roles.bloodthirsty_werewolf.BloodthirstyWerewolfHuntDownEvent;
import fr.ph1lou.werewolfapi.events.roles.counterfeiter_werewolf.CounterfeiterFalsifyEvent;
import fr.ph1lou.werewolfapi.events.roles.disloyal_werewolf.DisloyalHarmEvent;
import fr.ph1lou.werewolfapi.events.roles.falsifier_werewolf.NewDisplayRole;
import fr.ph1lou.werewolfapi.events.roles.mystical_werewolf.MysticalWerewolfRevelationEvent;
import fr.ph1lou.werewolfapi.events.roles.silencer_werewolf.SilencerMuzzleEvent;
import fr.ph1lou.werewolfapi.events.roles.tenebrous_werewolf.TenebrousEvent;
import fr.ph1lou.werewolfapi.events.werewolf.WereWolfHowlingEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import fr.ph1lou.werewolftestkit.Ecoute;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;
import org.bukkit.Location;

import java.util.List;

import static fr.ph1lou.werewolftestkit.PartieTest.verifier;

/**
 * Rôles du camp des Loups-Garous.
 */
public class LoupsTest {

    @WereWolfTest
    public void loupGarou(PartieTest partie) {
        partie.composition(RoleBase.WEREWOLF, 2).demarrer();
        List<JoueurTest> loups = partie.joueurs(RoleBase.WEREWOLF);
        partie.jour(3);
        loups.get(0).attendreEffet(UniversalPotionEffectType.STRENGTH, false);
        partie.nuit(3);
        loups.get(0).attendreEffet(UniversalPotionEffectType.STRENGTH, true);
        verifier(partie.voitCommeLoup(loups.get(0), loups.get(1)), "Les loups ne se connaissent pas");
        verifier(!partie.voitCommeLoup(loups.get(0), partie.joueur(RoleBase.VILLAGER)), "Un villageois est dans la liste");
    }

    @WereWolfTest
    public void alerteur(PartieTest partie) {
        partie.composition(RoleBase.ALERTER_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1)
                .valeur(IntValueBase.ALERTER_PROXIMITY_REQUIRED, 3).demarrer();
        JoueurTest alerteur = partie.joueur(RoleBase.ALERTER_WEREWOLF);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<AlerterEvent> alerte = partie.ecouter(AlerterEvent.class);
        partie.jour(3);
        alerteur.commande("werewolf.roles.alerter_werewolf.command", cible.nom());
        cible.placerPresDe(alerteur, 5);
        alerte.attendre(15);
    }

    @WereWolfTest
    public void alpha(PartieTest partie) {
        partie.composition(RoleBase.ALPHA_WEREWOLF, 1).demarrer();
        JoueurTest alpha = partie.joueur(RoleBase.ALPHA_WEREWOLF);
        partie.nuit(3);
        alpha.attendreEffet(UniversalPotionEffectType.ABSORPTION, true);
    }

    @WereWolfTest
    public void amnesique(PartieTest partie) {
        partie.composition(RoleBase.AMNESIAC_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest amnesique = partie.joueur(RoleBase.AMNESIAC_WEREWOLF);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        partie.laisserPasser(8);
        verifier(!partie.voitCommeLoup(amnesique, loup), "Il connaît un loup qu'il n'a pas croisé");
        verifier(!partie.voitCommeLoup(loup, amnesique), "Les loups le connaissent déjà");
        loup.placerPresDe(amnesique, 5);
        partie.attendre("la découverte du loup", 10, () -> partie.voitCommeLoup(amnesique, loup));
    }

    @WereWolfTest
    public void craintif(PartieTest partie) {
        partie.composition(RoleBase.FEARFUL_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest craintif = partie.joueur(RoleBase.FEARFUL_WEREWOLF);
        Ecoute<AnnouncementDeathEvent> annonces = partie.ecouter(AnnouncementDeathEvent.class);
        partie.jour(3);
        craintif.attendreEffet(UniversalPotionEffectType.SPEED, true);
        craintif.attendreEffet(UniversalPotionEffectType.RESISTANCE, true);
        partie.nuit(3);
        craintif.attendreEffet(UniversalPotionEffectType.STRENGTH, true);
        partie.tuer(partie.joueur(RoleBase.VILLAGER), craintif);
        verifier(annonces.recus().stream().allMatch(AnnouncementDeathEvent::isCancelled), "La mort du Craintif est annoncée");
    }

    @WereWolfTest
    public void deloyal(PartieTest partie) {
        partie.composition(RoleBase.DISLOYAL_WEREWOLF, 1).demarrer();
        JoueurTest deloyal = partie.joueur(RoleBase.DISLOYAL_WEREWOLF);
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        villageois.get(0).placerPresDe(deloyal, 10);
        Ecoute<DisloyalHarmEvent> nuisance = partie.ecouter(DisloyalHarmEvent.class);
        for (int i = 0; i < 3; i++) {
            deloyal.commande("werewolf.roles.disloyal_werewolf.nuire_command");
        }
        verifier(nuisance.recus().size() == 2, "Utilisations : " + nuisance.recus().size() + " au lieu de 2");
        verifier(villageois.get(0).joueurWW().getHonor() == -2, "Honneur de la cible : " + villageois.get(0).joueurWW().getHonor());
        verifier(villageois.get(1).joueurWW().getHonor() == 0, "Un joueur éloigné a perdu de l'Honneur");
    }

    @WereWolfTest
    public void faussaire(PartieTest partie) {
        partie.composition(RoleBase.COUNTERFEITER_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest faussaire = partie.joueur(RoleBase.COUNTERFEITER_WEREWOLF);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<CounterfeiterFalsifyEvent> facade = partie.ecouter(CounterfeiterFalsifyEvent.class);
        Ecoute<AnnouncementDeathEvent> annonces = partie.ecouter(AnnouncementDeathEvent.class);
        partie.jour(3);
        faussaire.commande("werewolf.roles.counterfeiter_werewolf.falsify_command", cible.nom());
        String faux = facade.attendre(5).getFacadeRole();
        verifier(cible.role(IRole::getDisplayRole).equals(faux), "La cible n'a pas le faux rôle");
        verifier(cible.role(IRole::getAura) == Aura.DARK, "L'aura du villageois n'est pas obscurcie");
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), cible);
        verifier(annonces.attendre(5).getRole().equals(faux), "Rôle annoncé : " + annonces.recus().get(0).getRole());
        faussaire.attendreVieMax(16);
    }

    @WereWolfTest
    public void feutre(PartieTest partie) {
        partie.composition(RoleBase.FALSIFIER_WEREWOLF, 1).composition(RoleBase.SEER, 1).composition(RoleBase.HUNTER, 1)
                .timer(TimerBase.DAY_DURATION, 60).demarrer();
        JoueurTest feutre = partie.joueur(RoleBase.FALSIFIER_WEREWOLF);
        Ecoute<NewDisplayRole> apparence = partie.ecouter(NewDisplayRole.class);
        verifier(feutre.role(role -> role.getDisplayRole().equals(RoleBase.VILLAGER)), "Il n'apparaît pas Simple Villageois au départ");
        partie.nuit(3);
        feutre.attendreMessage("werewolf.roles.falsifier_werewolf.choose", 10);
        partie.jour(4);
        String role = apparence.attendre(5).getNewDisplayRole();
        verifier(feutre.role(IRole::getDisplayRole).equals(role), "Son apparence n'a pas changé");
        verifier(feutre.role(IRole::isWereWolf), "Il n'est plus loup");
    }

    @WereWolfTest
    public void grandMechantLoup(PartieTest partie) {
        partie.composition(RoleBase.BIG_BAD_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest grandMechant = partie.joueur(RoleBase.BIG_BAD_WEREWOLF);
        partie.jour(3);
        grandMechant.attendreEffet(UniversalPotionEffectType.STRENGTH, true);
        partie.tuer(partie.joueur(RoleBase.VILLAGER), partie.joueur(RoleBase.WEREWOLF));
        grandMechant.attendreEffet(UniversalPotionEffectType.STRENGTH, false);
        partie.jour(4);
        verifier(!grandMechant.aEffet(UniversalPotionEffectType.STRENGTH), "Il retrouve sa Force trop tôt");
        partie.jour(5);
        grandMechant.attendreEffet(UniversalPotionEffectType.STRENGTH, true);
    }

    @WereWolfTest
    public void grimeur(PartieTest partie) {
        partie.composition(RoleBase.GRIMY_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest grimeur = partie.joueur(RoleBase.GRIMY_WEREWOLF);
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        Ecoute<SecondDeathEvent> agonie = partie.ecouter(SecondDeathEvent.class);
        Ecoute<AnnouncementDeathEvent> annonces = partie.ecouter(AnnouncementDeathEvent.class);
        partie.frapper(grimeur, victime);
        agonie.attendre(10);
        grimeur.commande("werewolf.roles.grimy_werewolf.command", victime.uuid());
        partie.attendreMort(victime);
        verifier(annonces.attendre(5).getRole().equals(RoleBase.WEREWOLF), "Rôle annoncé : " + annonces.recus().get(0).getRole());
    }

    @WereWolfTest
    public void hurleur(PartieTest partie) {
        partie.composition(RoleBase.HOWLING_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1)
                .option(ConfigBase.WEREWOLF_HOWLING, false).demarrer();
        JoueurTest hurleur = partie.joueur(RoleBase.HOWLING_WEREWOLF);
        Ecoute<WereWolfHowlingEvent> hurlements = partie.ecouter(WereWolfHowlingEvent.class);
        for (int i = 0; i < 4; i++) {
            hurleur.commande("werewolf.configurations.werewolf_howling.command");
        }
        // Un événement par autre joueur en vie, pour chaque hurlement.
        verifier(hurlements.recus().size() == 3 * 4, "Hurlements : " + hurlements.recus().size() / 4 + " au lieu de 3");
        partie.declencher(new WereWolfHowlingEvent(partie.joueur(RoleBase.WEREWOLF).joueurWW(), hurleur.joueurWW(),
                hurleur.joueurWW().getLocation()));
        hurleur.attendreEffet(UniversalPotionEffectType.REGENERATION, true);
    }

    @WereWolfTest
    public void mesquin(PartieTest partie) {
        partie.composition(RoleBase.MESQUIN_WEREWOLF, 1).demarrer();
        JoueurTest mesquin = partie.joueur(RoleBase.MESQUIN_WEREWOLF);
        int truquees = partie.surServeur(() -> {
            IRole role = mesquin.joueurWW().getRole();
            int total = 0;
            for (int x = 0; x < 5; x++) {
                Location urne = new Location(partie.jeu().getMapManager().getWorld(), x, 100, 0);
                // rigUrn n'est pas dans l'API : c'est l'interface de vote qui l'appelle.
                if ((boolean) role.getClass().getMethod("rigUrn", Location.class).invoke(role, urne)) {
                    total++;
                }
            }
            return total;
        });
        verifier(truquees == 3, "Urnes truquées : " + truquees + " au lieu de 3");
    }

    @WereWolfTest(joueurs = 24)
    public void museleur(PartieTest partie) {
        partie.composition(RoleBase.SILENCER_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 20).demarrer();
        JoueurTest museleur = partie.joueur(RoleBase.SILENCER_WEREWOLF);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<SilencerMuzzleEvent> muselage = partie.ecouter(SilencerMuzzleEvent.class);
        partie.jour(3);
        museleur.commande("werewolf.roles.silencer_werewolf.command", cible.nom());
        // 5 minutes seul : chaque loup proche accélère la progression.
        museleur.placerPresDe(cible, 5);
        for (JoueurTest loup : partie.joueurs(RoleBase.WEREWOLF)) {
            loup.placerPresDe(cible, 5);
        }
        muselage.attendre(60);
        verifier(cible.role(IRole::isAbilityEnabled), "Le silence commence avant l'épisode suivant");
        partie.jour(5);
        verifier(!cible.role(IRole::isAbilityEnabled), "La cible n'est pas muette");
        partie.jour(6);
        partie.jour(7);
        verifier(cible.role(IRole::isAbilityEnabled), "Le silence dure plus d'un épisode");
    }

    @WereWolfTest
    public void mystique(PartieTest partie) {
        partie.composition(RoleBase.MYSTICAL_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest mystique = partie.joueur(RoleBase.MYSTICAL_WEREWOLF);
        Ecoute<MysticalWerewolfRevelationEvent> vision = partie.ecouter(MysticalWerewolfRevelationEvent.class);
        partie.tuer(partie.joueur(RoleBase.VILLAGER), partie.joueur(RoleBase.WEREWOLF));
        IPlayerWW vu = vision.attendre(5).getTargetWW();
        verifier(!partie.surServeur(() -> vu.getRole().isWereWolf()), "Il apprend le rôle d'un loup");
        verifier(!vu.equals(mystique.joueurWW()), "Il apprend son propre rôle");
    }

    @WereWolfTest
    public void perfide(PartieTest partie) {
        partie.composition(RoleBase.MISCHIEVOUS_WEREWOLF, 1).demarrer();
        JoueurTest perfide = partie.joueur(RoleBase.MISCHIEVOUS_WEREWOLF);
        partie.nuit(3);
        perfide.attendreEffet(UniversalPotionEffectType.STRENGTH, false);
        perfide.retirerArmure();
        perfide.attendreEffet(UniversalPotionEffectType.INVISIBILITY, true);
        perfide.attendreEffet(UniversalPotionEffectType.STRENGTH, true);
        partie.jour(4);
        perfide.attendreEffet(UniversalPotionEffectType.INVISIBILITY, false);
    }

    @WereWolfTest
    public void sanguinaire(PartieTest partie) {
        partie.composition(RoleBase.BLOODTHIRSTY_WEREWOLF, 1).demarrer();
        JoueurTest sanguinaire = partie.joueur(RoleBase.BLOODTHIRSTY_WEREWOLF);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<BloodthirstyWerewolfHuntDownEvent> traque = partie.ecouter(BloodthirstyWerewolfHuntDownEvent.class);
        sanguinaire.commande("werewolf.roles.bloodthirsty_werewolf.command", cible.nom());
        verifier(traque.attendre(5).getTargetWW().equals(cible.joueurWW()), "Mauvaise cible");
        verifier(!sanguinaire.aUnPouvoir(), "Il traque deux joueurs à la fois");
    }

    @WereWolfTest
    public void tenebreux(PartieTest partie) {
        partie.composition(RoleBase.TENEBROUS_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest tenebreux = partie.joueur(RoleBase.TENEBROUS_WEREWOLF);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        loup.placerPresDe(tenebreux, 5);
        victime.placerPresDe(tenebreux, 8);
        Ecoute<TenebrousEvent> obscurite = partie.ecouter(TenebrousEvent.class);
        partie.jour(3);
        tenebreux.commande("werewolf.roles.tenebrous_werewolf.command");
        verifier(obscurite.recus().isEmpty(), "Il aveugle en plein jour");
        partie.nuit(3);
        tenebreux.commande("werewolf.roles.tenebrous_werewolf.command");
        obscurite.attendre(5);
        victime.attendreEffet(UniversalPotionEffectType.BLINDNESS, true);
        verifier(!loup.aEffet(UniversalPotionEffectType.BLINDNESS), "Un loup est aveuglé");
        loup.blesser(victime, 1);
        victime.attendreEffet(UniversalPotionEffectType.BLINDNESS, false);
    }

    @WereWolfTest
    public void vengeur(PartieTest partie) {
        partie.composition(RoleBase.AVENGER_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest vengeur = partie.joueur(RoleBase.AVENGER_WEREWOLF);
        vengeur.attendreVieMax(14);
        partie.tuer(partie.joueur(RoleBase.VILLAGER), partie.joueur(RoleBase.WEREWOLF));
        vengeur.attendreVieMax(16);
    }

    @WereWolfTest
    public void vilainPetitLoup(PartieTest partie) {
        partie.composition(RoleBase.NAUGHTY_LITTLE_WOLF, 1).demarrer();
        JoueurTest petitLoup = partie.joueur(RoleBase.NAUGHTY_LITTLE_WOLF);
        partie.nuit(3);
        petitLoup.attendreEffet(UniversalPotionEffectType.SPEED, true);
        partie.jour(4);
        petitLoup.attendreEffet(UniversalPotionEffectType.SPEED, false);
    }
}
