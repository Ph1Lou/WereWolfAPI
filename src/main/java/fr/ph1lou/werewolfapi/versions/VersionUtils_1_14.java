package fr.ph1lou.werewolfapi.versions;


import fr.ph1lou.werewolfapi.GetWereWolfAPI;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

public class VersionUtils_1_14 extends VersionUtils_1_13 {

    @Override
    public String limitInventoryTitle(String title) {
        return title;
    }

    @Override
    public void sendTabTitle(@NotNull Player player, @NotNull String header, @NotNull String footer) {
        if (!footer.contains(VersionUtils.CREATOR) && !header.contains(VersionUtils.CREATOR)) {
            footer += "\n§7Plugin made by §bPh1Lou";
        }
        player.setPlayerListHeaderFooter(header, footer);
    }

    @Override
    public void setChunkForceLoaded(World world, int x, int z, boolean forced) {
        GetWereWolfAPI api = Bukkit.getServer().getServicesManager().load(GetWereWolfAPI.class);
        if (api == null) {
            throw new RuntimeException("WereWolfPlugin not loaded");
        }
        try {
            if (forced) {
                world.addPluginChunkTicket(x, z, (Plugin) api);
            } else {
                world.removePluginChunkTicket(x, z, (Plugin) api);
            }
        } catch (NoSuchMethodError e) {
            // Les tickets de plugin n'arrivent qu'en 1.14.4.
            world.setChunkForceLoaded(x, z, forced);
        }
    }
}

