package fr.ph1lou.werewolftestkit;

import fr.ph1lou.werewolfapi.enums.StatePlayer;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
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
     * Tape une commande de rôle, comme le ferait le joueur.
     *
     * @param cle       la clé de la commande, celle de l'annotation RoleCommand
     * @param arguments ce qui suit la commande
     */
    public void commande(String cle, String... arguments) {
        this.partie.surServeur(() -> {
            this.partie.verifierEnCours();
            StringBuilder commande = new StringBuilder("ww ").append(this.partie.jeu().translate(cle));
            for (String argument : arguments) {
                commande.append(' ').append(argument);
            }
            this.joueur().performCommand(commande.toString());
            return null;
        });
    }

    /**
     * Place le joueur à une distance donnée d'un autre, en l'air pour ne pas dépendre du relief.
     */
    public void placerPresDe(JoueurTest autre, double distance) {
        this.partie.surServeur(() -> {
            Location lieu = autre.joueur().getLocation().clone().add(distance, 0, 0);
            this.joueur().teleport(lieu);
            return null;
        });
        this.partie.attendre("le déplacement de " + this, 10, () -> {
            Location lieu = this.joueur().getLocation();
            Location cible = autre.joueur().getLocation();
            return lieu.getWorld() == cible.getWorld() && Math.abs(lieu.distance(cible) - distance) < 1;
        });
    }

    public boolean aEffet(UniversalPotionEffectType effet) {
        return this.partie.surServeur(() -> this.joueur().hasPotionEffect(effet.getPotionEffectType()));
    }

    /**
     * Le Speed 0.5 n'est pas une potion : le plugin augmente la vitesse de marche.
     */
    public void attendreDemiVitesse(boolean presente) {
        this.partie.attendre(this + (presente ? " reçoit " : " perd ") + "Speed 0.5", 10,
                () -> this.joueur().getWalkSpeed() > 0.21f == presente);
    }

    public void attendreEffet(UniversalPotionEffectType effet, boolean present) {
        this.partie.attendre(this + (present ? " reçoit " : " perd ") + effet, 10, () -> this.aEffet(effet) == present);
    }

    /**
     * Vie maximale en demi-cœurs : 20 pour un joueur ordinaire.
     */
    public double vieMax() {
        return this.partie.surServeur(this.playerWW::getMaxHealth);
    }

    public void attendreVieMax(double attendue) {
        this.partie.attendre(this + " à " + attendue + " de vie maximale (" + this.vieMax() + " avant)", 10,
                () -> this.playerWW.getMaxHealth() == attendue);
    }

    public double vie() {
        return this.partie.surServeur(() -> this.joueur().getHealth());
    }

    public void fixerVie(double vie) {
        this.partie.surServeur(() -> {
            this.joueur().setHealth(vie);
            return null;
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
        this.partie.surServeur(() -> {
            cible.joueur().setNoDamageTicks(0);
            cible.joueur().damage(degats, this.joueur());
            return null;
        });
    }

    public void mangerPommeDor() {
        this.evenement(player -> new PlayerItemConsumeEvent(player, new ItemStack(Material.GOLDEN_APPLE)));
    }

    /**
     * Prend dans l'établi l'objet qui porte ce nom, sans en poser les ingrédients.
     */
    public void fabriquer(String cleNom) {
        this.partie.surServeur(() -> {
            String nom = ChatColor.stripColor(this.partie.jeu().translate(cleNom));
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
            return null;
        });
    }

    /**
     * Déclenche ce que fait un joueur qui retire son armure puis ferme son inventaire.
     */
    public void retirerArmure() {
        this.partie.surServeur(() -> {
            this.joueur().getInventory().setArmorContents(new ItemStack[4]);
            return null;
        });
        this.evenement(player -> new InventoryCloseEvent(player.getOpenInventory()));
    }

    public void sAccroupir(boolean accroupi) {
        this.partie.surServeur(() -> {
            this.joueur().setSneaking(accroupi);
            return null;
        });
    }

    public void cliquerSur(JoueurTest cible) {
        this.evenement(player -> new PlayerInteractEntityEvent(player, cible.joueur()));
        this.evenement(player -> new PlayerInteractAtEntityEvent(player, cible.joueur(), new Vector()));
    }

    private void evenement(Function<Player, Event> creation) {
        this.partie.surServeur(() -> {
            Bukkit.getPluginManager().callEvent(creation.apply(this.joueur()));
            return null;
        });
    }

    /**
     * Attend un message dans le chat du joueur et rend son texte.
     *
     * @param cle la clé de traduction du message
     */
    public String attendreMessage(String cle, int secondes) {
        return this.partie.messages().attendre(this.nom(), cle, this.partie.surServeur(() -> this.partie.jeu().translate(cle)), secondes);
    }

    public boolean aRecuMessage(String cle) {
        return this.partie.messages().chercher(this.nom(), this.partie.surServeur(() -> this.partie.jeu().translate(cle))) != null;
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
