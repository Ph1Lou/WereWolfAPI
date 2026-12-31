package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.basekeys.TimerBase;
import fr.ph1lou.werewolfapi.enums.AngelForm;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.events.game.life_cycle.AnnouncementDeathEvent;
import fr.ph1lou.werewolfapi.events.game.life_cycle.SecondDeathEvent;
import fr.ph1lou.werewolfapi.events.lovers.RevealLoversEvent;
import fr.ph1lou.werewolfapi.events.roles.angel.AngelChoiceEvent;
import fr.ph1lou.werewolfapi.events.roles.angel.AngelTargetEvent;
import fr.ph1lou.werewolfapi.events.roles.angel.RegenerationEvent;
import fr.ph1lou.werewolfapi.events.roles.charmer.CharmedDeathEvent;
import fr.ph1lou.werewolfapi.events.roles.flute_player.EnchantedEvent;
import fr.ph1lou.werewolfapi.events.roles.necromancer.NecromancerResurrectionEvent;
import fr.ph1lou.werewolfapi.events.roles.pyromane.PyromaneCoverEvent;
import fr.ph1lou.werewolfapi.events.roles.rival.RivalLoverEvent;
import fr.ph1lou.werewolfapi.events.roles.ronin.RoninDuelEvent;
import fr.ph1lou.werewolfapi.events.roles.succubus.CharmEvent;
import fr.ph1lou.werewolfapi.events.roles.will_o_the_wisp.WillOTheWispRecoverRoleEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.interfaces.IGuesser;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import fr.ph1lou.werewolftestkit.Ecoute;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.List;

import static fr.ph1lou.werewolftestkit.PartieTest.verifier;

/**
 * Rôles qui jouent seuls.
 */
public class SolitairesTest {

    @WereWolfTest
    public void angeChoisitSaForme(PartieTest partie) {
        partie.composition(RoleBase.ANGEL, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.ANGEL_DURATION, 600).demarrer();
        JoueurTest ange = partie.joueur(RoleBase.ANGEL);
        Ecoute<AngelChoiceEvent> choix = partie.ecouter(AngelChoiceEvent.class);
        ange.attendreVieMax(24);
        ange.commande("werewolf.roles.angel.command_1");
        verifier(choix.attendre(5).getChoice() == AngelForm.GUARDIAN_ANGEL, "Mauvaise forme");
    }

    @WereWolfTest
    public void angeDechu(PartieTest partie) {
        Ecoute<AngelTargetEvent> designation = partie.ecouter(AngelTargetEvent.class);
        partie.composition(RoleBase.FALLEN_ANGEL, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.ANGEL_DURATION, 2).demarrer();
        JoueurTest ange = partie.joueur(RoleBase.FALLEN_ANGEL);
        ange.attendreVieMax(24);
        IPlayerWW cibleWW = designation.attendre(20).getTargetWW();
        JoueurTest cible = partie.joueurs().stream().filter(j -> j.joueurWW().equals(cibleWW)).findFirst().get();
        partie.tuer(ange, cible);
        ange.attendreVieMax(30);
    }

    @WereWolfTest
    public void angeGardien(PartieTest partie) {
        Ecoute<AngelTargetEvent> designation = partie.ecouter(AngelTargetEvent.class);
        partie.composition(RoleBase.GUARDIAN_ANGEL, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.ANGEL_DURATION, 2).demarrer();
        JoueurTest ange = partie.joueur(RoleBase.GUARDIAN_ANGEL);
        IPlayerWW protegeWW = designation.attendre(20).getTargetWW();
        JoueurTest protege = partie.joueurs().stream().filter(j -> j.joueurWW().equals(protegeWW)).findFirst().get();
        ange.attendreVieMax(30);
        Ecoute<RegenerationEvent> soins = partie.ecouter(RegenerationEvent.class);
        ange.commande("werewolf.roles.guardian_angel.command");
        verifier(soins.recus().isEmpty(), "Il soigne un protégé en bonne santé");
        protege.fixerVie(6);
        ange.commande("werewolf.roles.guardian_angel.command");
        soins.attendre(5);
        protege.attendreEffet(UniversalPotionEffectType.REGENERATION, true);
        JoueurTest tueur = partie.joueurs().stream()
                .filter(j -> !j.nom().equals(ange.nom()) && !j.nom().equals(protege.nom())).findFirst().get();
        partie.tuer(tueur, protege);
        ange.attendreVieMax(24);
        ange.attendreEffet(UniversalPotionEffectType.WEAKNESS, true);
    }

