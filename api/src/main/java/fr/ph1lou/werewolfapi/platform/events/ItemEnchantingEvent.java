package fr.ph1lou.werewolfapi.platform.events;

import fr.ph1lou.werewolfapi.enums.UniversalEnchantment;
import fr.ph1lou.werewolfapi.platform.GameItem;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Un item reçoit des enchantements, à la table ou à l'enclume.
 */
public interface ItemEnchantingEvent extends PlayerEvent {

    /**
     * @return l'item sans ses enchantements
     */
    GameItem getItem();

    /**
     * @return les enchantements connus de l'API
     */
    Map<UniversalEnchantment, Integer> getEnchantments();

    /**
     * Remplace les enchantements connus de l'API ; les autres restent. Un niveau de 0 retire l'enchantement.
     */
    void setEnchantments(@NotNull Map<UniversalEnchantment, Integer> enchantments);
}
