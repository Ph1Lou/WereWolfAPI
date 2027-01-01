package fr.ph1lou.werewolfapi.versions;


import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import fr.ph1lou.werewolfapi.enums.UniversalParticle;
import fr.ph1lou.werewolfapi.utils.NMSUtils;
import fr.ph1lou.werewolfapi.utils.VersionedField;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.block.Biome;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scoreboard.NameTagVisibility;
import org.bukkit.scoreboard.Team;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Level;

@SuppressWarnings({ "deprecation" })
public class VersionUtils_1_8 extends VersionUtils {

    private static final int BIOME_SIZE_LIMIT = 30000;
    private static final int BIOME_SIZE_TOO_BIG = 33333;
    private static final int BIOME_SEARCH_RADIUS = 2000;
    private static final long BIOME_SEARCH_NANOS_PER_TICK = 20_000_000L;

    @Override
    public void setSkullOwner(SkullMeta skull, OfflinePlayer player, String name) {
        if (name != null) {
            skull.setOwner(name);
        }
    }

    @Override
    public void setPlayerMaxHealth(@NotNull Player player, double maxHealth) {
        player.setMaxHealth(maxHealth);
    }

    @Override
    public void addPlayerMaxHealth(@NotNull Player player, double health) {
        setPlayerMaxHealth(player, getPlayerMaxHealth(player) + health);
    }

    @Override
    public void removePlayerMaxHealth(@NotNull Player player, double health) {
        setPlayerMaxHealth(player, Math.max(2, getPlayerMaxHealth(player) - health));
    }

    @Override
    public double getPlayerMaxHealth(@NotNull Player player) {
        return player.getMaxHealth();
    }

    @Override
    public <T> void setGameRuleValue(World world, String gameRule, T value) {
        world.setGameRuleValue(gameRule, value.toString());
    }

    @Override
    public void setTeamNameTagVisibility(Team team, boolean value) {
        team.setNameTagVisibility(value ? NameTagVisibility.ALWAYS : NameTagVisibility.NEVER);
    }

    @Override
    public Collection<PotionEffect> getPotionEffect(@NotNull ItemStack itemStack) {
        if (itemStack.getType() != Material.POTION) {
            return Collections.emptyList();
        }
        try {

            Object potion = Class.forName("org.bukkit.potion.Potion").getMethod("fromItemStack", ItemStack.class)
                    .invoke(null, itemStack);

            return (Collection<PotionEffect>) potion.getClass().getMethod("getEffects").invoke(potion);
        } catch (Exception ignored) {
        }
        return Collections.emptyList();
    }

    @Override
    public void addPotionEffect(Player player, PotionEffectType type, int duration, int amplifier, boolean ambient, boolean particles, boolean icon) {
        try {
            Object entityPlayer = player.getClass().getMethod("getHandle").invoke(player);
            Class<?> mobEffectClass = NMSUtils.getNMSClass("MobEffect");
            boolean showParticles = particles && icon;
            Object mobEffect = mobEffectClass
                    .getConstructor(int.class, int.class, int.class, boolean.class, boolean.class)
                    .newInstance(type.getId(), duration, amplifier, ambient, showParticles);
            NMSUtils.getMethod(entityPlayer.getClass(), "addEffect", mobEffectClass).invoke(entityPlayer, mobEffect);
        } catch (Exception e) {
            e.printStackTrace();
            player.addPotionEffect(new PotionEffect(type, duration, amplifier, ambient, particles));
        }
    }

    @Override
    public void hidePlayer(Player viewer, Player player) {
        viewer.hidePlayer(player);
    }

    @Override
    public void showPlayer(Player viewer, Player player) {
        viewer.showPlayer(player);
    }

    @Override
    public void setChunkForceLoaded(World world, int x, int z, boolean forced) {
        if (forced) {
            world.loadChunk(x, z, true);
        }
    }

