package com.wargear.builderPlots.listeners;

import com.wargear.builderPlots.Main;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.permissions.PermissionAttachment;

public class QuitListener implements Listener {
   
   @EventHandler
   public void onQuit(PlayerQuitEvent e) {
      Player player = e.getPlayer();
      PermissionAttachment att = Main.attachments.remove(player.getUniqueId());
      if(att != null)
         player.removeAttachment(att);
   }
}
