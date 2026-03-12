package com.howlstudio.speedboost;
import com.hypixel.hytale.server.core.command.system.CommandManager;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
/** SpeedBoost — Toggle speed boost mode with /speed. Configurable tiers: slow, normal, fast, ultra. */
public final class SpeedBoostPlugin extends JavaPlugin {
    public SpeedBoostPlugin(JavaPluginInit init){super(init);}
    @Override protected void setup(){
        System.out.println("[SpeedBoost] Loading...");
        SpeedManager mgr=new SpeedManager(getDataDirectory());
        new SpeedListener(mgr).register();
        CommandManager.get().register(mgr.getSpeedCommand());
        System.out.println("[SpeedBoost] Ready.");
    }
    @Override protected void shutdown(){System.out.println("[SpeedBoost] Stopped.");}
}
