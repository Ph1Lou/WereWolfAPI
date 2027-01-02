package fr.ph1lou.werewolfapi.platform;

import org.jetbrains.annotations.NotNull;

/**
 * Un monde du serveur. Deux instances sont égales si elles désignent le même monde.
 */
public interface GameWorld {

    String getName();

    Position getSpawn();

    /**
     * @return la position de ces coordonnées dans ce monde
     */
    default Position at(double x, double y, double z) {
        return new Position(this, x, y, z);
    }

    @NotNull
    GameBlock getBlockAt(int x, int y, int z);

    /**
     * Même valeur que le serveur : elle change de sens en 1.15 (premier bloc libre avant, dernier bloc plein ensuite).
     * Voir {@link #getFirstFreeY} pour une valeur identique partout.
     */
    int getHighestBlockY(int x, int z);

    /**
     * @return la hauteur du premier bloc d'air au-dessus du sol, sur toutes les versions
     */
    int getFirstFreeY(int x, int z);

    /**
     * @return le côté de la bordure, en blocs
     */
    double getBorderSize();

    /**
     * Place immédiatement la bordure, centrée sur le point d'apparition du monde.
     *
     * @param size            le côté de la bordure, en blocs
     * @param warningDistance distance à laquelle l'écran des joueurs rougit, en blocs
     */
    void setBorder(double size, int warningDistance);

    /**
     * @return l'étendue du biome qui contient ce point, mesurée autour de lui
     */
    int getBiomeSize(@NotNull Position position);

    /**
     * @param time l'heure du monde, en ticks : 0 au lever du jour, 13000 à la tombée de la nuit
     */
    void setTime(long time);

    void setPvp(boolean pvp);

    /**
     * Pose l'item exactement à cet endroit.
     */
    void dropItem(@NotNull Position position, @NotNull GameItem item);

    /**
     * Jette l'item près de cet endroit, comme le ferait un bloc cassé.
     */
    void dropItemNaturally(@NotNull Position position, @NotNull GameItem item);

    void dropExperience(@NotNull Position position, int experience);

    long getTime();

    /**
     * Déplace la bordure peu à peu.
     */
    void moveBorder(double size, long seconds);

    /**
     * Charge, et génère au besoin, le chunk de ce bloc.
     */
    void loadChunk(int x, int z);

    /**
     * @return vrai si le chunk de ce bloc est chargé
     */
    boolean isChunkLoaded(int x, int z);

    /**
     * Affiche un texte flottant.
     */
    GameLabel createLabel(@NotNull Position position, @NotNull String text);
}
