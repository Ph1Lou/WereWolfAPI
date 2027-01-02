package fr.ph1lou.werewolfapi.role.interfaces;

import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

import java.util.List;

/**
 * Variante de {@link IAffectedPlayers} pour les rôles qui mémorisent leurs cibles dans
 * une simple liste : seul {@link #getAffectedPlayers()} reste à écrire, l'ajout, le
 * retrait et la remise à zéro sont fournis.
 *
 * <pre>{@code
 * public class MonRole extends RoleImpl implements IAffectedPlayersList {
 *     private final List<IPlayerWW> affectedPlayers = new ArrayList<>();
 *
 *     @Override public List<IPlayerWW> getAffectedPlayers() { return affectedPlayers; }
 * }
 * }</pre>
 *
 * <p>{@link #getAffectedPlayers()} doit renvoyer la liste du rôle elle-même, modifiable
 * et toujours la même : avec une copie, les ajouts seraient perdus. Un rôle qui fait
 * autre chose à l'ajout ou au retrait redéfinit la méthode concernée ; un rôle qui
 * mémorise ses cibles autrement (une seule cible, une {@code Map}…) implémente
 * {@link IAffectedPlayers}.</p>
 */
public interface IAffectedPlayersList extends IAffectedPlayers {

    /** La liste modifiable des cibles du rôle (retourner un champ final, pas une copie). */
    @Override
    List<IPlayerWW> getAffectedPlayers();

    @Override
    default void addAffectedPlayer(IPlayerWW playerWW) {
        getAffectedPlayers().add(playerWW);
    }

    @Override
    default void removeAffectedPlayer(IPlayerWW playerWW) {
        getAffectedPlayers().remove(playerWW);
    }

    @Override
    default void clearAffectedPlayer() {
        getAffectedPlayers().clear();
    }
}
