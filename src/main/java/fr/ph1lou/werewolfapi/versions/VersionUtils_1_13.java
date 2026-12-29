package fr.ph1lou.werewolfapi.versions;


import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.utils.VersionedField;
import org.bukkit.Axis;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.GameRule;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Bisected;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Directional;
import org.bukkit.block.data.Orientable;
import org.bukkit.block.data.type.Door;
import org.bukkit.block.data.type.Slab;
import org.bukkit.block.data.type.Stairs;
import org.bukkit.block.data.type.TrapDoor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scoreboard.Team;

import java.util.HashMap;
import java.util.Map;

public class VersionUtils_1_13 extends VersionUtils_1_12 {


    @Override
    public void addPotionEffect(Player player, PotionEffectType type, int duration, int amplifier, boolean ambient, boolean particles, boolean icon) {
        player.addPotionEffect(new PotionEffect(type, duration, amplifier, ambient, particles, icon));
    }

    @Override
    public void setSkullOwner(SkullMeta skull, OfflinePlayer player, String name) {
        if (skull != null) {
            try {
                skull.setOwningPlayer(player);
            } catch (Exception e) {
                skull.setOwner(name);
            }
        }
    }

    /**
     * Règles renommées en 1.21.11 (camelCase vers snake_case).
     */
    private static final Map<String, String> RENAMED_GAME_RULES = new HashMap<>();

    static {
        RENAMED_GAME_RULES.put("naturalRegeneration", "natural_health_regeneration");
        RENAMED_GAME_RULES.put("keepInventory", "keep_inventory");
        RENAMED_GAME_RULES.put("reducedDebugInfo", "reduced_debug_info");
        RENAMED_GAME_RULES.put("announceAdvancements", "show_advancement_messages");
        RENAMED_GAME_RULES.put("doDaylightCycle", "advance_time");
        RENAMED_GAME_RULES.put("doWeatherCycle", "advance_weather");
        RENAMED_GAME_RULES.put("doMobSpawning", "spawn_mobs");
        RENAMED_GAME_RULES.put("doMobLoot", "mob_drops");
        RENAMED_GAME_RULES.put("doTileDrops", "block_drops");
        RENAMED_GAME_RULES.put("doEntityDrops", "entity_drops");
        RENAMED_GAME_RULES.put("mobGriefing", "mob_griefing");
        RENAMED_GAME_RULES.put("showDeathMessages", "show_death_messages");
        RENAMED_GAME_RULES.put("sendCommandFeedback", "send_command_feedback");
        RENAMED_GAME_RULES.put("commandBlockOutput", "command_block_output");
        RENAMED_GAME_RULES.put("logAdminCommands", "log_admin_commands");
        RENAMED_GAME_RULES.put("randomTickSpeed", "random_tick_speed");
        RENAMED_GAME_RULES.put("spectatorsGenerateChunks", "spectators_generate_chunks");
        RENAMED_GAME_RULES.put("doImmediateRespawn", "immediate_respawn");
        RENAMED_GAME_RULES.put("fallDamage", "fall_damage");
        RENAMED_GAME_RULES.put("fireDamage", "fire_damage");
        RENAMED_GAME_RULES.put("drowningDamage", "drowning_damage");
    }

    /**
     * Rayon de propagation du feu par défaut (1.21.11+), équivalent de doFireTick à true.
     */
    private static final int DEFAULT_FIRE_SPREAD_RADIUS = 128;

    @Override
    public <T> void setGameRuleValue(World world, String name, T value) {

        if (setGameRule(world, name, value)) return;

        if (name.equals("doFireTick")) {
            // Retirée en 1.21.11 au profit d'un rayon autour des joueurs : 0 empêche la propagation.
            if (setGameRule(world, "fire_spread_radius_around_player",
                    Boolean.parseBoolean(value.toString()) ? DEFAULT_FIRE_SPREAD_RADIUS : 0)) {
                return;
            }
        }

        if (RENAMED_GAME_RULES.containsKey(name) && setGameRule(world, RENAMED_GAME_RULES.get(name), value)) return;

        // Ne jamais ignorer en silence : une régénération naturelle restée active fausse toute la partie.
        Bukkit.getLogger().warning("[WereWolfPlugin] Game rule " + name + " not found on this server version");
    }

