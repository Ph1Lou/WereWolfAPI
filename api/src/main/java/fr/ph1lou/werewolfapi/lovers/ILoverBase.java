package fr.ph1lou.werewolfapi.lovers;

import fr.ph1lou.werewolfapi.platform.GameListener;

public interface ILoverBase extends GameListener {

    boolean isKey(String key);

    /**
     * Get the lover type key
     *
     * @return the string key
     */
    String getKey();

    String getColor();
}
