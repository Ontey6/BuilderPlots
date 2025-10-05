package com.wargear.builderPlots.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

// TODO soll laut Angaben "//schem save <name> <typ>" sein
public class SchemSaveCommand implements CommandExecutor {
   
   @Override
   public boolean onCommand(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, String[] args) {
      if(!(sender instanceof final Player player)) {
         sender.sendMessage("Dieser Command kann nur von Spielern ausgeführt werden!");
         return true;
      }
      
      if(args.length < 1) {
         player.sendMessage("/schemsave <Typ>");
         return true;
      }
      String type = args[0].toLowerCase();
      // TODO: FAWE Schematic save
      player.sendMessage("§aSchematic gespeichert mit Typ: " + type);
      return true;
   }
}
