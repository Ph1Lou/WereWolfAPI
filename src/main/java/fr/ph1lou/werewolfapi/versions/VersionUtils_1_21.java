package fr.ph1lou.werewolfapi.versions;

import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class VersionUtils_1_21 extends VersionUtils_1_16 {

    @Override
    public void addPlayerAbsorptionHealth(Player player, double health) {
        AttributeInstance attribute = getAttribute(player, AttributeResolver.maxAbsorption());
        if (attribute != null) {
            attribute.setBaseValue(Math.max(20, health));
        }
        player.setAbsorptionAmount(health);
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
    private static AttributeInstance getAttribute(Player player, @Nullable Attribute attribute) {
        return attribute == null ? null : player.getAttribute(attribute);
    }
}
