package fr.ph1lou.werewolftestkit;

import fr.ph1lou.werewolfapi.enums.StatePlayer;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import fr.ph1lou.werewolfapi.events.werewolf.AppearInWereWolfListEvent;
import fr.ph1lou.werewolfapi.platform.bukkit.Effects;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.interfaces.IAffectedPlayers;
import fr.ph1lou.werewolfapi.role.interfaces.IPower;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import org.bukkit.util.Vector;

import java.util.Iterator;
import java.util.function.Function;

/**
 * Un joueur de la partie de test.
 */
public final class JoueurTest {

    private static final int DELAI_MESSAGE = 40;

    private final PartieTest partie;
    private final IPlayerWW playerWW;

    JoueurTest(PartieTest partie, IPlayerWW playerWW) {
        this.partie = partie;
        this.playerWW = playerWW;
    }

    public String nom() {
        return this.playerWW.getName();
    }

    public String uuid() {
        return this.playerWW.getUUID().toString();
    }

    /**
     * L'objet de l'API, à n'utiliser que dans {@link PartieTest#surServeur}.
     */
    public IPlayerWW joueurWW() {
        return this.playerWW;
    }

    /**
     * Lit une information sur le rôle, par exemple {@code joueur.role(IRole::isInfected)}.
     */
    public <T> T role(Function<IRole, T> lecture) {
        return this.partie.surServeur(() -> lecture.apply(this.playerWW.getRole()));
    }

    public boolean estEnVie() {
        return this.partie.surServeur(() -> this.playerWW.isState(StatePlayer.ALIVE));
    }

    /**
     * Vrai si c'est ce joueur que désigne l'API, par exemple dans un événement.
     */
    public boolean est(IPlayerWW autre) {
        return this.playerWW.equals(autre);
    }

    public boolean aLeRole(String cle) {
        return this.role(role -> role.isKey(cle));
    }

    public void attendreRole(String cle) {
        this.partie.attendre(this + " avec le rôle " + cle, () -> this.playerWW.getRole().isKey(cle));
    }

    public boolean estLoup() {
        return this.role(IRole::isWereWolf);
    }

    public void devientLoup() {
        this.partie.attendre("le passage de " + this + " chez les loups", () -> this.playerWW.getRole().isWereWolf());
    }

    /**
     * Faux quand ses pouvoirs ont été désactivés.
     */
    public boolean aSesPouvoirs() {
        return this.role(IRole::isAbilityEnabled);
    }

    /**
     * Vrai si ce joueur voit l'autre dans sa liste des Loups-Garous.
     */
    public boolean voitCommeLoup(JoueurTest autre) {
        AppearInWereWolfListEvent event = new AppearInWereWolfListEvent(this.playerWW, autre.playerWW);
        this.partie.declencher(event);
        return event.isAppear();
    }

    public int honneur() {
        return this.partie.surServeur(this.playerWW::getHonor);
    }

    public void changerHonneur(int difference) {
        this.partie.faire(() -> this.playerWW.modifyHonor(difference));
    }

    /**
     * Un vrai coup mortel. La victime est alors en sursis : les pouvoirs de résurrection ont une quinzaine de secondes.
     */
    public void frappe(JoueurTest victime) {
        PartieTest.verifier(victime.estEnVie(), victime + " est déjà mort");
        this.partie.attendre("le coup mortel sur " + victime, () -> {
            if (victime.playerWW.isState(StatePlayer.ALIVE)) {
                victime.joueur().setNoDamageTicks(0);
                victime.joueur().damage(1000, this.joueur());
            }
            return !victime.playerWW.isState(StatePlayer.ALIVE);
        });
    }

    /**
     * Un coup mortel dont personne ne réchappe.
     */
    public void tue(JoueurTest victime) {
        this.frappe(victime);
        victime.attendreMort();
    }

    public void attendreMort() {
        this.partie.attendre("la mort de " + this, () -> this.playerWW.isState(StatePlayer.DEATH));
    }

    public void attendreResurrection() {
        this.partie.attendre("la résurrection de " + this, () -> this.playerWW.isState(StatePlayer.ALIVE));
    }

    /**
     * Tape une commande de rôle, comme le ferait le joueur.
     *
     * @param cle       la clé de la commande. « command » suffit pour « werewolf.roles.seer.command » si le joueur est Voyante.
     * @param arguments ce qui suit la commande. Un joueur est remplacé par son nom.
     */
    public void commande(String cle, Object... arguments) {
        this.partie.faire(() -> {
            this.partie.verifierEnCours();
            StringBuilder commande = new StringBuilder("ww ").append(this.partie.jeu().translate(this.cleComplete(cle)));
            for (Object argument : arguments) {
                commande.append(' ').append(argument);
            }
            this.joueur().performCommand(commande.toString());
        });
    }

    /**
     * Une clé sans point est celle d'un texte du rôle de ce joueur.
     */
    private String cleComplete(String cle) {
        if (cle.indexOf('.') >= 0) {
            return cle;
        }
        String role = this.playerWW.getRole().getKey();
        return role.substring(0, role.lastIndexOf('.') + 1) + cle;
    }

    /**
     * Place le joueur à une distance donnée d'un autre, en l'air pour ne pas dépendre du relief.
     */
    public void placerPresDe(JoueurTest autre, double distance) {
        this.partie.faire(() -> {
            Location lieu = autre.joueur().getLocation().clone().add(distance, 0, 0);
            this.joueur().teleport(lieu);
        });
        this.partie.attendre("le déplacement de " + this, () -> {
            Location lieu = this.joueur().getLocation();
            Location cible = autre.joueur().getLocation();
            return lieu.getWorld() == cible.getWorld() && Math.abs(lieu.distance(cible) - distance) < 1;
        });
    }

