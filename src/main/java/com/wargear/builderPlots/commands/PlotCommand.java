package com.wargear.builderPlots.commands;

import com.wargear.builderPlots.api.ontey.command.Command;
import org.bukkit.*;
import org.bukkit.entity.Player;

import java.io.*;
import java.util.List;
import java.util.UUID;

import static com.wargear.builderPlots.Main.plots;

public class PlotCommand {
   
   public static void register() {
      Command cmd = new Command("builderplots", "plot");
      cmd.setDescription("Plot command");
      cmd.setUsage("/<command> [tp|add|remove] [player]");
      cmd.setAliases("bau", "realm", "realm");
      
      // /plot
      cmd.setSignature("|tp", (sender, label, args) -> {
         if(!(sender instanceof Player p))
            return;
         Location loc = plots.computeIfAbsent(p.getUniqueId(), id -> fetchPlot(p).getSpawnLocation());
         p.teleport(loc);
         p.sendMessage("§aTeleported to your plot.");
      });
      
      // /plot tp <player>
      cmd.setSignature("tp \\S+", (sender, label, args) -> {
         if(!(sender instanceof Player p))
            return;
         OfflinePlayer target = getPlayer(args[1]);
         if(target == null) {
            p.sendMessage("§cPlayer not found.");
            return;
         }
         UUID targetId = target.getUniqueId();
         if(!p.hasPermission("builderplots." + targetId)) {
            p.sendMessage("§cYou don't have permission to access this plot.");
            return;
         }
         Location loc = plots.get(targetId);
         if(loc == null) {
            p.sendMessage("§cTarget has no plot.");
            return;
         }
         p.teleport(loc);
         p.sendMessage("§aTeleported to " + target.getName() + "'s plot.");
      });
      
      // /plot add <player>
      cmd.setSignature("add \\S+", (sender, label, args) -> {
         if(!(sender instanceof Player p))
            return;
         String target = args[1];
         if(!matchesPlayer(target)) {
            p.sendMessage("§cPlayer not found.");
            return;
         }
         Bukkit.dispatchCommand(Bukkit.getConsoleSender(),
           "lp user " + target + " permission set builderplots." + p.getUniqueId() + " true");
         p.sendMessage("§aAdded " + target + " to your plot.");
      });
      
      // /plot remove <player>
      cmd.setSignature("remove \\S+", (sender, label, args) -> {
         if(!(sender instanceof Player p))
            return;
         String target = args[1];
         if(!matchesPlayer(target)) {
            p.sendMessage("§cPlayer not found.");
            return;
         }
         Bukkit.dispatchCommand(Bukkit.getConsoleSender(),
           "lp user " + target + " permission unset builderplots." + p.getUniqueId());
         p.sendMessage("§cRemoved " + target + " from your plot.");
      });
      
      cmd.setTab(1, List.of("tp", "add", "remove"), "");
      cmd.setRuntimeTab(2, (sender, label, args) ->
        Bukkit.getOnlinePlayers().stream().map(Player::getName).toList(), "tp", "add", "remove");
      
      cmd.register();
   }
   
   public static OfflinePlayer getPlayer(String name) {
      for(OfflinePlayer p : Bukkit.getOfflinePlayers())
         if(name.equals(p.getName()))
            return p;
      
      return null;
   }
   
   public static boolean matchesPlayer(String name) {
      return name.matches("^[a-zA-Z0-9_]{3,16}$");
   }
   
   public static World fetchPlot(Player player) {
      String name = "bau_" + player.getUniqueId();
      World world = Bukkit.getWorld(name);
      if(world != null)
         return world; // already loaded
      
      player.sendMessage("§eYour plot is being created");
      player.sendMessage("§aJust sit back a second and wait for it to be generated...");
      return cloneWorld("bau", name);
   }
   
   public static World cloneWorld(String sourceName, String targetName) {
      try {
         File src = new File(Bukkit.getWorldContainer(), sourceName);
         File dest = new File(Bukkit.getWorldContainer(), targetName);
         
         if(dest.exists())
            throw new InternalError("World to clone already exists. this should have been asserted before, this might be the dev's fault.");
         
         copyDirectory(src, dest);
         
         WorldCreator creator = new WorldCreator(targetName);
         return creator.createWorld();
      } catch(IOException e) {
         throw new IllegalStateException("Can't generate new directory for file");
      }
   }
   
   private static void copyDirectory(File src, File dest) throws IOException {
      if(src.isDirectory()) {
         if(!dest.exists())
            dest.mkdirs();
         for(String file : src.list())
            copyDirectory(new File(src, file), new File(dest, file));
      } else {
         try(InputStream in = new FileInputStream(src); OutputStream out = new FileOutputStream(dest)) {
            in.transferTo(out);
         }
      }
   }
   
   private static String bauPerm(UUID uuid) {
      return "bau." + uuid;
   }
}