    @WereWolfTest
    public void assassin(PartieTest partie) {
        partie.composition(RoleBase.ASSASSIN, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest assassin = partie.joueur(RoleBase.ASSASSIN);
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        Ecoute<SecondDeathEvent> agonie = partie.ecouter(SecondDeathEvent.class);
        Ecoute<AnnouncementDeathEvent> annonces = partie.ecouter(AnnouncementDeathEvent.class);
        partie.jour(3);
        assassin.attendreEffet(UniversalPotionEffectType.STRENGTH, true);
        partie.nuit(3);
        assassin.attendreEffet(UniversalPotionEffectType.STRENGTH, false);
        partie.frapper(assassin, victime);
        agonie.attendre(10);
        assassin.commande("werewolf.roles.assassin.command", victime.uuid());
        partie.attendreMort(victime);
        verifier(annonces.recus().stream().allMatch(AnnouncementDeathEvent::isCancelled), "L'assassinat est annoncé");
    }

    @WereWolfTest
    public void barbare(PartieTest partie) {
        partie.composition(RoleBase.BARBARIAN, 1).demarrer();
        JoueurTest barbare = partie.joueur(RoleBase.BARBARIAN);
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        Ecoute<EntityDamageByEntityEvent> coups = partie.ecouter(EntityDamageByEntityEvent.class);
        barbare.blesser(victime, 2);
        barbare.blesser(victime, 2);
        verifier(coups.recus().size() == 2, "Coups reçus : " + coups.recus().size());
        verifier(coups.recus().get(0).getDamage() == 2 * coups.recus().get(1).getDamage(), "Le premier coup n'est pas doublé : "
                + coups.recus().get(0).getDamage() + " puis " + coups.recus().get(1).getDamage());
    }

    @WereWolfTest
    public void charmeuse(PartieTest partie) {
        partie.composition(RoleBase.CHARMER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest charmeuse = partie.joueur(RoleBase.CHARMER);
        JoueurTest charme = partie.joueur(RoleBase.VILLAGER);
        Ecoute<CharmedDeathEvent> mort = partie.ecouter(CharmedDeathEvent.class);
        charmeuse.commande("werewolf.roles.charmer.command", charme.nom());
        verifier(charmeuse.aPourCible(charme), "La cible n'est pas charmée");
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), charme);
        verifier(mort.attendre(5).isBeforeCountDown(), "Le compte à rebours est déjà fini");
        partie.attendre("la perte de vie de la Charmeuse", 5, () -> charmeuse.vieMax() < 20);
        verifier(charmeuse.estEnVie(), "La Charmeuse est morte avec sa cible");
    }