    /**
     * Vitesse compte aussi le Speed 0.5 : ce n'est pas une potion, le plugin augmente la vitesse de marche.
     */
    public boolean aEffet(UniversalPotionEffectType effet) {
        return this.partie.surServeur(() -> this.joueur().hasPotionEffect(Effects.type(effet))
                || effet == UniversalPotionEffectType.SPEED && this.joueur().getWalkSpeed() > 0.21f);
    }

    public void recoit(UniversalPotionEffectType effet) {
        this.partie.attendre(this + " avec l'effet " + effet, () -> this.aEffet(effet));
    }

    public void perd(UniversalPotionEffectType effet) {
        this.partie.attendre(this + " sans l'effet " + effet, () -> !this.aEffet(effet));
    }

    /**
     * Vie maximale en demi-cœurs : 20 pour un joueur ordinaire.
     */
    public double vieMax() {
        return this.partie.surServeur(this.playerWW::getMaxHealth);
    }

    public void attendreVieMax(double attendue) {
        this.partie.attendre(this + " à " + attendue + " de vie maximale (" + this.vieMax() + " avant)",
                () -> this.playerWW.getMaxHealth() == attendue);
    }

    public double vie() {
        return this.partie.surServeur(() -> this.joueur().getHealth());
    }

    public void fixerVie(double vie) {
        this.partie.faire(() -> {
            this.joueur().setHealth(vie);
        });
    }

    public boolean aUnPouvoir() {
        return this.role(role -> ((IPower) role).hasPower());
    }

    public boolean aPourCible(JoueurTest cible) {
        return this.role(role -> ((IAffectedPlayers) role).getAffectedPlayers().contains(cible.joueurWW()));
    }

    /**
     * Inflige des dégâts sans chercher à tuer.
     */
    public void blesser(JoueurTest cible, double degats) {
        double vie = this.partie.surServeur(() -> cible.joueur().getHealth());
        // On réessaie : depuis la 1.21.4, un joueur est intouchable quelques secondes après avoir changé de monde.
        this.partie.attendre("le coup sur " + cible, () -> {
            // Il a pu se régénérer entre deux essais : le coup part toujours de la vie prévue par le test.
            cible.joueur().setHealth(vie);
            int avant = this.partie.recus(EntityDamageByEntityEvent.class).size();
            cible.joueur().setNoDamageTicks(0);
            cible.joueur().damage(degats, this.joueur());
            return this.partie.recus(EntityDamageByEntityEvent.class).size() > avant;
        });
    }

    public void mangerPommeDor() {
        this.evenement(player -> new PlayerItemConsumeEvent(player, new ItemStack(Material.GOLDEN_APPLE)));
    }

    /**
     * Prend dans l'établi l'objet qui porte ce nom, sans en poser les ingrédients.
     */
    public void fabriquer(String cleNom) {
        this.partie.faire(() -> {
            String nom = ChatColor.stripColor(this.traduire(cleNom));
            Recipe recette = null;
            for (Iterator<Recipe> recettes = Bukkit.recipeIterator(); recettes.hasNext(); ) {
                Recipe candidate = recettes.next();
                ItemStack resultat = candidate.getResult();
                if (resultat != null && resultat.hasItemMeta()
                        && nom.equals(ChatColor.stripColor(resultat.getItemMeta().getDisplayName()))) {
                    recette = candidate;
                }
            }
            if (recette == null) {
                throw new AssertionError("Aucune recette ne donne « " + nom + " »");
            }
            CraftItemEvent fabrication = new CraftItemEvent(recette, this.joueur().openWorkbench(null, true),
                    InventoryType.SlotType.RESULT, 0, ClickType.LEFT, InventoryAction.PICKUP_ALL);
            fabrication.getInventory().setResult(recette.getResult());
            Bukkit.getPluginManager().callEvent(fabrication);
            this.joueur().closeInventory();
        });
    }

    /**
     * Déclenche ce que fait un joueur qui retire son armure puis ferme son inventaire.
     */
    public void retirerArmure() {
        this.partie.faire(() -> {
            this.joueur().getInventory().setArmorContents(new ItemStack[4]);
        });
        this.evenement(player -> new InventoryCloseEvent(player.getOpenInventory()));
    }

    public void sAccroupir(boolean accroupi) {
        this.partie.faire(() -> {
            this.joueur().setSneaking(accroupi);
        });
    }

    public void cliquerSur(JoueurTest cible) {
        this.evenement(player -> new PlayerInteractEntityEvent(player, cible.joueur()));
        this.evenement(player -> new PlayerInteractAtEntityEvent(player, cible.joueur(), new Vector()));
    }

    private void evenement(Function<Player, Event> creation) {
        this.partie.faire(() -> {
            Bukkit.getPluginManager().callEvent(creation.apply(this.joueur()));
        });
    }

    /**
     * Attend un message dans le chat du joueur et rend son texte.
     *
     * @param cle la clé de traduction du message, abrégée comme dans {@link #commande}
     */
    public String attendreMessage(String cle) {
        return this.partie.messages().attendre(this.nom(), cle, this.traduire(cle), DELAI_MESSAGE);
    }

    public boolean aRecuMessage(String cle) {
        return this.partie.messages().chercher(this.nom(), this.traduire(cle)) != null;
    }

    private String traduire(String cle) {
        return this.partie.surServeur(() -> this.partie.jeu().translate(this.cleComplete(cle)));
    }

    Player joueur() {
        Player player = Bukkit.getPlayer(this.playerWW.getUUID());
        if (player == null) {
            throw new AssertionError(this.nom() + " est déconnecté");
        }
        return player;
    }

    @Override
    public String toString() {
        return this.nom();
    }
}
