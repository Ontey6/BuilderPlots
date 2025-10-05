package com.wargear.builderPlots.listeners;

import com.wargear.builderPlots.Main;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.permissions.PermissionAttachment;

public class WorldChangeListener implements Listener {
   
   private static final String pref = "bau_";
   
   @EventHandler
   public void onWorldChange(PlayerChangedWorldEvent event) {
      Player player = event.getPlayer();
      String from = event.getFrom().getName();
      String to = player.getWorld().getName();
      
      // Permissions entfernen beim Verlassen
      if(from.startsWith(pref)) {
         PermissionAttachment att = Main.attachments.remove(player.getUniqueId());
         if (att != null)
            player.removeAttachment(att);
      }
      
      // Zugriff nur auf eigenen Bau und alle anderen dimensionen
      if(
        !to.startsWith(pref)
        || to.equals(pref + player.getUniqueId())
        || (to.length() > 4 && player.hasPermission("builderplots.bau." + to.substring(4)))
      ) return; // kann welt joinen
      
      // Zurück zum spawn oder kick (auf sicher)
      World def = Bukkit.getWorld("world");
      if(def == null) {
         player.kick(Component.text("Du hast keinen Zugriff auf diese Welt!\nSag den Devs bescheid, dieser Screen ist ein Bug"));
         return;
      }
      player.teleport(def.getSpawnLocation());
      player.sendMessage("§cDu hast keinen Zugriff auf diese Welt!");
   }
}