    /**
     * GameRule est une classe jusqu'en 1.21.10 et une interface ensuite : un appel direct à getByName
     * échouerait sur l'une des deux formes, d'où la réflexion.
     */
    @SuppressWarnings("unchecked")
    private static boolean setGameRule(World world, String name, Object value) {
        try {
            GameRule<Object> gameRule = (GameRule<Object>) GameRule.class.getMethod("getByName", String.class).invoke(null, name);
            return gameRule != null && world.setGameRule(gameRule, value);
        } catch (ReflectiveOperationException | IllegalArgumentException e) {
            return false;
        }
    }

    @Override
    public void hidePlayer(Player viewer, Player player) {
        GetWereWolfAPI api = Bukkit.getServer().getServicesManager().load(GetWereWolfAPI.class);
        if (api == null) {
            throw new RuntimeException("WereWolfPlugin not loaded");
        }
        viewer.hidePlayer((Plugin) api, player);
    }

    @Override
    public void showPlayer(Player viewer, Player player) {
        GetWereWolfAPI api = Bukkit.getServer().getServicesManager().load(GetWereWolfAPI.class);
        if (api == null) {
            throw new RuntimeException("WereWolfPlugin not loaded");
        }
        viewer.showPlayer((Plugin) api, player);
    }

    @Override
    public void spawnColoredParticle(Player player, Location location, Color color) {
        this.spawnColoredParticle(player, location, color, 6, 0, 1.5f);
    }

    @Override
    public void spawnColoredParticle(Player player, Location location, Color color, int count, double spread, float size) {
        Particle particle = VersionedField.resolve(Particle.class, "DUST", "REDSTONE");
        if (particle != null) {
            player.spawnParticle(particle, location, count, spread, 0, spread, 0, new Particle.DustOptions(color, size));
        }
    }

    /**
     * La couleur du pseudo est portée par l'équipe : seul le texte visible compte dans la limite.
     */
    @Override
    public void setPrefixAndColor(Team team, String prefix, ChatColor chatColor) {
        team.setColor(chatColor);
        team.setPrefix(prefix.substring(0, Math.min(this.getTeamTextLimit(), prefix.length())));
    }

    @Override
    public int getTeamTextLimit() {
        return 64;
    }

    @Override
    public void setBlock(Block block, Material material, Map<String, String> states) {
        if (states == null || states.isEmpty()) {
            block.setType(material, false);
            return;
        }
        try {
            BlockData data = material.createBlockData();
            String facing = states.get("facing");
            if (facing != null && data instanceof Directional) {
                try {
                    ((Directional) data).setFacing(BlockFace.valueOf(facing.toUpperCase()));
                } catch (IllegalArgumentException ignored) {
                }
            }
            String half = states.get("half");
            if (half != null) {
                String h = half.toUpperCase();
                if (data instanceof Stairs) {
                    ((Stairs) data).setHalf(Stairs.Half.valueOf(h));
                } else if (data instanceof Slab) {
                    ((Slab) data).setType(Slab.Type.valueOf(h));
                } else if (data instanceof Bisected) {
                    ((Bisected) data).setHalf(Bisected.Half.valueOf(h));
                }
            }
            String axis = states.get("axis");
            if (axis != null && data instanceof Orientable) {
                try {
                    ((Orientable) data).setAxis(Axis.valueOf(axis.toUpperCase()));
                } catch (IllegalArgumentException ignored) {
                }
            }
            if (data instanceof Door) {
                Door door = (Door) data;
                String hinge = states.get("hinge");
                if (hinge != null) {
                    try {
                        door.setHinge(Door.Hinge.valueOf(hinge.toUpperCase()));
                    } catch (IllegalArgumentException ignored) {
                    }
                }
                door.setOpen(false);
            }
            if (data instanceof TrapDoor) {
                String open = states.get("open");
                if (open != null) {
                    ((TrapDoor) data).setOpen(Boolean.parseBoolean(open));
                }
            }
            block.setBlockData(data, false);
        } catch (Throwable t) {
            block.setType(material, false);
        }
    }
}

