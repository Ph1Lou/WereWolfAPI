package fr.ph1lou.werewolfapi.platform;

import fr.ph1lou.werewolfapi.enums.UniversalPotionEffectType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Un effet d'une potion.
 */
public interface PotionDose {

    /**
     * @return null si l'API ne connaît pas cet effet
     */
    @Nullable
    UniversalPotionEffectType getType();

    /**
     * @return la durée en ticks, 1 pour un effet immédiat
     */
    int getDuration();

    int getAmplifier();

    /**
     * Donne l'effet comme le ferait le serveur.
     */
    void give(@NotNull OnlinePlayer player);
}
