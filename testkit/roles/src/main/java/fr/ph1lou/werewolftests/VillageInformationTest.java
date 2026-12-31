package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.ConfigBase;
import fr.ph1lou.werewolfapi.basekeys.IntValueBase;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.basekeys.TimerBase;
import fr.ph1lou.werewolfapi.enums.Aura;
import fr.ph1lou.werewolfapi.enums.Camp;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.events.game.actionablestory.ActionableStoryEvent;
import fr.ph1lou.werewolfapi.events.game.life_cycle.AnnouncementDeathEvent;
import fr.ph1lou.werewolfapi.events.game.vote.MultiVoteResultEvent;
import fr.ph1lou.werewolfapi.events.roles.analyst.AnalystEvent;
import fr.ph1lou.werewolfapi.events.roles.analyst.AnalystExtraDetailsEvent;
import fr.ph1lou.werewolfapi.events.roles.astronomer.TrackEvent;
import fr.ph1lou.werewolfapi.events.roles.bear_trainer.GrowlEvent;
import fr.ph1lou.werewolfapi.events.roles.bohemian.BohemianSacrificeEvent;
import fr.ph1lou.werewolfapi.events.roles.croupier.CroupierEvent;
import fr.ph1lou.werewolfapi.events.roles.detective.InvestigateEvent;
import fr.ph1lou.werewolfapi.events.roles.druid.DruidUsePowerEvent;
import fr.ph1lou.werewolfapi.events.roles.fox.SniffEvent;
import fr.ph1lou.werewolfapi.events.roles.fruitmerchant.FruitMerchantRecoverInformationEvent;
import fr.ph1lou.werewolfapi.events.roles.gravedigger.TriggerGravediggerClueEvent;
import fr.ph1lou.werewolfapi.events.roles.innkeeper.ClientDeathEvent;
import fr.ph1lou.werewolfapi.events.roles.innkeeper.InnkeeperHostEvent;
import fr.ph1lou.werewolfapi.events.roles.librarian.LibrarianDeathEvent;
import fr.ph1lou.werewolfapi.events.roles.librarian.LibrarianGiveBackEvent;
import fr.ph1lou.werewolfapi.events.roles.mire.MireNearbyPlayerUnderThreeHeartEvent;
import fr.ph1lou.werewolfapi.events.roles.mire.MireUnderThreeHeartsEvent;
import fr.ph1lou.werewolfapi.events.roles.oracle.OracleEvent;
import fr.ph1lou.werewolfapi.events.roles.priestess.PriestessEvent;
import fr.ph1lou.werewolfapi.events.roles.scape_goat.ScapeGoatEvent;
import fr.ph1lou.werewolfapi.events.roles.shaman.ShamanEvent;
import fr.ph1lou.werewolfapi.events.roles.sister.SisterSeeNameEvent;
import fr.ph1lou.werewolfapi.events.roles.spy.SpyResultEvent;
import fr.ph1lou.werewolfapi.events.roles.storyteller.StoryTellerEvent;
import fr.ph1lou.werewolfapi.events.roles.vaudouiste.VoodooCreateDollEvent;
import fr.ph1lou.werewolfapi.events.roles.wise_elder.WiseElderRevealAuraAmountEvent;
import fr.ph1lou.werewolfapi.player.impl.PotionModifier;
import fr.ph1lou.werewolfapi.player.impl.AuraModifier;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import fr.ph1lou.werewolftestkit.Ecoute;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static fr.ph1lou.werewolftestkit.PartieTest.verifier;

/**
 * Rôles du Village qui obtiennent des informations.
 */
public class VillageInformationTest {

    @WereWolfTest
    public void analyste(PartieTest partie) {
        partie.composition(RoleBase.ANALYST, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.ANALYSE_DURATION, 0).demarrer();
        JoueurTest analyste = partie.joueur(RoleBase.ANALYST);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        partie.surServeur(() -> {
            cible.joueurWW().addPotionModifier(PotionModifier.add(UniversalPotionEffectType.SPEED, "test"));
            return null;
        });
        partie.laisserPasser(3);
        Ecoute<AnalystEvent> vue = partie.ecouter(AnalystEvent.class);
        Ecoute<AnalystExtraDetailsEvent> details = partie.ecouter(AnalystExtraDetailsEvent.class);

        analyste.commande("werewolf.roles.analyst.command_analyse", cible.nom());
        verifier(details.recus().isEmpty(), "L'Analyste a analysé un joueur qu'il n'avait pas observé");
        analyste.commande("werewolf.roles.analyst.command_see", cible.nom());
        vue.attendre(5);
        analyste.commande("werewolf.roles.analyst.command_analyse", cible.nom());
        verifier(details.attendre(5).getPotions().contains(UniversalPotionEffectType.SPEED), "La Vitesse de la cible n'est pas vue");
        verifier(!analyste.aUnPouvoir(), "L'analyse complète peut resservir");
    }