    @WereWolfTest
    public void feuFollet(PartieTest partie) {
        partie.composition(RoleBase.WILL_O_THE_WISP, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest feuFollet = partie.joueur(RoleBase.WILL_O_THE_WISP);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        Ecoute<WillOTheWispRecoverRoleEvent> decouverte = partie.ecouter(WillOTheWispRecoverRoleEvent.class);
        partie.nuit(3);
        feuFollet.cliquerSur(loup);
        verifier(decouverte.recus().isEmpty(), "Il lit un rôle en étant visible");
        feuFollet.retirerArmure();
        feuFollet.attendreEffet(UniversalPotionEffectType.INVISIBILITY, true);
        feuFollet.cliquerSur(loup);
        verifier(decouverte.attendre(5).getRoleKey().equals(RoleBase.WEREWOLF), "Rôle lu : " + decouverte.recus().get(0).getRoleKey());
        feuFollet.cliquerSur(partie.joueur(RoleBase.VILLAGER));
        partie.laisserPasser(1);
        verifier(decouverte.recus().size() == 1, "Il lit deux rôles la même nuit");
    }

    @WereWolfTest
    public void joueurDeFlute(PartieTest partie) {
        partie.composition(RoleBase.FLUTE_PLAYER, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.FLUTE_PLAYER_PROGRESS, 1).demarrer();
        JoueurTest fluteur = partie.joueur(RoleBase.FLUTE_PLAYER);
        double avant = fluteur.vieMax();
        Ecoute<EnchantedEvent> charmes = partie.ecouter(EnchantedEvent.class);
        fluteur.fabriquer("werewolf.roles.flute_player.item");
        int distance = 3;
        for (JoueurTest joueur : partie.joueurs(RoleBase.VILLAGER)) {
            joueur.placerPresDe(fluteur, distance++);
        }
        partie.attendre("3 joueurs charmés", 130, () -> charmes.recus().size() >= 3);
        partie.attendre("le premier palier", 5, () -> fluteur.vieMax() > avant);
    }

    @WereWolfTest(joueurs = 3)
    public void loupGarouBlanc(PartieTest partie) {
        partie.composition(RoleBase.WHITE_WEREWOLF, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest blanc = partie.joueur(RoleBase.WHITE_WEREWOLF);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        blanc.attendreVieMax(30);
        verifier(partie.voitCommeLoup(loup, blanc), "Les loups ne le voient pas dans leur liste");
        partie.tuer(blanc, partie.joueur(RoleBase.VILLAGER));
        partie.verifierPasDeVictoire();
        partie.tuer(blanc, loup);
        partie.attendreVictoire(RoleBase.WHITE_WEREWOLF);
    }

    @WereWolfTest
    public void mastermind(PartieTest partie) {
        partie.composition(RoleBase.MASTERMIND, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest mastermind = partie.joueur(RoleBase.MASTERMIND);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        JoueurTest villageois = partie.joueur(RoleBase.VILLAGER);
        partie.surServeur(() -> {
            IGuesser devin = (IGuesser) mastermind.joueurWW().getRole();
            devin.resolveGuess(RoleBase.WEREWOLF, loup.joueurWW());
            return null;
        });
        mastermind.attendreVieMax(22);
        partie.surServeur(() -> {
            ((IGuesser) mastermind.joueurWW().getRole()).resolveGuess(RoleBase.SEER, villageois.joueurWW());
            return null;
        });
        mastermind.attendreVieMax(20);
        mastermind.commande("werewolf.roles.mastermind.command_disable", loup.nom());
        verifier(!loup.role(IRole::isAbilityEnabled), "Le rôle deviné n'est pas désactivé");
    }

    @WereWolfTest
    public void necromancien(PartieTest partie) {
        partie.composition(RoleBase.NECROMANCER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest necromancien = partie.joueur(RoleBase.NECROMANCER);
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        victime.placerPresDe(necromancien, 5);
        necromancien.fixerVie(5);
        partie.attendre("la marque", 10, () -> necromancien.aPourCible(victime));
        Ecoute<NecromancerResurrectionEvent> resurrection = partie.ecouter(NecromancerResurrectionEvent.class);
        partie.frapper(partie.joueur(RoleBase.WEREWOLF), victime);
        resurrection.attendre(10);
        partie.attendre("la résurrection de la victime", 10, victime::estEnVie);
    }

    @WereWolfTest
    public void pyromane(PartieTest partie) {
        partie.composition(RoleBase.PYROMANE, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest pyromane = partie.joueur(RoleBase.PYROMANE);
        List<JoueurTest> cibles = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<PyromaneCoverEvent> essence = partie.ecouter(PyromaneCoverEvent.class);
        pyromane.commande("werewolf.roles.pyromane.cover_command", cibles.get(0).nom(), cibles.get(1).nom());
        verifier(essence.recus().isEmpty(), "Il recouvre des joueurs jamais croisés");
        cibles.get(0).placerPresDe(pyromane, 3);
        cibles.get(1).placerPresDe(pyromane, 4);
        partie.laisserPasser(3);
        pyromane.commande("werewolf.roles.pyromane.cover_command", cibles.get(0).nom(), cibles.get(1).nom());
        partie.attendre("l'essence", 5, () -> essence.recus().size() == 2);
        partie.jour(3);
        pyromane.commande("werewolf.roles.pyromane.ignite_command");
        cibles.get(0).attendreVieMax(16);
        cibles.get(1).attendreVieMax(16);
    }

    @WereWolfTest
    public void rival(PartieTest partie) {
        partie.composition(RoleBase.RIVAL, 1).composition(RoleBase.CUPID, 1).composition(RoleBase.WEREWOLF, 1)
                .timer(TimerBase.LOVER_DURATION, 10).demarrer();
        JoueurTest rival = partie.joueur(RoleBase.RIVAL);
        List<JoueurTest> amoureux = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<RevealLoversEvent> annonce = partie.ecouter(RevealLoversEvent.class);
        Ecoute<RivalLoverEvent> rupture = partie.ecouter(RivalLoverEvent.class);
        partie.joueur(RoleBase.CUPID).commande("werewolf.roles.cupid.command", amoureux.get(0).nom(), amoureux.get(1).nom());
        annonce.attendre(40);
        partie.tuer(rival, amoureux.get(0));
        rupture.attendre(5);
        partie.laisserPasser(3);
        verifier(amoureux.get(1).estEnVie(), "L'autre amoureux est mort de chagrin");
    }

    @WereWolfTest
    public void ronin(PartieTest partie) {
        partie.composition(RoleBase.RONIN, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest ronin = partie.joueur(RoleBase.RONIN);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<RoninDuelEvent> duel = partie.ecouter(RoninDuelEvent.class);
        ronin.attendreVieMax(16);
        partie.jour(3);
        partie.surServeur(() -> {
            cible.joueurWW().modifyHonor(-2);
            return null;
        });
        ronin.commande("werewolf.roles.ronin.command", cible.nom());
        duel.attendre(5);
        verifier(!cible.role(IRole::isAbilityEnabled), "Un joueur sans Honneur n'est pas réduit au silence");
        partie.tuer(ronin, partie.joueur(RoleBase.WEREWOLF));
        ronin.attendreVieMax(18);
    }

    @WereWolfTest
    public void succube(PartieTest partie) {
        partie.composition(RoleBase.SUCCUBUS, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.SUCCUBUS_DURATION, 3).demarrer();
        JoueurTest succube = partie.joueur(RoleBase.SUCCUBUS);
        JoueurTest charme = partie.joueur(RoleBase.VILLAGER);
        charme.placerPresDe(succube, 5);
        Ecoute<CharmEvent> charmes = partie.ecouter(CharmEvent.class);
        succube.commande("werewolf.roles.succubus.command", charme.nom());
        charmes.attendre(20);
        partie.frapper(partie.joueur(RoleBase.WEREWOLF), succube);
        partie.attendre("la résurrection de la Succube", 20, succube::estEnVie);
        partie.attendreMort(charme);
    }

    @WereWolfTest
    public void tueurEnSerie(PartieTest partie) {
        partie.composition(RoleBase.SERIAL_KILLER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest tueur = partie.joueur(RoleBase.SERIAL_KILLER);
        tueur.attendreEffet(UniversalPotionEffectType.STRENGTH, true);
        partie.tuer(tueur, partie.joueur(RoleBase.VILLAGER));
        tueur.attendreEffet(UniversalPotionEffectType.STRENGTH, false);
        tueur.attendreVieMax(22);
    }

    @WereWolfTest
    public void voyou(PartieTest partie) {
        partie.composition(RoleBase.THUG, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest voyou = partie.joueur(RoleBase.THUG);
        JoueurTest masque = partie.joueur(RoleBase.VILLAGER);
        voyou.commande("werewolf.roles.thug.command", masque.nom());
        verifier(voyou.aPourCible(masque), "Le joueur n'est pas masqué");
        verifier(!voyou.aEffet(UniversalPotionEffectType.RESISTANCE), "Il a déjà Résistance");
        partie.tuer(voyou, masque);
        voyou.attendreEffet(UniversalPotionEffectType.RESISTANCE, true);
    }
}
