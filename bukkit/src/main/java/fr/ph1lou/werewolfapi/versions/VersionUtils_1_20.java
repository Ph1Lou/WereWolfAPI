package fr.ph1lou.werewolfapi.versions;

import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;

public class VersionUtils_1_20 extends VersionUtils_1_16 {

    @Override
    public void addPlayerAbsorptionHealth(Player player, double health) {
        // L'absorption est plafonnée par un attribut depuis la 1.20.2 ; il est absent en 1.20 et 1.20.1.
        AttributeInstance attribute = getAttribute(player, AttributeResolver.maxAbsorption());
        if (attribute != null) {
            attribute.setBaseValue(Math.max(20, health));
        }
        player.setAbsorptionAmount(health);
    }
}
