package fr.ph1lou.werewolfapi.versions;

import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;

public class VersionUtils_1_20 extends VersionUtils_1_16 {

    @Override
    public void addPlayerAbsorptionHealth(Player player, double health) {
        // Résolution par réflexion : Attribute est un enum en 1.20, une interface dans l'API de compilation.
        Attribute maxAbsorption = AttributeResolver.maxAbsorption();
        if (maxAbsorption != null) {
            AttributeInstance attribute = player.getAttribute(maxAbsorption);
            if (attribute != null) {
                attribute.setBaseValue(Math.max(20, health));
            }
        }
        player.setAbsorptionAmount(health);
    }
}
