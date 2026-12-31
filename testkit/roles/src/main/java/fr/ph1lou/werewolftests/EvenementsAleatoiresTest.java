package fr.ph1lou.werewolftests;

import fr.ph1lou.werewolfapi.basekeys.ConfigBase;
import fr.ph1lou.werewolfapi.basekeys.EventBase;
import fr.ph1lou.werewolfapi.basekeys.IntValueBase;
import fr.ph1lou.werewolfapi.basekeys.RoleBase;
import fr.ph1lou.werewolfapi.basekeys.TimerBase;
import fr.ph1lou.werewolfapi.enums.Camp;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.events.buildings.UrnVote1StartEvent;
import fr.ph1lou.werewolfapi.events.buildings.UrnVote3StartEvent;
import fr.ph1lou.werewolfapi.events.game.day_cycle.NightEvent;
import fr.ph1lou.werewolfapi.events.game.life_cycle.AnnouncementDeathEvent;
import fr.ph1lou.werewolfapi.events.game.life_cycle.FinalDeathEvent;
import fr.ph1lou.werewolfapi.events.game.life_cycle.ThirdDeathEvent;
import fr.ph1lou.werewolfapi.events.game.vote.VoteResultEvent;
import fr.ph1lou.werewolfapi.events.lovers.RevealLoversEvent;
import fr.ph1lou.werewolfapi.events.random_events.AmnesicEvent;
import fr.ph1lou.werewolfapi.events.random_events.BearingRitualEvent;
import fr.ph1lou.werewolfapi.events.random_events.BloodMoonEvent;
import fr.ph1lou.werewolfapi.events.random_events.DiscordEvent;
import fr.ph1lou.werewolfapi.events.random_events.DrunkenWereWolfEvent;
import fr.ph1lou.werewolfapi.events.random_events.ExposedEvent;
import fr.ph1lou.werewolfapi.events.random_events.GodMiracleEvent;
import fr.ph1lou.werewolfapi.events.random_events.GriGriSpawnEvent;
import fr.ph1lou.werewolfapi.events.random_events.IncompleteListEvent;
import fr.ph1lou.werewolfapi.events.random_events.InfectionRandomEvent;
import fr.ph1lou.werewolfapi.events.random_events.LootBoxEvent;
import fr.ph1lou.werewolfapi.events.random_events.MysanthropeSisterEvent;
import fr.ph1lou.werewolfapi.events.random_events.NightAssemblyEndEvent;
import fr.ph1lou.werewolfapi.events.random_events.PutrefactionEvent;
import fr.ph1lou.werewolfapi.events.random_events.RumorsEvent;
import fr.ph1lou.werewolfapi.events.random_events.RumorsWriteEvent;
import fr.ph1lou.werewolfapi.events.random_events.SwapEvent;
import fr.ph1lou.werewolfapi.events.random_events.TroupleEvent;
import fr.ph1lou.werewolfapi.events.roles.bear_trainer.GrowlEvent;
import fr.ph1lou.werewolfapi.events.roles.infect_father_of_the_wolves.CorruptionCompleteEvent;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import fr.ph1lou.werewolftestkit.Ecoute;
import fr.ph1lou.werewolftestkit.JoueurTest;
import fr.ph1lou.werewolftestkit.PartieTest;
import fr.ph1lou.werewolftestkit.WereWolfTest;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;

import static fr.ph1lou.werewolftestkit.PartieTest.verifier;

/**
 * Événements aléatoires, chacun activé seul.
 */
public class EvenementsAleatoiresTest {

    private static final long GRAINE_FAIBLE = 174433; // trois premiers tirages sous 0,1, les cinq suivants sous 0,4
    private static final long GRAINE_INFIME = 5152; // premier nextDouble() : 0,0033
    private static final long GRAINE_VRAIE = 0; // premier nextBoolean() : true

    private static String cle(String evenement, String reste) {
        return "werewolf.random_events." + evenement + "." + reste;
    }

    @WereWolfTest
    public void amnesie(PartieTest partie) {
        Ecoute<AmnesicEvent> choix = partie.ecouter(AmnesicEvent.class);
        partie.evenementAleatoire(EventBase.AMNESIC).composition(RoleBase.WEREWOLF, 1).demarrer();
        IPlayerWW amnesiqueWW = choix.attendre(30).getPlayerWW();
        JoueurTest amnesique = partie.joueurs().stream().filter(j -> j.joueurWW().equals(amnesiqueWW)).findFirst().get();
        verifier(!amnesique.role(IRole::isWereWolf), "Il est déjà loup");
        partie.joueur(RoleBase.WEREWOLF).blesser(amnesique, 1);
        partie.attendre("son retour chez les loups", 5, () -> amnesique.joueurWW().getRole().isWereWolf());
    }