    @WereWolfTest
    public void astronome(PartieTest partie) {
        partie.composition(RoleBase.ASTRONOMER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest astronome = partie.joueur(RoleBase.ASTRONOMER);
        Ecoute<fr.ph1lou.werewolfapi.events.roles.astronomer.TrackEvent> suivi =
                partie.ecouter(fr.ph1lou.werewolfapi.events.roles.astronomer.TrackEvent.class);

        partie.jour(3);
        astronome.commande("werewolf.roles.astronomer.command");
        verifier(suivi.recus().isEmpty(), "L'Astronome a observé en plein jour");
        partie.nuit(3);
        astronome.commande("werewolf.roles.astronomer.command");
        verifier(suivi.attendre(5).getTargetWW().equals(partie.joueur(RoleBase.WEREWOLF).joueurWW()), "Il suit un villageois");
    }

    @WereWolfTest
    public void aubergiste(PartieTest partie) {
        partie.composition(RoleBase.INNKEEPER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest aubergiste = partie.joueur(RoleBase.INNKEEPER);
        JoueurTest client = partie.joueur(RoleBase.VILLAGER);
        Ecoute<InnkeeperHostEvent> accueil = partie.ecouter(InnkeeperHostEvent.class);
        Ecoute<ClientDeathEvent> mort = partie.ecouter(ClientDeathEvent.class);

        partie.jour(3);
        aubergiste.cliquerSur(client);
        verifier(accueil.attendre(5).getTargetWW().equals(client.joueurWW()), "Le client n'est pas hébergé");
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), client);
        verifier(mort.attendre(5).getClient().equals(client.joueurWW()), "L'Aubergiste n'apprend pas la mort de son client");
    }

