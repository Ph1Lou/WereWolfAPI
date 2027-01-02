package fr.ph1lou.werewolfapi.platform.events;

/**
 * Un joueur emprunte un portail. Distinct de {@link PlayerTeleportationEvent} : une méthode qui demande l'un ne reçoit
 * pas l'autre, il faut écouter les deux pour bloquer un portail sur toutes les versions.
 */
public interface PlayerPortalCrossingEvent extends PlayerTeleportationEvent {
}
