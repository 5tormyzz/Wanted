package org.a2s.wanted.Commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.a2s.wanted.Managers.wantedManager;
import org.bukkit.entity.Player;

public class wantedLevel implements CommandExecutor {

    private final wantedManager wantedManager;

    public wantedLevel(wantedManager wantedManager) {
        this.wantedManager = wantedManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {


        if (args.length == 0) {
            if (sender instanceof Player player) {
                int level = wantedManager.getWantedLevel(player);
                player.sendMessage(ChatColor.WHITE + "Your wanted level is: " + ChatColor.RED + level);
            }else{
             sender.sendMessage(ChatColor.RED + "The console can't have a wanted level, silly.");
            }
        }

        if (args.length == 1 && Bukkit.getPlayer(args[0]) != null) {
            Player target = Bukkit.getPlayer(args[0]);
            sender.sendMessage(ChatColor.WHITE + target.getName() + "'s wanted level is: " + ChatColor.RED + wantedManager.getWantedLevel(target));
        } else if (args.length == 1 && Bukkit.getPlayer(args[0]) == null) {
            if (sender instanceof Player player) {
                try {
                    String input0 = args[0];
                    int level = Integer.parseInt(input0);
                    wantedManager.setWantedLevel(player, level);
                    player.sendMessage(ChatColor.WHITE + "Your new wanted level is: " + ChatColor.RED + level);
                } catch (NumberFormatException e) {
                    sender.sendMessage(ChatColor.RED + "Unknown player or invalid wanted level!");
                }
            }else{
                sender.sendMessage(ChatColor.RED + "The console can't set their own wanted level, silly.");
            }
        }

        if (args.length == 2) {
            String input1 = args[1];
            Player target = Bukkit.getPlayer(args[0]);
            try{
                int level = Integer.parseInt(input1);
                wantedManager.setWantedLevel(target, level);
                sender.sendMessage(ChatColor.WHITE + target.getName() + "'s new wanted level is: " + ChatColor.RED + level);
            }catch(NumberFormatException e){
                sender.sendMessage(ChatColor.RED + "Unknown player or invalid wanted level!");
            }

        }

        return true;
    }

}