    @WereWolfTest
    public void bibliothecaire(PartieTest partie) {
        partie.composition(RoleBase.LIBRARIAN, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest bibliothecaire = partie.joueur(RoleBase.LIBRARIAN);
        JoueurTest auteur = partie.joueur(RoleBase.VILLAGER);
        Ecoute<LibrarianGiveBackEvent> retour = partie.ecouter(LibrarianGiveBackEvent.class);
        Ecoute<LibrarianDeathEvent> testament = partie.ecouter(LibrarianDeathEvent.class);

        bibliothecaire.commande("werewolf.roles.librarian.command", auteur.nom());
        auteur.commande("werewolf.roles.librarian.request_command", "secret");
        verifier(retour.attendre(5).getInfo().contains("secret"), "Le message n'est pas arrivé");
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), bibliothecaire);
        testament.attendre(5);
    }

    @WereWolfTest
    public void bohemienne(PartieTest partie) {
        partie.composition(RoleBase.BOHEMIAN, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest bohemienne = partie.joueur(RoleBase.BOHEMIAN);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<BohemianSacrificeEvent> sacrifices = partie.ecouter(BohemianSacrificeEvent.class);

        verifier(bohemienne.joueurWW().getHonor() == 1, "Honneur de départ : " + bohemienne.joueurWW().getHonor());
        bohemienne.commande("werewolf.roles.bohemian.command", cible.nom(), "2");
        verifier(sacrifices.recus().isEmpty(), "Elle a sacrifié plus d'Honneur qu'elle n'en a");
        bohemienne.commande("werewolf.roles.bohemian.command", cible.nom(), "1");
        verifier(sacrifices.attendre(5).getAmount() == 1, "Mauvais montant");
        verifier(bohemienne.joueurWW().getHonor() == 0, "L'Honneur n'a pas été sacrifié");
    }

    @WereWolfTest
    public void boucEmissaire(PartieTest partie) {
        partie.composition(RoleBase.SCAPE_GOAT, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest bouc = partie.joueur(RoleBase.SCAPE_GOAT);
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<ScapeGoatEvent> choix = partie.ecouter(ScapeGoatEvent.class);

        verifier(!bouc.aUnPouvoir(), "Il agit sans égalité");
        partie.declencher(new MultiVoteResultEvent(new ArrayList<>(Arrays.asList(
                villageois.get(0).joueurWW(), villageois.get(1).joueurWW()))));
        verifier(bouc.aUnPouvoir(), "Il ne peut pas départager l'égalité");
        bouc.commande("werewolf.roles.scape_goat.command_name", villageois.get(1).uuid());
        verifier(choix.attendre(5).getTargetWW().equals(villageois.get(1).joueurWW()), "Mauvais joueur désigné");
    }

    @WereWolfTest
    public void chaman(PartieTest partie) {
        partie.composition(RoleBase.SHAMAN, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest chaman = partie.joueur(RoleBase.SHAMAN);
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        Ecoute<ShamanEvent> vision = partie.ecouter(ShamanEvent.class);

        partie.tuer(partie.joueur(RoleBase.WEREWOLF), victime);
        chaman.commande("werewolf.roles.shaman.command", victime.uuid());
        vision.attendre(5);
        chaman.attendreVieMax(18);
    }

    @WereWolfTest
    public void citoyen(PartieTest partie) {
        partie.composition(RoleBase.CITIZEN, 1).composition(RoleBase.WEREWOLF, 1).option(ConfigBase.HIDE_COMPOSITION, true).demarrer();
        JoueurTest citoyen = partie.joueur(RoleBase.CITIZEN);
        partie.jour(3);
        citoyen.attendreMessage("werewolf.roles.citizen.hide_composition", 5);
    }

    @WereWolfTest
    public void conteuse(PartieTest partie) {
        partie.composition(RoleBase.STORY_TELLER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest acteur = partie.joueur(RoleBase.VILLAGER);
        JoueurTest conteuse = partie.joueur(RoleBase.STORY_TELLER);
        Ecoute<StoryTellerEvent> recit = partie.ecouter(StoryTellerEvent.class);

        partie.declencher(new ActionableStoryEvent(acteur.joueurWW(), "test"));
        partie.jour(3);
        verifier(recit.recus().isEmpty(), "La Conteuse agit avant le jour 5");
        partie.declencher(new ActionableStoryEvent(acteur.joueurWW(), "test"));
        partie.jour(5);
        recit.attendre(5);
        verifier(conteuse.attendreMessage("werewolf.roles.story_teller.players", 5).contains(acteur.nom()), "L'acteur n'est pas dans son récit");
    }

    @WereWolfTest(joueurs = 6)
    public void croupier(PartieTest partie) {
        partie.composition(RoleBase.CROUPIER, 1).composition(RoleBase.WEREWOLF, 1).composition(RoleBase.ASSASSIN, 1).demarrer();
        JoueurTest croupier = partie.joueur(RoleBase.CROUPIER);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<CroupierEvent> carte = partie.ecouter(CroupierEvent.class);

        partie.jour(3);
        croupier.commande("werewolf.roles.croupier.command", cible.nom());
        carte.attendre(5);
        verifier(!croupier.aUnPouvoir(), "Il peut redonner une carte le même jour");
    }

    @WereWolfTest
    public void detective(PartieTest partie) {
        partie.composition(RoleBase.DETECTIVE, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest detective = partie.joueur(RoleBase.DETECTIVE);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        JoueurTest villageois = partie.joueur(RoleBase.VILLAGER);
        loup.placerPresDe(detective, 3);
        villageois.placerPresDe(detective, 5);
        partie.laisserPasser(3);
        Ecoute<InvestigateEvent> enquete = partie.ecouter(InvestigateEvent.class);

        partie.jour(3);
        verifier(!detective.aUnPouvoir(), "Il enquête avant le jour 5");
        partie.jour(5);
        detective.commande("werewolf.roles.detective.command", loup.nom(), villageois.nom());
        verifier(!enquete.attendre(5).isSameCamp(), "Un loup et un villageois sont donnés dans le même camp");
    }

    @WereWolfTest
    public void druide(PartieTest partie) {
        partie.composition(RoleBase.DRUID, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest druide = partie.joueur(RoleBase.DRUID);
        partie.joueur(RoleBase.WEREWOLF).placerPresDe(druide, 10);
        Ecoute<DruidUsePowerEvent> pouvoir = partie.ecouter(DruidUsePowerEvent.class);

        partie.jour(3);
        druide.sAccroupir(true);
        druide.mangerPommeDor();
        verifier(pouvoir.recus().isEmpty(), "Le Druide a senti les auras en plein jour");
        partie.nuit(3);
        druide.mangerPommeDor();
        verifier(pouvoir.attendre(5).getDarkAura() == 1, "Auras obscures : " + pouvoir.recus().get(0).getDarkAura());
    }

    @WereWolfTest
    public void espion(PartieTest partie) {
        partie.composition(RoleBase.SPY, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest espion = partie.joueur(RoleBase.SPY);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<SpyResultEvent> rapport = partie.ecouter(SpyResultEvent.class);

        partie.jour(3);
        verifier(!espion.aUnPouvoir(), "Il espionne avant le jour 5");
        partie.jour(5);
        espion.commande("werewolf.roles.spy.command", cible.nom());
        partie.declencher(new ActionableStoryEvent(cible.joueurWW(), "test"));
        partie.declencher(new ActionableStoryEvent(cible.joueurWW(), "test"));
        partie.jour(6);
        partie.jour(7);
        verifier(rapport.attendre(5).getActionsNumber() == 2, "Actions : " + rapport.recus().get(0).getActionsNumber());
    }

    @WereWolfTest
    public void fossoyeur(PartieTest partie) {
        partie.composition(RoleBase.GRAVEDIGGER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest fossoyeur = partie.joueur(RoleBase.GRAVEDIGGER);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        loup.placerPresDe(victime, 3);
        partie.laisserPasser(3);
        fossoyeur.placerPresDe(victime, 1);
        Ecoute<TriggerGravediggerClueEvent> indice = partie.ecouter(TriggerGravediggerClueEvent.class);

        partie.tuer(loup, victime);
        TriggerGravediggerClueEvent trouve = indice.attendre(20);
        verifier(trouve.getRoleKey().equals(RoleBase.VILLAGER), "Rôle du cadavre frais : " + trouve.getRoleKey());
        verifier(trouve.getNumNearbyPlayers() >= 1, "Le loup croisé n'est pas compté");
    }

    @WereWolfTest
    public void inquisiteur(PartieTest partie) {
        partie.composition(RoleBase.INQUISITOR, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest inquisiteur = partie.joueur(RoleBase.INQUISITOR);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);

        partie.jour(3);
        inquisiteur.commande("werewolf.roles.inquisitor.command", loup.nom());
        verifier(!loup.role(IRole::isAbilityEnabled), "Le loup garde ses pouvoirs");
        verifier(inquisiteur.role(IRole::isAbilityEnabled), "L'Inquisiteur a été puni à tort");
        partie.jour(4);
        inquisiteur.commande("werewolf.roles.inquisitor.command", partie.joueur(RoleBase.VILLAGER).nom());
        verifier(!inquisiteur.role(IRole::isAbilityEnabled), "Accuser un innocent n'a pas de conséquence");
    }

    @WereWolfTest
    public void marchandeDeFruits(PartieTest partie) {
        partie.composition(RoleBase.FRUIT_MERCHANT, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.FRUIT_MERCHANT_COOL_DOWN, 4).demarrer();
        JoueurTest marchande = partie.joueur(RoleBase.FRUIT_MERCHANT);
        JoueurTest client = partie.joueur(RoleBase.VILLAGER);
        client.placerPresDe(marchande, 5);
        Ecoute<FruitMerchantRecoverInformationEvent> inventaire = partie.ecouter(FruitMerchantRecoverInformationEvent.class);

        marchande.commande("werewolf.roles.fruit_merchant.command");
        verifier(!marchande.aUnPouvoir(), "Le pouvoir n'est pas consommé");
        verifier(inventaire.attendre(20).getPlayerWWS().contains(client.joueurWW()), "Le client n'est pas suivi");
        partie.attendre("le retour du pouvoir", 20, marchande::aUnPouvoir);
    }

    @WereWolfTest
    public void mire(PartieTest partie) {
        partie.composition(RoleBase.MIRE, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest mire = partie.joueur(RoleBase.MIRE);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        JoueurTest blesse = partie.joueur(RoleBase.VILLAGER);
        blesse.placerPresDe(mire, 10);
        Ecoute<MireNearbyPlayerUnderThreeHeartEvent> alerte = partie.ecouter(MireNearbyPlayerUnderThreeHeartEvent.class);
        Ecoute<MireUnderThreeHeartsEvent> danger = partie.ecouter(MireUnderThreeHeartsEvent.class);

        // Le plugin regarde la vie avant le coup : il faut déjà être sous 3 cœurs.
        blesse.fixerVie(5);
        loup.blesser(blesse, 2);
        verifier(alerte.attendre(5).getTargetWW().equals(blesse.joueurWW()), "Mauvais blessé");
        mire.fixerVie(5);
        loup.blesser(mire, 2);
        danger.attendre(5);
    }

    @WereWolfTest
    public void montreurDOurs(PartieTest partie) {
        partie.composition(RoleBase.BEAR_TRAINER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest montreur = partie.joueur(RoleBase.BEAR_TRAINER);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        Ecoute<GrowlEvent> grognement = partie.ecouter(GrowlEvent.class);

        loup.placerPresDe(montreur, 20);
        partie.jour(3);
        verifier(grognement.attendre(5).getPlayerWWS().equals(Collections.singleton(loup.joueurWW())), "L'ours ne sent pas le loup");
        montreur.attendreMessage("werewolf.roles.bear_trainer.growling_message", 5);
    }

    @WereWolfTest(joueurs = 7)
    public void occultiste(PartieTest partie) {
        partie.composition(RoleBase.OCCULTIST, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest occultiste = partie.joueur(RoleBase.OCCULTIST);
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<AnnouncementDeathEvent> annonces = partie.ecouter(AnnouncementDeathEvent.class);

        // Tué par une aura obscure : l'Occultiste voit le rôle. Sinon il est caché.
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), villageois.get(0));
        AnnouncementDeathEvent visible = annonces.attendre(5, a -> a.getTargetPlayer().equals(occultiste.joueurWW()));
        verifier(visible.getRole().equals(RoleBase.VILLAGER), "Rôle vu : " + visible.getRole());
        partie.tuer(villageois.get(1), villageois.get(2));
        AnnouncementDeathEvent cachee = annonces.attendre(5, a -> a.getTargetPlayer().equals(occultiste.joueurWW())
                && a.getPlayerWW().equals(villageois.get(2).joueurWW()));
        verifier(!cachee.getRole().equals(RoleBase.VILLAGER), "Il voit un rôle sans aura obscure");
    }

    @WereWolfTest
    public void oracle(PartieTest partie) {
        partie.composition(RoleBase.ORACLE, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest oracle = partie.joueur(RoleBase.ORACLE);
        Ecoute<OracleEvent> vision = partie.ecouter(OracleEvent.class);

        partie.jour(5);
        verifier(!oracle.aUnPouvoir(), "L'Oracle agit avant le jour 6");
        partie.jour(6);
        oracle.commande("werewolf.roles.oracle.command", partie.joueur(RoleBase.WEREWOLF).nom());
        verifier(vision.attendre(5).getAura() == Aura.DARK, "Aura du loup : " + vision.recus().get(0).getAura());
    }

    @WereWolfTest
    public void pretresse(PartieTest partie) {
        partie.composition(RoleBase.PRIESTESS, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest pretresse = partie.joueur(RoleBase.PRIESTESS);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        Ecoute<PriestessEvent> vision = partie.ecouter(PriestessEvent.class);

        partie.jour(3);
        pretresse.commande("werewolf.roles.priestess.command", loup.nom());
        verifier(vision.recus().isEmpty(), "Elle a sondé un joueur trop loin");
        loup.placerPresDe(pretresse, 5);
        pretresse.commande("werewolf.roles.priestess.command", loup.nom());
        verifier(vision.attendre(5).getCamp().equals(Camp.WEREWOLF.getKey()), "Camp vu : " + vision.recus().get(0).getCamp());
        pretresse.attendreVieMax(16);
        partie.tuer(partie.joueur(RoleBase.VILLAGER), loup);
        pretresse.attendreVieMax(18);
    }

    @WereWolfTest
    public void prophetesse(PartieTest partie) {
        partie.composition(RoleBase.PROPHETESS, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest prophetesse = partie.joueur(RoleBase.PROPHETESS);
        JoueurTest change = partie.joueur(RoleBase.VILLAGER);

        partie.jour(3);
        partie.surServeur(() -> {
            change.joueurWW().getRole().addAuraModifier(new AuraModifier("test", Aura.DARK, 50, false));
            return null;
        });
        partie.jour(5);
        String message = prophetesse.attendreMessage("werewolf.roles.prophetess.list", 5);
        verifier(message.contains(change.nom()), "Liste reçue : " + message);
    }

    @WereWolfTest
    public void renard(PartieTest partie) {
        partie.composition(RoleBase.FOX, 1).composition(RoleBase.WEREWOLF, 1).timer(TimerBase.FOX_SMELL_DURATION, 2).demarrer();
        JoueurTest renard = partie.joueur(RoleBase.FOX);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        loup.placerPresDe(renard, 5);
        Ecoute<SniffEvent> flair = partie.ecouter(SniffEvent.class);

        partie.nuit(3);
        renard.attendreDemiVitesse(true);
        renard.commande("werewolf.roles.fox.command", loup.nom());
        verifier(flair.attendre(20).isWereWolf(), "Le Renard ne reconnaît pas le loup");
        partie.jour(4);
        renard.attendreDemiVitesse(false);
    }

    @WereWolfTest
    public void soeur(PartieTest partie) {
        partie.composition(RoleBase.SISTER, 2).composition(RoleBase.WEREWOLF, 1).demarrer();
        List<JoueurTest> soeurs = partie.joueurs(RoleBase.SISTER);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        Ecoute<SisterSeeNameEvent> nom = partie.ecouter(SisterSeeNameEvent.class);

        soeurs.get(0).placerPresDe(soeurs.get(1), 5);
        soeurs.get(0).attendreEffet(UniversalPotionEffectType.RESISTANCE, true);
        partie.tuer(loup, soeurs.get(0));
        soeurs.get(1).commande("werewolf.roles.sister.command_name", loup.uuid());
        verifier(nom.attendre(5).getTargetWW().equals(loup.joueurWW()), "Mauvais assassin");
    }

    @WereWolfTest
    public void temoin(PartieTest partie) {
        partie.composition(RoleBase.WITNESS, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest temoin = partie.joueur(RoleBase.WITNESS);
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);

        partie.attendre("la révélation du coupable", 30, () -> temoin.aPourCible(loup));
        partie.tuer(partie.joueur(RoleBase.VILLAGER), loup);
        temoin.attendreVieMax(16);
    }

    @WereWolfTest
    public void trappeur(PartieTest partie) {
        partie.composition(RoleBase.TRAPPER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest trappeur = partie.joueur(RoleBase.TRAPPER);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);

        verifier(!trappeur.aUnPouvoir(), "Il traque avant le lever du jour");
        partie.jour(3);
        trappeur.commande("werewolf.roles.trapper.command", cible.nom());
        verifier(trappeur.aPourCible(cible), "La cible n'est pas traquée");
        verifier(!trappeur.aUnPouvoir(), "Il peut traquer deux joueurs le même jour");
    }

    @WereWolfTest
    public void vaudouiste(PartieTest partie) {
        partie.composition(RoleBase.VAUDOUISTE, 1).composition(RoleBase.WEREWOLF, 1)
                .valeur(IntValueBase.VAUDOUISTE_PROXIMITY_REQUIRED, 3).demarrer();
        JoueurTest vaudouiste = partie.joueur(RoleBase.VAUDOUISTE);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        Ecoute<VoodooCreateDollEvent> poupee = partie.ecouter(VoodooCreateDollEvent.class);

        vaudouiste.commande("werewolf.roles.vaudouiste.vaudou_command", cible.nom());
        verifier(poupee.recus().isEmpty(), "Poupée créée sans proximité");
        cible.placerPresDe(vaudouiste, 5);
        partie.laisserPasser(5);
        vaudouiste.commande("werewolf.roles.vaudouiste.vaudou_command", cible.nom());
        poupee.attendre(5);
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), cible);
        vaudouiste.commande("werewolf.roles.vaudouiste.sacrifice_command");
        vaudouiste.attendreVieMax(18);
    }

    @WereWolfTest
    public void vieuxSage(PartieTest partie) {
        partie.composition(RoleBase.WISE_ELDER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest sage = partie.joueur(RoleBase.WISE_ELDER);
        partie.joueur(RoleBase.WEREWOLF).placerPresDe(sage, 5);
        Ecoute<WiseElderRevealAuraAmountEvent> bilan = partie.ecouter(WiseElderRevealAuraAmountEvent.class);

        partie.jour(5);
        verifier(bilan.recus().isEmpty(), "Le Vieux Sage agit avant le jour 6");
        partie.jour(6);
        partie.laisserPasser(3);
        partie.jour(8);
        verifier(bilan.attendre(5, b -> b.getDark() > 0).getDark() <= 6, "Trop d'auras obscures comptées");
    }
}
