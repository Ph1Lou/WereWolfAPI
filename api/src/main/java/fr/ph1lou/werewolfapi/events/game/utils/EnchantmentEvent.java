package fr.ph1lou.werewolfapi.events.game.utils;

import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.player.interfaces.IPlayerWW;
import fr.ph1lou.werewolfapi.platform.GameEvent;
import fr.ph1lou.werewolfapi.platform.GameItem;

import java.util.Map;

public class EnchantmentEvent extends GameEvent {

    private final IPlayerWW playerWW;
    private final GameItem item;
    private final Map<UniversalEnchantment, Integer> enchants;
    private final Map<UniversalEnchantment, Integer> finalEnchants;

    public EnchantmentEvent(IPlayerWW playerWW, GameItem item, Map<UniversalEnchantment, Integer> enchants, Map<UniversalEnchantment, Integer> finalEnchants) {
        this.playerWW = playerWW;
        this.item = item;
        this.enchants = enchants;
        this.finalEnchants = finalEnchants;
    }

    public IPlayerWW getPlayerWW() {
        return playerWW;
    }

    public GameItem getItem() {
        return item;
    }

    public Map<UniversalEnchantment, Integer> getEnchants() {
        return enchants;
    }

    public Map<UniversalEnchantment, Integer> getFinalEnchants() {
        return finalEnchants;
    }
}