    @Override
    public TextComponent createClickableText(String text, String command, ClickEvent.Action action, @Nullable String hover) {
        TextComponent textComponent = new TextComponent(text);
        textComponent.setClickEvent(new ClickEvent(action, command));
        if (hover != null) {
            textComponent.setHoverEvent(this.createHoverText(hover));
        }
        return textComponent;
    }

    @Override
    public TextComponent createClickableText(String text, String command, ClickEvent.Action action) {
        return this.createClickableText(text, command, action, null);
    }

    @Override
    public void setItemInHand(@NotNull Player player, ItemStack itemStack) {
        player.setItemInHand(itemStack);
    }

    @Override
    @Nullable
    public ItemStack getItemInOffHand(@NotNull Player player) {
        return null;
    }

    @Override
    public void setItemInOffHand(@NotNull Player player, @Nullable ItemStack itemStack) {
        // pas de main secondaire avant la 1.9
    }

    @Override
    public void setItemUnbreakable(ItemMeta meta, boolean b) {


        try {
            Method spigot = NMSUtils.getMethod(meta.getClass(), "spigot");
            Object spigotInstance = spigot.invoke(meta);
            Method setUnbreakable = NMSUtils.getMethod(spigotInstance.getClass(), "setUnbreakable", boolean.class);
            setUnbreakable.invoke(spigotInstance, b);
        } catch (ReflectiveOperationException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void sendEndMessage(@NotNull Player player, @NotNull String message,
                               @NotNull String playerName, @Nullable String hover) {
        int idx = message.indexOf(playerName);
        StringBuilder json = new StringBuilder();

        if (idx < 0) {
            json.append("{\"text\":\"").append(escapeJsonString(message)).append("\"}");
        } else {
            int afterIdx = idx + playerName.length();
            String beforeText = message.substring(0, idx);
            String afterText = afterIdx < message.length() ? message.substring(afterIdx) : "";
            String restoreCodes = extractActiveColorCodes(beforeText);

            json.append("{\"text\":\"\",\"extra\":[");
            boolean needComma = false;
            if (!beforeText.isEmpty()) {
                json.append("{\"text\":\"").append(escapeJsonString(beforeText)).append("\"}");
                needComma = true;
            }
            if (needComma) json.append(",");
            json.append("{\"text\":\"").append(escapeJsonString("§b§n" + playerName)).append("\"");
            if (hover != null && !hover.isEmpty()) {
                json.append(",\"hoverEvent\":{\"action\":\"show_text\",\"value\":{\"text\":\"")
                    .append(escapeJsonString(hover)).append("\"}}");
            }
            json.append("}");
            if (!afterText.isEmpty()) {
                json.append(",{\"text\":\"").append(escapeJsonString("§r" + restoreCodes + afterText)).append("\"}");
            }
            json.append("]}");
        }

        try {
            Object chatComponent = NMSUtils.getNMSClass("IChatBaseComponent").getDeclaredClasses()[0]
                    .getMethod("a", String.class).invoke(null, json.toString());
            Class<?> packetPlayOutChatClass = NMSUtils.getNMSClass("PacketPlayOutChat");
            Class<?> iChatBaseComponentClass = NMSUtils.getNMSClass("IChatBaseComponent");
            Object packet = packetPlayOutChatClass
                    .getConstructor(iChatBaseComponentClass, byte.class)
                    .newInstance(chatComponent, (byte) 0);
            NMSUtils.sendPacket(player, packet);
        } catch (Exception e) {
            e.printStackTrace();
            player.sendMessage(message);
        }
    }

    protected static String escapeJsonString(String s) {
        if (s == null) return "";
        StringBuilder sb = new StringBuilder(s.length() + 2);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"':  sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        return sb.toString();
    }

    @Override
    public void sendTitle(@NotNull Player player, String title, String subtitle, int fadeInTime, int showTime, int fadeOutTime) {
        try {
            Object chatTitle = NMSUtils.getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class)
                    .invoke(null, "{\"text\": \"" + escapeJsonString(title) + "\"}");
            Constructor<?> titleConstructor = NMSUtils.getNMSClass("PacketPlayOutTitle").getConstructor(
                    NMSUtils.getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0], NMSUtils.getNMSClass("IChatBaseComponent"),
                    int.class, int.class, int.class);
            Object packet = titleConstructor.newInstance(
                    NMSUtils.getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0].getField("TITLE").get(null), chatTitle,
                    fadeInTime, showTime, fadeOutTime);

            Object chatsTitle = NMSUtils.getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class)
                    .invoke(null, "{\"text\": \"" + escapeJsonString(subtitle) + "\"}");
            Constructor<?> timingTitleConstructor = NMSUtils.getNMSClass("PacketPlayOutTitle").getConstructor(
                    NMSUtils.getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0], NMSUtils.getNMSClass("IChatBaseComponent"),
                    int.class, int.class, int.class);
            Object timingPacket = timingTitleConstructor.newInstance(
                    NMSUtils.getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0].getField("SUBTITLE").get(null), chatsTitle,
                    fadeInTime, showTime, fadeOutTime);

            NMSUtils.sendPacket(player, packet);
            NMSUtils.sendPacket(player, timingPacket);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void sendActionBar(@NotNull Player player, String message) {

        try {
            Class<?> craftPlayerClass = NMSUtils.getNMSClass("entity.CraftPlayer");
            Object craftPlayer = craftPlayerClass.cast(player);
            Object packet;
            Class<?> packetPlayOutChatClass = NMSUtils.getNMSClass("PacketPlayOutChat");
            Class<?> packetClass = NMSUtils.getNMSClass("Packet");
            if (Bukkit.getServer().getClass().getPackage().getName().equals("v1_8_R1")) {
                Class<?> chatSerializerClass = NMSUtils.getNMSClass("ChatSerializer");
                Class<?> iChatBaseComponentClass = NMSUtils.getNMSClass("IChatBaseComponent");
                Method m3 = chatSerializerClass.getDeclaredMethod("a", String.class);
                Object cbc = iChatBaseComponentClass.cast(m3.invoke(chatSerializerClass, "{\"text\": \"" + escapeJsonString(message) + "\"}"));
                packet = packetPlayOutChatClass.getConstructor(new Class<?>[] { iChatBaseComponentClass, byte.class }).newInstance(cbc, (byte) 2);
            } else {
                Class<?> chatComponentTextClass = NMSUtils.getNMSClass("ChatComponentText");
                Class<?> iChatBaseComponentClass = NMSUtils.getNMSClass("IChatBaseComponent");
                try {
                    Class<?> chatMessageTypeClass = NMSUtils.getNMSClass("ChatMessageType");
                    Object[] chatMessageTypes = chatMessageTypeClass.getEnumConstants();
                    Object chatMessageType = null;
                    for (Object obj : chatMessageTypes) {
                        if (obj.toString().equals("GAME_INFO")) {
                            chatMessageType = obj;
                        }
                    }
                    Object chatCompontentText = chatComponentTextClass.getConstructor(new Class<?>[] { String.class }).newInstance(message);
                    packet = packetPlayOutChatClass.getConstructor(new Class<?>[] { iChatBaseComponentClass, chatMessageTypeClass }).newInstance(chatCompontentText, chatMessageType);
                } catch (ClassNotFoundException cnfe) {
                    Object chatCompontentText = chatComponentTextClass.getConstructor(new Class<?>[] { String.class }).newInstance(message);
                    packet = packetPlayOutChatClass.getConstructor(new Class<?>[] { iChatBaseComponentClass, byte.class }).newInstance(chatCompontentText, (byte) 2);
                }
            }
            Method craftPlayerHandleMethod = craftPlayerClass.getDeclaredMethod("getHandle");
            Object craftPlayerHandle = craftPlayerHandleMethod.invoke(craftPlayer);
            Field playerConnectionField = craftPlayerHandle.getClass().getDeclaredField("playerConnection");
            Object playerConnection = playerConnectionField.get(craftPlayerHandle);
            Method sendPacketMethod = playerConnection.getClass().getDeclaredMethod("sendPacket", packetClass);
            sendPacketMethod.invoke(playerConnection, packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendTabTitle(@NotNull Player player, @NotNull String header, @NotNull String footer) {


        header = ChatColor.translateAlternateColorCodes('&', header);
        footer = ChatColor.translateAlternateColorCodes('&', footer);
        if (!footer.contains(VersionUtils.CREATOR) && !header.contains(VersionUtils.CREATOR)) {
            footer += "\n§7Plugin made by §bPh1Lou";
        }

        header = header.replace("%player%", player.getDisplayName());
        footer = footer.replace("%player%", player.getDisplayName());
        try {
            Object tabHeader = NMSUtils.getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class).invoke(null, "{\"text\":\"" + escapeJsonString(header) + "\"}");
            Object tabFooter = NMSUtils.getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class).invoke(null, "{\"text\":\"" + escapeJsonString(footer) + "\"}");
            Constructor<?> titleConstructor = NMSUtils.getNMSClass("PacketPlayOutPlayerListHeaderFooter").getConstructor();
            Object packet = titleConstructor.newInstance();
            try {
                Field aField = packet.getClass().getDeclaredField("a");
                aField.setAccessible(true);
                aField.set(packet, tabHeader);
                Field bField = packet.getClass().getDeclaredField("b");
                bField.setAccessible(true);
                bField.set(packet, tabFooter);
            } catch (Exception e) {
                Field aField2 = packet.getClass().getDeclaredField("header");
                aField2.setAccessible(true);
                aField2.set(packet, tabHeader);
                Field bField2 = packet.getClass().getDeclaredField("footer");
                bField2.setAccessible(true);
                bField2.set(packet, tabFooter);
            }
            NMSUtils.sendPacket(player, packet);
        } catch (Exception ex) {
            ex.printStackTrace();
        }


    }


    @Override
    public CompletableFuture<Location> findBiome(World world) {

        CompletableFuture<Location> completableFuture = new CompletableFuture<>();
        GetWereWolfAPI getWereWolfAPI = Bukkit.getServicesManager().load(GetWereWolfAPI.class);
        Biome darkForest = VersionedField.resolve(Biome.class, "DARK_FOREST", "ROOFED_FOREST");

        if (getWereWolfAPI == null || darkForest == null) {
            completableFuture.complete(world.getSpawnLocation());
            return completableFuture;
        }

        // Sur le fil du serveur, par petites tranches : le cache de biomes des anciennes versions
        // ne supporte pas les accès simultanés et ferait planter le serveur.
        new BukkitRunnable() {
            private int x = -BIOME_SEARCH_RADIUS;
            private int z = -BIOME_SEARCH_RADIUS;

            @Override
            public void run() {
                Location found = world.getSpawnLocation();
                try {
                    long end = System.nanoTime() + BIOME_SEARCH_NANOS_PER_TICK;
                    while (this.x < BIOME_SEARCH_RADIUS) {
                        if (getSurfaceBiome(world, this.x, this.z) == darkForest) {
                            found = new Location(world, this.x, 151, this.z);
                            break;
                        }
                        this.z += 16;
                        if (this.z >= BIOME_SEARCH_RADIUS) {
                            this.z = -BIOME_SEARCH_RADIUS;
                            this.x += 16;
                        }
                        if (System.nanoTime() > end) return; // suite au prochain tick
                    }
                    if (this.x >= BIOME_SEARCH_RADIUS) {
                        Bukkit.getLogger().warning("Roofed not found");
                    }
                } catch (RuntimeException | LinkageError e) {
                    Bukkit.getLogger().log(Level.WARNING, "[WereWolfPlugin] Biome search failed", e);
                }
                // Toujours terminer : la plateforme et la génération de la carte attendent ce résultat.
                this.cancel();
                completableFuture.complete(found);
            }
        }.runTaskTimer((Plugin) getWereWolfAPI, 1, 1);
        return completableFuture;
    }

    /**
     * Biome à la surface : les biomes n'ont une hauteur que depuis la 1.15.
     */
    protected Biome getSurfaceBiome(World world, int x, int z) {
        return world.getBiome(x, z);
    }

    @Override
    public int biomeSize(Location location, World world) {

        Biome biome = getSurfaceBiome(world, location.getBlockX(), location.getBlockZ());
        Set<Long> seen = new HashSet<>();
        Deque<int[]> toVisit = new ArrayDeque<>();
        int size = 0;

        toVisit.add(new int[]{location.getBlockX(), location.getBlockZ()});
        seen.add(blockKey(location.getBlockX(), location.getBlockZ()));

        while (!toVisit.isEmpty()) {

            int[] block = toVisit.poll();

            if (++size > BIOME_SIZE_LIMIT) {
                return BIOME_SIZE_TOO_BIG;
            }

            for (int dx = -1; dx < 2; dx += 2) {
                for (int dz = -1; dz < 2; dz += 2) {
                    int x = block[0] + dx;
                    int z = block[1] + dz;
                    if (seen.add(blockKey(x, z)) && getSurfaceBiome(world, x, z) == biome) {
                        toVisit.add(new int[]{x, z});
                    }
                }
            }
        }

        return size;
    }

    private static long blockKey(int x, int z) {
        return ((long) x << 32) | (z & 0xffffffffL);
    }

    @Override
    public ShapedRecipe registerCraft(ItemStack result, String key) {
        return new ShapedRecipe(result);
    }


    @Override
    public ItemStack getItemInHand(@NotNull Player player) {
        return player.getItemInHand();
    }

    @Override
    public ItemStack getPotionItem(short id) {
        return new ItemStack(Material.POTION, 1, id);
    }

    @Override
    public short generatePotionId(ItemStack itemStack) {
        // La durabilité n'identifie une potion que sur une potion : c'est l'usure d'un outil ou la couleur d'une laine.
        return itemStack.getType() == Material.POTION ? itemStack.getDurability() : 0;
    }

    @Override
    public void setPrefixAndColor(Team team, String prefix, ChatColor chatColor) {
        prefix += chatColor;
        team.setPrefix(prefix.substring(Math.max(prefix.length() - 16, 0)));
    }

    @Override
    public void addPlayerAbsorptionHealth(Player player, double health) {
        try {
            Object entityPlayer = player.getClass().getMethod("getHandle").invoke(player);
            entityPlayer.getClass().getMethod("setAbsorptionHearts", float.class).invoke(entityPlayer, (float) health);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void removePlayerAbsorptionHealth(Player player, double health) {
        try {
            Object entityPlayer = player.getClass().getMethod("getHandle").invoke(player);
            Method getter = entityPlayer.getClass().getMethod("getAbsorptionHearts");
            float current = (float) getter.invoke(entityPlayer);
            entityPlayer.getClass().getMethod("setAbsorptionHearts", float.class)
                    .invoke(entityPlayer, Math.max(0f, current - (float) health));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void spawnColoredParticle(Player player, Location location, Color color) {
        float r = color.getRed() / 255f;
        float g = color.getGreen() / 255f;
        float b = color.getBlue() / 255f;
        // Quantité 0 : les décalages portent la couleur.
        this.sendParticlePacket(player, location, r, g, b, 1f, 0, "SPELL_MOB");
    }

    @Override
    public void spawnColoredParticle(Player player, Location location, Color color, int count, double spread, float size) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < count; i++) {
            this.spawnColoredParticle(player, location.clone().add(
                    (random.nextDouble() * 2 - 1) * spread, 0, (random.nextDouble() * 2 - 1) * spread), color);
        }
    }

    @Override
    public void spawnParticle(Player player, UniversalParticle particle, Location location, int count,
                              double offsetX, double offsetY, double offsetZ, double speed) {
        this.sendParticlePacket(player, location, (float) offsetX, (float) offsetY, (float) offsetZ,
                (float) speed, count, particle.getNames());
    }

    private void sendParticlePacket(Player player, Location location, float offsetX, float offsetY, float offsetZ,
                                    float speed, int count, String... names) {
        try {
            Class<?> enumParticle = NMSUtils.getNMSClass("EnumParticle");
            Object particle = VersionedField.resolve(enumParticle, names);
            if (particle == null) {
                return;
            }
            Object packet = NMSUtils.getNMSClass("PacketPlayOutWorldParticles")
                    .getConstructor(enumParticle, boolean.class,
                            float.class, float.class, float.class,
                            float.class, float.class, float.class,
                            float.class, int.class, int[].class)
                    .newInstance(particle, true,
                            (float) location.getX(), (float) location.getY(), (float) location.getZ(),
                            offsetX, offsetY, offsetZ, speed, count, new int[0]);
            NMSUtils.sendPacket(player, packet);
        } catch (ReflectiveOperationException ignored) {
            // Particules purement décoratives.
        }
    }

    @Override
    public void setBlock(Block block, Material material, Map<String, String> states) {
        block.setType(material, false);
        if (states == null || states.isEmpty()) {
            return;
        }
        String name = material.name();
        if (name.contains("TRAPDOOR") || name.equals("TRAP_DOOR")) {
            byte data = 0;
            String f = states.get("facing");
            if (f != null) {
                switch (f.toUpperCase()) {
                    case "NORTH":
                        data = 0;
                        break;
                    case "SOUTH":
                        data = 1;
                        break;
                    case "WEST":
                        data = 2;
                        break;
                    case "EAST":
                        data = 3;
                        break;
                    default:
                        break;
                }
            }
            if ("TRUE".equalsIgnoreCase(states.get("open"))) {
                data |= 4;
            }
            if ("TOP".equalsIgnoreCase(states.get("half"))) {
                data |= 8;
            }
            setData(block, data);
            return;
        }
        if (name.equals("TORCH")) {
            byte data;
            String f = states.get("facing");
            if (f == null) {
                data = 5;
            } else {
                switch (f.toUpperCase()) {
                    case "EAST":
                        data = 1;
                        break;
                    case "WEST":
                        data = 2;
                        break;
                    case "SOUTH":
                        data = 3;
                        break;
                    case "NORTH":
                        data = 4;
                        break;
                    default:
                        data = 5;
                        break;
                }
            }
            setData(block, data);
            return;
        }
        if (name.contains("DOOR")) {
            byte data = 0;
            if ("UPPER".equalsIgnoreCase(states.get("half"))) {
                data = 8;
                if ("RIGHT".equalsIgnoreCase(states.get("hinge"))) {
                    data |= 1;
                }
            } else {
                String f = states.get("facing");
                if (f != null) {
                    switch (f.toUpperCase()) {
                        case "EAST":
                            data = 0;
                            break;
                        case "SOUTH":
                            data = 1;
                            break;
                        case "WEST":
                            data = 2;
                            break;
                        case "NORTH":
                            data = 3;
                            break;
                        default:
                            break;
                    }
                }
            }
            setData(block, data);
            return;
        }
        if (!name.contains("STAIRS")) {
            return;
        }
        byte data = 0;
        String facing = states.get("facing");
        if (facing != null) {
            switch (facing.toUpperCase()) {
                case "EAST":
                    data = 0;
                    break;
                case "WEST":
                    data = 1;
                    break;
                case "SOUTH":
                    data = 2;
                    break;
                case "NORTH":
                    data = 3;
                    break;
                default:
                    break;
            }
        }
        if ("TOP".equalsIgnoreCase(states.get("half"))) {
            data |= 4;
        }
        setData(block, data);
    }

    private void setData(Block block, byte data) {
        try {
            Block.class.getMethod("setData", byte.class).invoke(block, data);
        } catch (Throwable ignored) {
        }
    }
}
