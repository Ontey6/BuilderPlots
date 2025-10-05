package com.wargear.builderPlots.commands;

import com.wargear.builderPlots.Main;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class BauCommand implements TabExecutor {
   
   private static final String pref = "bau_";
   
   @Override
   public boolean onCommand(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, String[] args) {
      if(!(sender instanceof final Player player)) {
         sender.sendMessage("Dieser Command kann nur von Spielern ausgeführt werden!");
         return true;
      }
      
      String safeName = pref + player.getUniqueId();
      World world = Bukkit.getWorld(safeName);
      
      if(args.length == 0 || (args.length == 1 && args[0].equals("tp"))) {
         if(world != null) {
            tp(player, player);
            return true;
         }
         makeWorld(safeName);
         runAsync(player, safeName);
         return true;
      }
      
      if(args.length == 2) {
         Player p = Bukkit.getPlayer(args[1]);
         if(p == null) {
            player.sendMessage("§cDer gegebene Spieler wurde nicht gefunden");
            return true;
         }
         switch(args[0]) {
            case "tp" -> tp(player, p);
            case "addmember" -> {
               Main.addPermanentPermission(p, "builderplots.bau." + player.getUniqueId());
               player.sendMessage("§e" + p.getName() + "§a wurde zu deinem Bau hinzugefügt");
            }
            case "delmember" -> {
               Main.removePermission(p, "builderplots.bau." + player.getUniqueId());
               player.sendMessage("§e" + p.getName() + "§a wurde von deinem Bau entfernt");
            }
         }
         return true;
      }
      
      return false;
   }
   
   @Override
   public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, String[] args) {
      if(args.length == 1)
         return dynamic(args, "tp", "addmember", "delmember");
      if(args.length == 2)
         return players(args);
      return List.of();
   }
   
   private static List<String> dynamic(String[] args, String... tab) {
      List<String> out = new ArrayList<>(Arrays.asList(tab));
      out.removeIf(str -> !str.startsWith(args[args.length - 1]));
      return out;
   }
   
   private List<String> players(String[] args) {
      List<String> out = new ArrayList<>();
      
      for(Player player : Bukkit.getOnlinePlayers())
         if(player.getName().startsWith(args[args.length - 1]))
            out.add(player.getName());
      
      return out;
   }
   
   private void tp(Player player, OfflinePlayer plotOwner) {
      String uuid = pref + plotOwner.getUniqueId();
      World world = Bukkit.getWorld(uuid);
      if(
        world == null
        || !world.getName().equals(uuid)
        || !player.hasPermission(bauPerm(plotOwner.getUniqueId()))) {
         
         makeWorld(uuid);
         runAsync(player, uuid);
         return;
      }
      
      Location loc = world.getSpawnLocation();
      player.teleport(loc);
   }
   
   private void setBuildPermissions(Player player, String worldName) {
      PermissionAttachment att = Main.attachments.remove(player.getUniqueId());
      if(att != null)
         player.removeAttachment(att);
      
      PermissionAttachment newAtt = player.addAttachment(Main.instance);
      newAtt.setPermission("bau." + worldName + ".owner", true);
      newAtt.setPermission("worldedit.*", true);
      Main.attachments.put(player.getUniqueId(), newAtt);
   }
   
   private void runAsync(Player player, String safeName) {
      // asynchron
      new BukkitRunnable() {
         int tries = 0;
         
         public void run() {
            World newWorld = Bukkit.getWorld(safeName);
            if(newWorld != null) {
               // teleport + permissions
               player.teleport(newWorld.getSpawnLocation());
               setBuildPermissions(player, safeName);
               player.sendMessage("§aWillkommen in deinem Bau!");
               cancel();
               return;
            }
            tries++;
            if(tries > 20) { // ~20 * 5 ticks = 100 ticks = 5s timeout
               player.sendMessage("§cWelt konnte nicht geladen werden. Schau Console/Multiverse.");
               cancel();
            }
         }
      }.runTaskTimer(Main.instance, 5L, 5L);
   }
   
   private void makeWorld(String safeName) {
      String mvCommand = "mv clone bau " + safeName;
      Bukkit.dispatchCommand(Bukkit.getConsoleSender(), mvCommand);
   }
   
   //TODO migrate to format "bau.<uuid>"
   private String bauPerm(UUID uuid) {
      return "builderplots.bau." + uuid;
   }
}