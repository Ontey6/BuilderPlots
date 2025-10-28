package com.wargear.builderPlots;

import com.wargear.builderPlots.commands.PlotCommand;
import com.wargear.builderPlots.commands.ReopCommand;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

public class Main extends JavaPlugin {
   
   public static final Map<UUID, Location> plots = new HashMap<>();
   
   public static Main instance;
   
   @Override
   public void onEnable() {
      instance = this;
      
      // load offline players to reduce waiting times on command
      Bukkit.getOfflinePlayers();
      
      PlotCommand.register();
      ReopCommand.register();
   }
}