    @WereWolfTest
    public void auroreBoreale(PartieTest partie) {
        partie.evenementAleatoire(cle("aurora_borealis", "name")).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest temoin = partie.joueur(RoleBase.VILLAGER);
        partie.declencher(new VoteResultEvent(temoin.joueurWW()));
        temoin.attendreMessage(cle("aurora_borealis", "message"), 10);
        temoin.attendreMessage(cle("aurora_borealis", "pair"), 5);
    }

    @WereWolfTest
    public void rituelDuPorteur(PartieTest partie) {
        Ecoute<BearingRitualEvent> debut = partie.ecouter(BearingRitualEvent.class);
        partie.evenementAleatoire(EventBase.BEARING_RITUAL).timer(cle("bearing_ritual", "timer_start"), 2)
                .timer(cle("bearing_ritual", "period"), 0).composition(RoleBase.WEREWOLF, 1).demarrer();
        debut.attendre(20);
        partie.joueur(RoleBase.VILLAGER).attendreMessage(cle("bearing_ritual", "message"), 5);
    }

    @WereWolfTest
    public void luneDeSang(PartieTest partie) {
        partie.evenementAleatoire(EventBase.BLOOD_MOON).valeur(cle("blood_moon", "count"), 3).composition(RoleBase.WEREWOLF, 1).demarrer();
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<BloodMoonEvent> lune = partie.ecouter(BloodMoonEvent.class);
        Ecoute<AnnouncementDeathEvent> annonces = partie.ecouter(AnnouncementDeathEvent.class);
        partie.nuit(3);
        lune.attendre(5);
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), villageois.get(0));
        verifier(!annonces.recus().isEmpty() && annonces.recus().stream().allMatch(AnnouncementDeathEvent::isCancelled),
                "La mort est annoncée pendant la nuit");
        partie.jour(4);
        villageois.get(1).attendreMessage(cle("blood_moon", "end"), 5);
        verifier(villageois.get(1).attendreMessage("werewolf.announcement.death_message", 5).contains(villageois.get(0).nom()),
                "La mort n'est pas annoncée au lever du jour");
    }

    @WereWolfTest
    public void feuDeCamp(PartieTest partie) {
        partie.evenementAleatoire(cle("campfire", "name")).option(ConfigBase.URN_VOTE, true).option(ConfigBase.BUILDINGS, true)
                .composition(RoleBase.WEREWOLF, 1).demarrer();
        partie.declencher(new UrnVote3StartEvent());
        partie.joueur(RoleBase.VILLAGER).attendreMessage(cle("campfire", "message"), 5);
    }

    @WereWolfTest
    public void coupleAleatoire(PartieTest partie) {
        partie.evenementAleatoire(EventBase.CUPID_INDECISIVE).composition(RoleBase.CUPID, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest cupidon = partie.joueur(RoleBase.CUPID);
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<RevealLoversEvent> annonce = partie.ecouter(RevealLoversEvent.class);
        cupidon.commande("werewolf.roles.cupid.command", villageois.get(0).nom(), villageois.get(1).nom());
        verifier(cupidon.aUnPouvoir(), "Cupidon a choisi le couple");
        verifier(annonce.attendre(30).getLovers().size() == 1, "Aucun couple n'a été tiré au sort");
    }

    @WereWolfTest
    public void cupidonRancunier(PartieTest partie) {
        partie.evenementAleatoire(EventBase.CUPID_RANCUNIER).composition(RoleBase.CUPID, 1).composition(RoleBase.WEREWOLF, 1)
                .timer(TimerBase.LOVER_DURATION, 10).demarrer();
        JoueurTest cupidon = partie.joueur(RoleBase.CUPID);
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<RevealLoversEvent> annonce = partie.ecouter(RevealLoversEvent.class);
        cupidon.commande("werewolf.roles.cupid.command", villageois.get(0).nom(), villageois.get(1).nom());
        annonce.attendre(30);
        partie.jour(9);
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), villageois.get(0));
        partie.attendre("la vengeance de Cupidon", 10, () -> cupidon.joueurWW().getRole().isSolitary());
    }

    @WereWolfTest
    public void zizanie(PartieTest partie) {
        Ecoute<DiscordEvent> debut = partie.ecouter(DiscordEvent.class);
        partie.evenementAleatoire(EventBase.DISCORD).timer(cle("discord", "timer_start"), 3).timer(cle("discord", "period"), 0)
                .composition(RoleBase.WEREWOLF, 1).composition(RoleBase.ASSASSIN, 1).demarrer();
        verifier(debut.attendre(20).getPlayerWWs().size() == 3, "Trois joueurs doivent changer de camp");
        partie.attendre("le loup solitaire", 5, () -> partie.joueur(RoleBase.WEREWOLF).role(IRole::isSolitary));
        verifier(partie.joueur(RoleBase.ASSASSIN).role(role -> role.isCamp(Camp.VILLAGER)), "Le solitaire n'a pas rejoint le Village");
        verifier(partie.joueurs(RoleBase.VILLAGER).stream().filter(j -> j.role(IRole::isWereWolf)).count() == 1,
                "Aucun villageois n'a rejoint les loups");
    }

    @WereWolfTest
    public void loupBourre(PartieTest partie) {
        Ecoute<DrunkenWereWolfEvent> choix = partie.ecouter(DrunkenWereWolfEvent.class);
        partie.evenementAleatoire(EventBase.DRUNKEN_WEREWOLF).composition(RoleBase.WEREWOLF, 2).demarrer();
        IPlayerWW bourreWW = choix.attendre(30).getPlayerWW();
        List<JoueurTest> joueurs = partie.joueurs();
        JoueurTest bourre = joueurs.stream().filter(j -> j.joueurWW().equals(bourreWW)).findFirst().get();
        long vus = joueurs.stream().filter(j -> partie.voitCommeLoup(bourre, j)).count();
        verifier(vus == 2, "Sa liste contient " + vus + " joueurs au lieu de 2");
    }

    @WereWolfTest(joueurs = 6)
    public void expose(PartieTest partie) {
        Ecoute<ExposedEvent> annonce = partie.ecouter(ExposedEvent.class);
        partie.evenementAleatoire(EventBase.EXPOSED).timer(cle("exposed", "timer_start_1"), 3).timer(cle("exposed", "period"), 0)
                .composition(RoleBase.WEREWOLF, 1).composition(RoleBase.ASSASSIN, 1).composition(RoleBase.SEER, 1)
                .composition(RoleBase.HUNTER, 1).composition(RoleBase.FOX, 1).demarrer();
        ExposedEvent expose = annonce.attendre(20);
        verifier(expose.getRoles().size() == 4, expose.getRoles().size() + " rôles affichés au lieu de 4");
        verifier(expose.getRoles().contains(expose.getPlayerWW()), "Le vrai rôle n'est pas dans la liste");
        long village = partie.surServeur(() -> expose.getRoles().stream().filter(p -> p.getRole().isCamp(Camp.VILLAGER)).count());
        verifier(village >= 2, village + " rôle(s) du Village au lieu de 2 au moins");
    }

    @WereWolfTest(joueurs = 6)
    public void exposeInverse(PartieTest partie) {
        partie.evenementAleatoire(cle("reverse_exposed", "name")).timer(cle("reverse_exposed", "timer_start"), 3)
                .timer(cle("reverse_exposed", "period"), 0).composition(RoleBase.WEREWOLF, 1).demarrer();
        List<JoueurTest> joueurs = partie.joueurs();
        String message = joueurs.get(0).attendreMessage(cle("reverse_exposed", "message"), 20);
        long cites = joueurs.stream().filter(j -> message.contains(j.nom())).count();
        verifier(cites == 5, cites + " joueurs cités au lieu de 5");
    }

    @WereWolfTest
    public void miracle(PartieTest partie) {
        partie.evenementAleatoire(EventBase.GOD_MIRACLE).fixerHasard(ThirdDeathEvent.class, GRAINE_FAIBLE)
                .composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        Ecoute<GodMiracleEvent> miracle = partie.ecouter(GodMiracleEvent.class);
        partie.frapper(partie.joueur(RoleBase.WEREWOLF), victime);
        miracle.attendre(20);
        partie.attendre("la résurrection", 5, victime::estEnVie);
    }

    @WereWolfTest
    public void grigriDImmunite(PartieTest partie) {
        partie.evenementAleatoire(EventBase.GRI_GRI_IMMUNITY).option(ConfigBase.URN_VOTE, true).option(ConfigBase.BUILDINGS, true)
                .composition(RoleBase.WEREWOLF, 1).demarrer();
        partie.declencher(new GriGriSpawnEvent());
        partie.declencher(new UrnVote1StartEvent()); // les bureaux de vote sont cachés avant le premier vote
        partie.joueur(RoleBase.VILLAGER).attendreMessage(cle("gri_gri_immunity", "appeared"), 5);
    }

    @WereWolfTest
    public void oursMalLeche(PartieTest partie) {
        partie.evenementAleatoire(cle("grumpy_bear", "name")).composition(RoleBase.BEAR_TRAINER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        partie.joueur(RoleBase.WEREWOLF).placerPresDe(partie.joueur(RoleBase.BEAR_TRAINER), 10);
        Ecoute<GrowlEvent> grognement = partie.ecouter(GrowlEvent.class);
        partie.jour(3);
        int nombre = grognement.attendre(5).getPlayerWWS().size();
        verifier(nombre == 0 || nombre == 2, "L'ours grogne " + nombre + " fois pour un loup");
    }

    @WereWolfTest
    public void listeIncomplete(PartieTest partie) {
        Ecoute<IncompleteListEvent> debut = partie.ecouter(IncompleteListEvent.class);
        partie.evenementAleatoire(EventBase.INCOMPLETE_LIST).composition(RoleBase.WEREWOLF, 3).demarrer();
        debut.attendre(30);
        List<JoueurTest> loups = partie.joueurs(RoleBase.WEREWOLF);
        long vus = loups.stream().filter(j -> partie.voitCommeLoup(loups.get(0), j)).count();
        verifier(vus < 3, "Le loup connaît toute la meute");
    }

    @WereWolfTest
    public void infection(PartieTest partie) {
        Ecoute<InfectionRandomEvent> debut = partie.ecouter(InfectionRandomEvent.class);
        partie.evenementAleatoire(EventBase.INFECTION).timer(cle("infection", "timer_start"), 3).timer(cle("infection", "period"), 0)
                .composition(RoleBase.WEREWOLF, 1).demarrer();
        IPlayerWW infecte = debut.attendre(20).getPlayerWW();
        partie.attendre("l'infection", 5, () -> infecte.getRole().isWereWolf());
    }

    @WereWolfTest
    public void coffresAuxTresors(PartieTest partie) {
        partie.evenementAleatoire(EventBase.LOOT_BOX).fixerHasard(FinalDeathEvent.class, GRAINE_FAIBLE)
                .composition(RoleBase.WEREWOLF, 1).demarrer();
        Ecoute<LootBoxEvent> coffres = partie.ecouter(LootBoxEvent.class);
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), partie.joueur(RoleBase.VILLAGER));
        verifier(coffres.attendre(5).getChestNumbers() >= 2, "Moins de deux coffres");
    }

    @WereWolfTest
    public void coupDeFoudre(PartieTest partie) {
        partie.evenementAleatoire(EventBase.LOVE_AT_FIRST_SIGHT).composition(RoleBase.CUPID, 1).composition(RoleBase.WEREWOLF, 1)
                .timer(TimerBase.LOVER_DURATION, 10).demarrer();
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<RevealLoversEvent> annonce = partie.ecouter(RevealLoversEvent.class);
        partie.joueur(RoleBase.CUPID).commande("werewolf.roles.cupid.command", villageois.get(0).nom(), villageois.get(1).nom());
        annonce.attendre(30);
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), villageois.get(0));
        partie.laisserPasser(3);
        verifier(villageois.get(1).estEnVie(), "Mort d'un amoureux jamais rencontré");
    }

    @WereWolfTest
    public void soeurMisanthrope(PartieTest partie) {
        Ecoute<MysanthropeSisterEvent> choix = partie.ecouter(MysanthropeSisterEvent.class);
        partie.evenementAleatoire(EventBase.SISTER_MISANTHROPE).composition(RoleBase.SISTER, 2).composition(RoleBase.WEREWOLF, 1).demarrer();
        IPlayerWW soeurWW = choix.attendre(30).getPlayerWW();
        JoueurTest soeur = partie.joueurs().stream().filter(j -> j.joueurWW().equals(soeurWW)).findFirst().get();
        partie.attendre("son passage chez les loups", 5, () -> soeur.joueurWW().getRole().isWereWolf());
        verifier(!partie.voitCommeLoup(partie.joueur(RoleBase.WEREWOLF), soeur), "Les loups la connaissent");
    }

    @WereWolfTest
    public void assembleeNocturne(PartieTest partie) {
        partie.evenementAleatoire(EventBase.NIGHT_ASSEMBLY).fixerHasard(NightEvent.class, GRAINE_VRAIE)
                .composition(RoleBase.WEREWOLF, 2).demarrer();
        List<JoueurTest> loups = partie.joueurs(RoleBase.WEREWOLF);
        JoueurTest cible = partie.joueur(RoleBase.VILLAGER);
        partie.nuit(3);
        partie.laisserPasser(1);
        verifier(!loups.get(0).aRecuMessage(cle("night_assembly", "announce")), "L'assemblée a lieu avant l'épisode 3");
        partie.nuit(5);
        loups.get(0).attendreMessage(cle("night_assembly", "announce"), 5);
        loups.get(0).commande(cle("night_assembly", "command"), cible.nom());
        partie.declencher(new NightAssemblyEndEvent(new HashSet<>(Collections.singleton(loups.get(0).joueurWW()))));
        verifier(loups.get(0).joueurWW().getHonor() == -1, "Honneur du votant : " + loups.get(0).joueurWW().getHonor());
        verifier(loups.get(1).joueurWW().getHonor() == 1, "Honneur du non-votant : " + loups.get(1).joueurWW().getHonor());
        partie.jour(6);
        cible.attendreEffet(UniversalPotionEffectType.WEAKNESS, true);
        partie.jour(7);
        cible.attendreEffet(UniversalPotionEffectType.WEAKNESS, false);
    }

    @WereWolfTest
    public void pasTousVillageois(PartieTest partie) {
        partie.evenementAleatoire(cle("not_all_villagers", "name")).fixerHasard(AnnouncementDeathEvent.class, GRAINE_FAIBLE)
                .composition(RoleBase.SEER, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        Ecoute<AnnouncementDeathEvent> annonces = partie.ecouter(AnnouncementDeathEvent.class);
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), partie.joueur(RoleBase.SEER));
        verifier(annonces.attendre(5).getRole().equals(RoleBase.VILLAGER), "Rôle annoncé : " + annonces.recus().get(0).getRole());
    }

    @WereWolfTest
    public void pasTousLoups(PartieTest partie) {
        partie.evenementAleatoire(EventBase.NOT_ALL_WEREWOLFS).fixerHasard(AnnouncementDeathEvent.class, GRAINE_FAIBLE)
                .composition(RoleBase.NAUGHTY_LITTLE_WOLF, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        Ecoute<AnnouncementDeathEvent> annonces = partie.ecouter(AnnouncementDeathEvent.class);
        partie.tuer(partie.joueur(RoleBase.VILLAGER), partie.joueur(RoleBase.NAUGHTY_LITTLE_WOLF));
        verifier(annonces.attendre(5).getRole().equals(RoleBase.WEREWOLF), "Rôle annoncé : " + annonces.recus().get(0).getRole());
    }

    @WereWolfTest
    public void putrefaction(PartieTest partie) {
        Ecoute<PutrefactionEvent> debut = partie.ecouter(PutrefactionEvent.class);
        partie.evenementAleatoire(EventBase.PUTREFACTION).timer(cle("putrefaction", "timer_start"), 3)
                .timer(cle("putrefaction", "period"), 0).composition(RoleBase.WEREWOLF, 1).demarrer();
        debut.attendre(20);
        partie.joueur(RoleBase.VILLAGER).attendreMessage(cle("putrefaction", "message"), 5);
    }

    @WereWolfTest
    public void rumeurs(PartieTest partie) {
        Ecoute<RumorsEvent> debut = partie.ecouter(RumorsEvent.class);
        partie.evenementAleatoire(EventBase.RUMORS).timer(cle("rumors", "timer_start"), 3).timer(cle("rumors", "period"), 0)
                .composition(RoleBase.WEREWOLF, 1).demarrer();
        debut.attendre(20);
        JoueurTest auteur = partie.joueur(RoleBase.VILLAGER);
        Ecoute<RumorsWriteEvent> ecrits = partie.ecouter(RumorsWriteEvent.class);
        auteur.commande(cle("rumors", "command"), "bruitdecouloir");
        verifier(ecrits.attendre(5).getMessage().contains("bruitdecouloir"), "La rumeur n'est pas enregistrée");
        partie.joueur(RoleBase.WEREWOLF).attendreMessage(cle("rumors", "rumors_announcement"), 30);
    }

    @WereWolfTest
    public void echangeDeRoles(PartieTest partie) {
        Ecoute<SwapEvent> echange = partie.ecouter(SwapEvent.class);
        partie.evenementAleatoire(EventBase.SWAP).composition(RoleBase.WEREWOLF, 1).composition(RoleBase.SEER, 1)
                .composition(RoleBase.HUNTER, 1).composition(RoleBase.FOX, 1).composition(RoleBase.WITCH, 1)
                .timer(TimerBase.WEREWOLF_LIST, 8).timer(TimerBase.LOVER_DURATION, 8).demarrer();
        SwapEvent swap = echange.attendre(30);
        partie.joueur(RoleBase.SEER).attendreMessage(cle("swap", "message"), 5);
        verifier(partie.surServeur(() -> swap.getPlayerWW1().getRole().getPlayerWW().equals(swap.getPlayerWW1())),
                "Le rôle échangé appartient encore à l'autre joueur");
    }

    @WereWolfTest
    public void pierresTombales(PartieTest partie) {
        partie.evenementAleatoire(cle("tombstones", "name")).composition(RoleBase.WEREWOLF, 1).demarrer();
        List<JoueurTest> villageois = partie.joueurs(RoleBase.VILLAGER);
        Ecoute<AnnouncementDeathEvent> annonces = partie.ecouter(AnnouncementDeathEvent.class);
        partie.tuer(partie.joueur(RoleBase.WEREWOLF), villageois.get(0));
        verifier(!annonces.recus().isEmpty() && annonces.recus().stream().allMatch(AnnouncementDeathEvent::isCancelled), "La mort est annoncée");
    }

    @WereWolfTest
    public void trouple(PartieTest partie) {
        Ecoute<TroupleEvent> choix = partie.ecouter(TroupleEvent.class);
        partie.evenementAleatoire(EventBase.TRIPLE).fixerHasard(RevealLoversEvent.class, GRAINE_INFIME)
                .composition(RoleBase.CUPID, 1).composition(RoleBase.WEREWOLF, 1).demarrer();
        IPlayerWW troisieme = choix.attendre(40).getPlayerWW();
        partie.attendre("un couple à trois", 5, () -> troisieme.getLovers().stream().anyMatch(couple -> couple.getLovers().size() == 3));
    }

    @WereWolfTest
    public void vaccination(PartieTest partie) {
        Ecoute<CorruptionCompleteEvent> corruption = partie.ecouter(CorruptionCompleteEvent.class);
        partie.evenementAleatoire(EventBase.VACCINATION).composition(RoleBase.INFECT, 1)
                .valeur(IntValueBase.INFECT_CORRUPTION_TIME, 1).valeur(IntValueBase.INFECT_CORRUPTION_DISTANCE, 1000).demarrer();
        corruption.attendre(20);
        JoueurTest infect = partie.joueur(RoleBase.INFECT);
        JoueurTest victime = partie.joueur(RoleBase.VILLAGER);
        partie.frapper(infect, victime);
        infect.commande("werewolf.roles.infect_father_of_the_wolves.command", victime.uuid());
        verifier(victime.estEnVie(), "Le vacciné n'est pas ressuscité");
        verifier(!victime.role(IRole::isWereWolf), "Le vacciné a rejoint les loups");
        verifier(partie.voitCommeLoup(infect, victime), "Les loups savent que l'infection a échoué");
    }

    @WereWolfTest
    public void pucesDeLoups(PartieTest partie) {
        partie.evenementAleatoire(EventBase.WOLF_FLEAS).timer(cle("wolf_fleas", "timer_start"), 12).timer(cle("wolf_fleas", "period"), 0)
                .timer(cle("wolf_fleas", "duration"), 3).composition(RoleBase.WEREWOLF, 1).demarrer();
        JoueurTest loup = partie.joueur(RoleBase.WEREWOLF);
        JoueurTest villageois = partie.joueur(RoleBase.VILLAGER);
        villageois.placerPresDe(loup, 5);
        loup.attendreMessage(cle("wolf_fleas", "werewolf_message"), 20);
        villageois.attendreMessage(cle("wolf_fleas", "target_message"), 15);
    }
}
