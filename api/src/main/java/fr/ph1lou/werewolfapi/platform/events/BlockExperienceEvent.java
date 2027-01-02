package fr.ph1lou.werewolfapi.platform.events;

/**
 * Un bloc cassé ou un four donne de l'expérience.
 */
public interface BlockExperienceEvent {

    int getExperience();

    void setExperience(int experience);
}
