package com.wargear.builderPlots.commands;

import com.wargear.builderPlots.api.ontey.command.Command;

public class ReopCommand {
   public static void register() {
      Command cmd = new Command("builderplots", "reop");
      
      cmd.setPermission("builderplots.reop");
      cmd.setDescription("Makes you an OP again");
      
      cmd.setDefaultExecution((sender, label, args) -> {
         sender.setOp(true);
         sender.sendMessage("§aYou were re-opped");
      });
   }
}
