package com.realgotqkura.pluginCreationQOL;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.ArrayList;
import java.util.List;

public class QOLCMDTabComp implements TabCompleter {
    @Override
    public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] strings) {
        if(s.equalsIgnoreCase("plugin_qol_settings")){
            List<String> args = new ArrayList<>();
            args.add("disableMobSpawning");
            return args;
        }
        return List.of();
    }
}
