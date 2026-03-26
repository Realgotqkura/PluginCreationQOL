package com.realgotqkura.pluginCreationQOL;

import org.bukkit.*;
import org.bukkit.block.Biome;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.logging.Level;

public final class PluginCreationQOL extends JavaPlugin implements Listener {

    /**
     * Features:
     *
     * 1. Slime Remover
     * 2. Creative mode for ops on reload and join
     */
    public static PluginCreationQOL instance;

    @Override
    public void onEnable() {
        this.saveDefaultConfig();
        instance = this;
        Bukkit.getLogger().log(Level.INFO, "Enabling PluginCreationQOL");

        this.getServer().getPluginManager().registerEvents(this, this);
        this.getCommand("plugin_qol_settings").setExecutor(new QOLCommand());
        this.getCommand("plugin_qol_settings").setTabCompleter(new QOLCMDTabComp());

        new BukkitRunnable(){

            @Override
            public void run() {
                for(Player player : Bukkit.getOnlinePlayers()){
                    if(player.isOp()) {
                        player.setGameMode(GameMode.CREATIVE);
                        player.getWorld().setTime(3000);
                        player.getWorld().setWeatherDuration(0);
                        player.getWorld().setStorm(false);
                        player.getWorld().setGameRule(GameRule.DO_DAYLIGHT_CYCLE, false);
                    }
                }
                cancel();
            }

        }.runTaskLater(this, 5);
    }

    @Override
    public void onDisable() {
        Bukkit.getLogger().log(Level.INFO, "Disabling PluginCreationQOL");
    }


    @EventHandler
    public void fkingSlimeDie(CreatureSpawnEvent event){
        if(!event.getLocation().isWorldLoaded()) return;

        if(this.getConfig().getBoolean("settings.disableMobSpawning")){
            event.setCancelled(true);
            return;
        }

        World world = event.getLocation().getWorld();

        if(world.getWorldType() == WorldType.FLAT && event.getEntityType() == EntityType.SLIME){
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void join(PlayerJoinEvent event){
        if(event.getPlayer().isOp()) event.getPlayer().setGameMode(GameMode.CREATIVE);
    }


    @EventHandler
    public void stopHunger(PlayerInteractEvent event){
        if(event.getPlayer().isOp()) event.getPlayer().setFoodLevel(20);
    }
}
