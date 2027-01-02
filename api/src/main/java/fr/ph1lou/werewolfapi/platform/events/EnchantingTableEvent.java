package fr.ph1lou.werewolfapi.platform.events;

/**
 * Un joueur enchante un item à la table. L'item n'est prêt qu'au tick suivant : attendre avant d'appeler
 * {@link #setEnchantments}.
 */
public interface EnchantingTableEvent extends ItemEnchantingEvent {
}
