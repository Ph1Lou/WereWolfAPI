package fr.ph1lou.werewolfapi.versions;


import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.hover.content.Text;

public class VersionUtils_1_16 extends VersionUtils_1_15 {

    @Override
    protected HoverEvent createHoverText(String hover) {
        return new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Text(hover));
    }
}
