package org.a2s.wanted.Commands;

import com.sun.jdi.connect.Connector;
import org.a2s.wanted.Managers.copManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.a2s.wanted.Managers.copManager;
import org.bukkit.entity.Player;

import java.util.Random;

public class spawnPolice implements CommandExecutor {

    private final copManager copManager;

    public spawnPolice(copManager copManager) {
        this.copManager = copManager;
    }


    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        int amount = 1;
        double radius = 10.0;
        Random rand = new Random();

        if (args.length == 0) {
            if (sender instanceof Player player) {
                for (int i = 0; i < amount; i++) {
                    double baseAngle = 2 * Math.PI * i / amount;
                    double angleJitter = (rand.nextDouble() - 0.5) * 0.5;
                    double finalAngle = baseAngle + angleJitter;

                    double radiusJitter = (rand.nextDouble() - 0.5) * 4.0;
                    double finalRadius = radiusJitter * radius;

                    double x = Math.cos(finalAngle) * finalRadius;
                    double z = Math.sin(finalAngle) * finalRadius;

                    Location spawnLoc = player.getLocation().clone().add(x, 0, z);
                    spawnLoc.setY(player.getLocation().getWorld().getHighestBlockYAt(spawnLoc)+1);
                    spawnLoc.setDirection(player.getLocation().subtract(spawnLoc).toVector());

                    copManager.spawnCop(spawnLoc, player);
                }
                player.sendMessage(ChatColor.GREEN + "Sent police after " + player.getName());
            }else{
                sender.sendMessage(ChatColor.RED + "The console can't spawn police on itself, silly");
            }
        }

        if (args.length == 1 && Bukkit.getPlayer(args[0]) != null) {
            Player target = Bukkit.getPlayer(args[0]);
            for (int i = 0; i < amount; i++) {
                double baseAngle = 2 * Math.PI * i / amount;
                double angleJitter = (rand.nextDouble() - 0.5) * 0.5;
                double finalAngle = baseAngle + angleJitter;

                double radiusJitter = (rand.nextDouble() - 0.5) * 4.0;
                double finalRadius = radiusJitter * radius;

                double x = Math.cos(finalAngle) * finalRadius;
                double z = Math.sin(finalAngle) * finalRadius;

                Location spawnLoc = target.getLocation().clone().add(x, 0, z);
                spawnLoc.setY(target.getLocation().getWorld().getHighestBlockYAt(spawnLoc)+1);
                spawnLoc.setDirection(target.getLocation().subtract(spawnLoc).toVector());

                copManager.spawnCop(spawnLoc, target);
            }
        } else if (args.length == 1 && Bukkit.getPlayer(args[0]) == null) {
            if (sender instanceof Player player) {
                try {
                    int spawnAmount = Integer.parseInt(args[0]);
                    for (int i = 0; i < spawnAmount; i++) {
                        double baseAngle = 2 * Math.PI * i / spawnAmount;
                        double angleJitter = (rand.nextDouble() - 0.5) * 0.5;
                        double finalAngle = baseAngle + angleJitter;

                        double radiusJitter = (rand.nextDouble() - 0.5) * 4.0;
                        double finalRadius = radiusJitter * radius;

                        double x = Math.cos(finalAngle) * finalRadius;
                        double z = Math.sin(finalAngle) * finalRadius;

                        Location spawnLoc = player.getLocation().clone().add(x, 0, z);
                        spawnLoc.setY(player.getLocation().getWorld().getHighestBlockYAt(spawnLoc)+1);
                        spawnLoc.setDirection(player.getLocation().subtract(spawnLoc).toVector());

                        copManager.spawnCop(spawnLoc, player);
                    }
                } catch (NumberFormatException e){
                    sender.sendMessage(ChatColor.RED + "Unknown player or invalid number.");
                }
            }else{
                sender.sendMessage(ChatColor.RED + "The console can't spawn police on itself, silly");
            }
        }




        return true;
    }
}
