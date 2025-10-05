package com.wargear.builderPlots;

import com.wargear.builderPlots.commands.*;
import com.wargear.builderPlots.listeners.*;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class Main extends JavaPlugin {
   
   public static final Map<UUID, PermissionAttachment> attachments = new HashMap<>();
   public static Main instance;
   public static PluginManager pm;
   
   @Override
   public void onEnable() {
      instance = this;
      pm = getServer().getPluginManager();
      
      load();
   }
   
   @SuppressWarnings("DataFlowIssue")
   private void load() {
      pm.registerEvents(new WorldChangeListener(), instance);
      pm.registerEvents(new QuitListener(), instance);
      
      getCommand("bau").setExecutor(new BauCommand());
      getCommand("schemsave").setExecutor(new SchemSaveCommand());
   }
   
   public static void addPermanentPermission(Player player, String permission) {
      PermissionAttachment newAtt = player.addAttachment(Main.instance);
      
      newAtt.setPermission(permission, true);
   }
   
   public static void removePermission(Player player, String permission) {
      PermissionAttachment newAtt = player.addAttachment(Main.instance);
      
      newAtt.unsetPermission(permission);
   }
}