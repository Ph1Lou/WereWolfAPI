package fr.ph1lou.werewolfapi.utils;

import fr.ph1lou.werewolfapi.basekeys.Prefix;
import fr.ph1lou.werewolfapi.enums.UniversalMaterial;
import fr.ph1lou.werewolfapi.game.WereWolfAPI;
import fr.ph1lou.werewolfapi.platform.ChatMessage;
import fr.ph1lou.werewolfapi.platform.OnlinePlayer;
import fr.ph1lou.werewolfapi.platform.Position;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;

import java.util.List;
import java.util.stream.Collectors;

public class Utils {

    public static int midDistance(OnlinePlayer player) {
        Position position = player.getPosition();
        Position spawn = player.getWorld().getSpawn();
        return (int) position.withY(spawn.getY()).distance(spawn) / 300 * 300;
    }

    /**
     * @return la distance horizontale jusqu'à la cible (0 dans un autre monde) et la flèche qui la montre
     */
    public static String updateArrow(OnlinePlayer player, Position target) {
        Position position = player.getPosition().withY(target.getY());
        int distance = position.getWorld() != null && position.isSameWorld(target) ? (int) Math.round(target.distance(position)) : 0;
        return distance + " §l" + getArrow(player, target);
    }

    public static String getArrow(OnlinePlayer player, Position target) {
        // Mêmes calculs qu'avec les vecteurs du serveur : l'angle entre le regard et la direction de la cible.
        Position eye = player.getEyePosition();
        double yaw = Math.toRadians(eye.getYaw());
        double pitch = Math.toRadians(eye.getPitch());
        double lookX = -Math.cos(pitch) * Math.sin(yaw);
        double lookY = -Math.sin(pitch);
        double lookZ = Math.cos(pitch) * Math.cos(yaw);
        double x = target.getX() - eye.getX();
        double y = target.getY() - eye.getY();
        double z = target.getZ() - eye.getZ();
        double length = Math.sqrt(x * x + y * y + z * z);
        double cos = (x * lookX + y * lookY + z * lookZ) / length;
        double angle = Math.acos(Math.max(-1, Math.min(1, cos))) * Math.signum(x * lookZ - z * lookX);
        if (angle > -Math.PI / 8 && angle < Math.PI / 8) {
            return "↑";
        }
        if (angle > -3 * Math.PI / 8 && angle < -Math.PI / 8) {
            return "↗";
        }
        if (angle < 3 * Math.PI / 8 && angle > Math.PI / 8) {
            return "↖";
        }
        if (angle > 3 * Math.PI / 8 && angle < 5 * Math.PI / 8) {
            return "←";
        }
        if (angle < -3 * Math.PI / 8 && angle > -5 * Math.PI / 8) {
            return "→";
        }
        if (angle < -5 * Math.PI / 8 && angle > -7 * Math.PI / 8) {
            return "↘";
        }
        if (angle > 5 * Math.PI / 8 && angle < 7 * Math.PI / 8) {
            return "↙";
        }
        return "↓";
    }

    /**
     * return the time rearranged HH:MM:SS
     *
     * @param timer time in second
     * @return String
     */
    public static String conversion(int timer) {

        String value;
        float sign = Math.signum(timer);
        timer = Math.abs(timer);

        if (timer % 60 > 9) {
            value = timer % 60 + "s";
        } else value = "0" + timer % 60 + "s";

        if (timer / 3600 > 0) {

            if (timer % 3600 / 60 > 9) {
                value = timer / 3600 + "h" + timer % 3600 / 60 + "m" + value;
            } else value = timer / 3600 + "h0" + timer % 3600 / 60 + "m" + value;
        } else if (timer / 60 > 0) {
            value = timer / 60 + "m" + value;
        }
        if (sign < 0) value = "-" + value;

        return value;
    }

    /**
     * Retourne le nombre de pomme d'or du joueur
     */
    public static int countGoldenApple(IPlayerWW playerWW) {
        OnlinePlayer player = playerWW.getOnlinePlayer();
        return player == null ? 0 : player.countItems(UniversalMaterial.GOLDEN_APPLE);
    }


    /**
     * Select a random Player who should be alive
     *
     * @param wereWolfAPI the current game
     * @param playerWW    the requester
     * @return a random player or the requester if no-player was found
     */
    public static IPlayerWW autoSelect(WereWolfAPI wereWolfAPI, IPlayerWW playerWW) {

        List<IPlayerWW> players = wereWolfAPI.getAlivePlayersWW()
                .stream()
                .filter(playerWW1 -> !playerWW1.equals(playerWW))
                .collect(Collectors.toList());

        if (players.isEmpty()) {
            return playerWW;
        }

        return players.get((int) Math.floor(wereWolfAPI.getRandom().nextFloat() * players.size()));
    }

    public static boolean compareDistance(WereWolfAPI wereWolfAPI, Position position1, Position position2, String distance) {
        return position1.isSameWorld(position2) &&
                position1.distance(position2) < wereWolfAPI.getConfig().getValue(distance);
    }

    public static ChatMessage getDiscordMessage(WereWolfAPI api) {
        return ChatMessage.openUrl(
                api.translate("werewolf.utils.bar") + "\n" +
                        api.translate(Prefix.YELLOW, "werewolf.bug") + "\n" +
                        api.translate("werewolf.utils.bar"),
                "https://discord.gg/cUPvgEXuh5");
    }

    public static double getAngle(Position player, Position target) {
        return Math.atan2(target.getZ() - player.getZ(), target.getX() - player.getX());
    }

    public static void sendParticleArrow(Position initial, OnlinePlayer player, double angle, int length) {
        double baseX = Math.cos(angle);
        double baseZ = Math.sin(angle);
        for (int i = 0; i < length; i++) {
            player.showFlames(initial.add(i * baseX, 0, i * baseZ));
        }
    }
}
