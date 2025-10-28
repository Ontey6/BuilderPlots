package com.wargear.builderPlots.api.ontey.log;

import java.util.logging.Logger;

public class Log {
   
   private static final Logger log = Logger.getLogger("Minecraft");
   
   public static void info(String message) {
      log.info("[BuilderPlots] " + message);
   }
   
   public static void info(String... messages) {
      for(String msg : messages)
         info(msg);
   }
   
   public static void warning(String message) {
      log.warning("[BuilderPlots] " + message);
   }
   
   public static void warning(String... messages) {
      for(String msg : messages)
         warning(msg);
   }
   
   public static void error(String message) {
      log.severe("[BuilderPlots] " + message);
   }
   
   public static void error(String... messages) {
      for(String msg : messages)
         error(msg);
   }
}
