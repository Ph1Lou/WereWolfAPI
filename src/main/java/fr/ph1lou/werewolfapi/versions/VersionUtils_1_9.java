package fr.ph1lou.werewolfapi.versions;


import fr.ph1lou.werewolfapi.enums.PotionDurationUtil;
import fr.ph1lou.werewolfapi.enums.PotionUtil;
import fr.ph1lou.werewolfapi.enums.UniversalParticle;
import fr.ph1lou.werewolfapi.utils.VersionedField;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionType;
import org.bukkit.scoreboard.Team;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class VersionUtils_1_9 extends VersionUtils_1_8 {

    @Override
    public ItemStack getPotionItem(short id) {
        byte data = (byte) id;
        byte data2 = (byte) (id >> 8);
        PotionUtil potion = PotionUtil.fromId((byte) (data & 0b00011111));
        boolean extended = (data & 0b01000000) == 0b01000000;
        boolean upgraded = (data & 0b00100000) == 0b00100000;
        ItemStack item = new ItemStack((data2 & 0b01000000) == 0b01000000 ?
                Material.SPLASH_POTION :
                Material.POTION);
        PotionMeta potionMeta = (PotionMeta) item.getItemMeta();

        if (potionMeta == null || potion == null) {
            return item;
        }

        try {
            Method setBasePotionType = findMethod(PotionMeta.class, "setBasePotionType", PotionType.class);

            if (setBasePotionType != null) {
                // 1.20.2+ : les versions longues et améliorées sont des types à part entière.
                PotionType type = null;
                if (upgraded) {
                    type = VersionedField.resolve(PotionType.class, "STRONG_" + potion.getModernName());
                } else if (extended) {
                    type = VersionedField.resolve(PotionType.class, "LONG_" + potion.getModernName());
                }
                if (type == null) {
                    type = VersionedField.resolve(PotionType.class, potion.getModernName(), potion.getPotionType());
                }
                setBasePotionType.invoke(potionMeta, type);
            } else {
                PotionType type = VersionedField.resolve(PotionType.class, potion.getPotionType());
                if (type == null) {
                    return item;
                }
                Class<?> potionDataClass = Class.forName("org.bukkit.potion.PotionData");
                Object potionData = potionDataClass.getConstructor(PotionType.class, boolean.class, boolean.class)
                        .newInstance(type,
                                extended && type.isExtendable(),
                                upgraded && type.isUpgradeable());
                PotionMeta.class.getMethod("setBasePotionData", potionDataClass).invoke(potionMeta, potionData);
            }
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot create potion " + id, e);
        }

        item.setItemMeta(potionMeta);
        return item;
    }


    @Override
    public Collection<PotionEffect> getPotionEffect(@NotNull ItemStack itemStack) {
        if (!(itemStack.getItemMeta() instanceof PotionMeta)) {
            return Collections.emptyList();
        }

        PotionMeta potionMeta = (PotionMeta) itemStack.getItemMeta();
        List<PotionEffect> potionEffectList = new ArrayList<>(potionMeta.getCustomEffects());

        try {
            Method getBasePotionType = findMethod(PotionMeta.class, "getBasePotionType");

            if (getBasePotionType != null) {
                Object type = getBasePotionType.invoke(potionMeta);
                // Pas de type de base : potion entièrement personnalisée.
                if (type != null) {
                    for (Object effect : (List<?>) PotionType.class.getMethod("getPotionEffects").invoke(type)) {
                        PotionEffect potionEffect = (PotionEffect) effect;
                        potionEffectList.add(new PotionEffect(potionEffect.getType(), potionEffect.getDuration(),
                                potionEffect.getAmplifier(), false, false));
                    }
                }
                return potionEffectList;
            }

            Object potionData = PotionMeta.class.getMethod("getBasePotionData").invoke(potionMeta);
            PotionType type = (PotionType) potionData.getClass().getMethod("getType").invoke(potionData);
            PotionEffectType potionEffectType = (PotionEffectType) PotionType.class.getMethod("getEffectType").invoke(type);

            if (potionEffectType != null) {
                boolean isUpgraded = (boolean) potionData.getClass().getMethod("isUpgraded").invoke(potionData);
                boolean isExtended = (boolean) potionData.getClass().getMethod("isExtended").invoke(potionData);

                potionEffectList.add(new PotionEffect(potionEffectType,
                        PotionDurationUtil.getDuration(potionEffectType, isExtended, isUpgraded),
                        PotionDurationUtil.getAmplifier(potionEffectType, isUpgraded),
                        false,
                        false));
            }
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot read potion effects of " + itemStack, e);
        }
        return potionEffectList;
    }

    @Nullable
    private static Method findMethod(Class<?> clazz, String name, Class<?>... parameters) {
        try {
            return clazz.getMethod(name, parameters);
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    /**
     * Le paquet d'effet de la 1.8 n'est plus nécessaire : l'API gère ambient et particules.
     */
    @Override
    public void addPotionEffect(Player player, PotionEffectType type, int duration, int amplifier, boolean ambient, boolean particles, boolean icon) {
        player.addPotionEffect(new PotionEffect(type, duration, amplifier, ambient, particles));
    }

    @Override
    public void sendEndMessage(@NotNull Player player, @NotNull String message,
                               @NotNull String playerName, @Nullable String hover) {
        this.sendEndMessageWithComponents(player, message, playerName, hover);
    }

    @Override
    public short generatePotionId(ItemStack itemStack) {

        if (!(itemStack.getItemMeta() instanceof PotionMeta)) {
            return 0;
        }

        PotionMeta potionMeta = (PotionMeta) itemStack.getItemMeta();

        try {
            Object potionData = PotionMeta.class.getMethod("getBasePotionData").invoke(potionMeta);
            boolean isUpgraded = (boolean) potionData.getClass().getMethod("isUpgraded").invoke(potionData);
            boolean isExtended = (boolean) potionData.getClass().getMethod("isExtended").invoke(potionData);
            PotionType type = (PotionType) potionData.getClass().getMethod("getType").invoke(potionData);

            byte data = PotionUtil.getId(type.name());

            if (data == 0) {  //POTION > 1.8
                return 0;
            }
            byte data2 = 0;
            if (isExtended) {
                data |= 0b01000000;
            }
            if (isUpgraded) {
                data |= 0b00100000;
            }
            if (itemStack.getType() == Material.SPLASH_POTION) {
                data2 |= 0b01000000;
            } else {
                data2 |= 0b00100000;
            }

            return (short) (data2 << 8 | data);

        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void setPlayerMaxHealth(@NotNull Player player, double maxHealth) {
        AttributeInstance attribute = getAttribute(player, AttributeResolver.maxHealth());
        if (attribute == null) return;
        attribute.setBaseValue(maxHealth);
    }

    @Override
    public double getPlayerMaxHealth(@NotNull Player player) {
        AttributeInstance attribute = getAttribute(player, AttributeResolver.maxHealth());
        if (attribute == null) return 20;
        return attribute.getBaseValue();
    }

    @Nullable
    protected static AttributeInstance getAttribute(Player player, @Nullable Attribute attribute) {
        return attribute == null ? null : player.getAttribute(attribute);
    }

    @Override
    public void setTeamNameTagVisibility(Team team, boolean value) {
        team.setOption(Team.Option.NAME_TAG_VISIBILITY, value ? Team.OptionStatus.ALWAYS : Team.OptionStatus.NEVER);
    }

    @Override
    public ItemStack getItemInHand(@NotNull Player player) {
        return player.getInventory().getItemInMainHand();
    }

    @Override
    public void setItemInHand(@NotNull Player player, ItemStack itemStack) {
        player.getInventory().setItemInMainHand(itemStack);
    }

    @Override
    @Nullable
    public ItemStack getItemInOffHand(@NotNull Player player) {
        return player.getInventory().getItemInOffHand();
    }

    @Override
    public void setItemInOffHand(@NotNull Player player, @Nullable ItemStack itemStack) {
        player.getInventory().setItemInOffHand(itemStack);
    }

    @Override
    public void spawnParticle(Player player, UniversalParticle particle, Location location, int count,
                              double offsetX, double offsetY, double offsetZ, double speed) {
        Particle bukkitParticle = VersionedField.resolve(Particle.class, particle.getNames());
        if (bukkitParticle != null) {
            player.spawnParticle(bukkitParticle, location, count, offsetX, offsetY, offsetZ, speed);
        }
    }
}
