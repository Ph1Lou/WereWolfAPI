package fr.ph1lou.werewolftestkit;

import fr.ph1lou.werewolfapi.enums.StatePlayer;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.role.interfaces.IRole;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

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
            StringBuilder commande = new StringBuilder("ww ").append(this.partie.jeu().translate(cle));
            for (String argument : arguments) {
                commande.append(' ').append(argument);
            }
            this.joueur().performCommand(commande.toString());
            return null;
        });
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
