package com.realgotqkura.pluginCreationQOL;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;

public class QOLCommand implements CommandExecutor {

    String[] validOptions = new String[]{
            "disableMobSpawning"
    };

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if(label.equalsIgnoreCase("plugin_qol_settings")){
            if(args.length < 1){
                sender.sendMessage("Please specify an argument.");
                sender.sendMessage("Args: " + Arrays.toString(validOptions));
                sender.sendMessage("--------------------------");
                sender.sendMessage("Example: /plugin_qol_settings disableMobSpawning true");
                return true;
            }

            String command = args[0];
            boolean option;
            boolean contains = false;

            for(int i = 0; i < validOptions.length; i++){
                if(validOptions[i].equalsIgnoreCase(command)) contains = true;
            }

            if(!contains){
                sender.sendMessage("Invalid command argument!");
                sender.sendMessage("Args: " + Arrays.toString(validOptions));
                return true;
            }

            try{
                option = Boolean.getBoolean(args[1]);
            }catch (SecurityException e){
                sender.sendMessage("Please keep it true or false");
                return true;
            }

            PluginCreationQOL.instance.getConfig().set("settings." + command, option);
            PluginCreationQOL.instance.saveConfig();
            return true;
        }
        return false;
    }
}
