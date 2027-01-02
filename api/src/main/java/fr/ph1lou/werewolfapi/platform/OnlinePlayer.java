package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.enums.Sound;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.enums.UniversalParticle;
import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

/**
 * Un joueur connecté, qu'il participe à la partie ou non (spectateur, hôte, modérateur).
 *
 * <p>Pour un participant, préférer {@link fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW} : ses messages, ses soins
 * et ses téléportations sont gardés si le joueur est déconnecté. Ne pas garder un {@code OnlinePlayer} d'un événement
 * à l'autre : garder son UUID et le redemander à {@link GameServer#getPlayer(UUID)}.</p>
 */
public interface OnlinePlayer {

    UUID getUniqueId();

    String getName();

    void sendMessage(@NotNull String message);

    void sendMessage(@NotNull ChatMessage message);

    /**
     * Envoie un message dont le nom d'un joueur est souligné et affiche un texte au survol.
     *
     * @param playerName la partie du message qui réagit au survol
     */
    void sendMessage(@NotNull String message, @NotNull String playerName, @Nullable String hover);

    void sendTitle(@Nullable String title, @Nullable String subtitle, int fadeIn, int stay, int fadeOut);

    void sendActionBar(@NotNull String message);

    void playSound(@NotNull Sound sound);

    void kick(@NotNull String reason);

    /**
     * Exécute une commande à la place du joueur.
     *
     * @param command la commande, sans son /
     */
    boolean performCommand(@NotNull String command);

    boolean isOp();

    boolean hasPermission(@NotNull String permission);

    @NotNull
    Position getPosition();

    /**
     * @return la position des yeux, qui dépend de la posture (accroupi, à la nage…)
     */
    @NotNull
    Position getEyePosition();

    @NotNull
    GameWorld getWorld();

    /**
     * Téléporte immédiatement le joueur, en chargeant la destination si besoin. Pour un participant, préférer
     * {@link fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW#teleport(Position)}, qui ne bloque pas le serveur.
     */
    void teleport(@NotNull Position position);

    void setCompassTarget(@NotNull Position position);

    boolean isSneaking();

    boolean isOnGround();

    PlayerMode getMode();

    void setMode(@NotNull PlayerMode mode);

    double getHealth();

    void setHealth(double health);

    double getMaxHealth();

    /**
     * Inflige des dégâts sans auteur : ils passent par les événements de dégâts et l'armure.
     */
    void damage(double amount);

    int getFoodLevel();

    void setFoodLevel(int foodLevel);

    void setSaturation(float saturation);

    void setFireTicks(int ticks);

    boolean hasPotionEffect(@NotNull UniversalPotionEffectType type);

    /**
     * @return l'amplificateur de l'effet (0 pour le niveau I), ou -1 si le joueur ne l'a pas
     */
    int getPotionAmplifier(@NotNull UniversalPotionEffectType type);

    /**
     * Donne un effet sans particules. Pour un effet donné par un rôle, utiliser
     * {@link fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW#addPotionModifier}, qui gère les cumuls.
     *
     * @param duration  en ticks
     * @param amplifier 0 pour le niveau I
     */
    void addPotionEffect(@NotNull UniversalPotionEffectType type, int duration, int amplifier);

    void removePotionEffect(@NotNull UniversalPotionEffectType type);

    /**
     * Retire des cœurs d'absorption, sans descendre sous zéro.
     */
    void removeAbsorptionHealth(double health);

    /**
     * @return true si le joueur porte au moins une pièce d'armure
     */
    boolean isWearingArmor();

    /**
     * @param slot 0 à 8 pour la barre d'action, 9 à 35 pour le sac, 36 à 39 pour l'armure, des bottes au casque
     * @return l'item, ou null si l'emplacement est vide
     */
    @Nullable
    GameItem getItem(int slot);

    void setItem(int slot, @Nullable GameItem item);

    /**
     * Ajoute l'item dans le sac. Il est perdu si le sac est plein : pour un participant, préférer
     * {@link fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW#addItem}, qui le pose alors au sol.
     */
    void giveItem(@NotNull GameItem item);

    /**
     * @return le nombre total d'items de ce type que porte le joueur
     */
    int countItems(@NotNull UniversalMaterial material);

    void clearInventory();

    /**
     * @return true si l'item en main principale est de l'un de ces types
     */
    boolean isHolding(@NotNull UniversalMaterial... materials);

    /**
     * @return true si l'item en main principale est l'outil qui permet de récolter ce minerai, ce sable ou ce gravier
     */
    boolean canHarvest(@NotNull GameBlock block);

    void closeInventory();

    /**
     * Affiche des particules que ce joueur est seul à voir. Sans effet si la particule n'existe pas sur cette version.
     */
    void showParticle(@NotNull UniversalParticle particle, @NotNull Position position, int count,
                      double offsetX, double offsetY, double offsetZ, double speed);

    void showColoredParticle(@NotNull Position position, @NotNull ParticleColor color);

    /**
     * @param count  nombre de particules
     * @param spread écart horizontal maximal, en blocs
     * @param size   taille des particules (ignorée avant la 1.13)
     */
    void showColoredParticle(@NotNull Position position, @NotNull ParticleColor color, int count, double spread, float size);

    /**
     * Affiche les flammes d'un générateur de monstres, que ce joueur est seul à voir.
     */
    void showFlames(@NotNull Position position);

    /**
     * Joue l'animation et le son d'un bloc cassé, pour ce joueur seulement.
     */
    void showBlockBreak(@NotNull Position position, @NotNull UniversalMaterial material);

    void setMaxHealth(double maxHealth);

    /**
     * Ajoute des cœurs jaunes.
     */
    void addAbsorptionHealth(double health);

    /**
     * Remet les niveaux et la barre d'expérience à zéro.
     */
    void resetExperience();

    /**
     * @param speed 0.2 pour un joueur ordinaire
     */
    void setWalkSpeed(float speed);

    float getSaturation();

    /**
     * Comme {@link #addPotionEffect}, avec les particules.
     */
    void addPotionEffectWithParticles(@NotNull UniversalPotionEffectType type, int duration, int amplifier);

    /**
     * Comme {@link #addPotionEffect}, sans l'icône quand la version du serveur le permet.
     */
    void addPotionEffectWithoutIcon(@NotNull UniversalPotionEffectType type, int duration, int amplifier);

    /**
     * Retire tous les effets, même ceux que l'API ne connaît pas.
     */
    void clearPotionEffects();

    /**
     * Fait réapparaître un joueur mort sans attendre qu'il clique.
     */
    void respawn();

    /**
     * @return les items de l'inventaire, de l'armure et de la main secondaire, sans les cases vides
     */
    List<GameItem> getItems();

    void clearArmor();

    /**
     * Donne l'item, ou le pose au sol si l'inventaire est plein.
     */
    void giveOrDropItem(@NotNull GameItem item);

    /**
     * Retire tous les items identiques à celui-ci, quantité comprise.
     */
    void removeItem(@NotNull GameItem item);

    /**
     * Retire un exemplaire de l'item de la main qui le tient.
     *
     * @return faux si aucune main ne le tient
     */
    boolean takeFromHand(@NotNull GameItem item);

    boolean isAllowedToFly();

    void setAllowedToFly(boolean allowed);

    boolean isFlying();

    void setFlying(boolean flying);

    /**
     * Projette le joueur dans la direction de son regard.
     */
    void launch(double horizontalSpeed, double verticalSpeed);
}
