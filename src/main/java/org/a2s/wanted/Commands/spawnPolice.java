package org.a2s.wanted.Commands;

import org.a2s.wanted.Managers.copManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Random;

public class spawnPolice implements CommandExecutor {

    private final copManager copManager;
    private final Random rand = new Random(); // Define the random generator

    public spawnPolice(copManager copManager) {
        this.copManager = copManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        Player target = null;
        int spawnAmount = 1;

        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(ChatColor.RED + "The console can't spawn police on itself, silly");
                return true;
            }
            target = (Player) sender;
        } else {
            target = Bukkit.getPlayer(args[0]);

            if (target == null) {
                if (sender instanceof Player player) {
                    try {
                        spawnAmount = Integer.parseInt(args[0]);
                        target = player;
                    } catch (NumberFormatException e) {
                        sender.sendMessage(ChatColor.RED + "Unknown player or invalid number.");
                        return true;
                    }
                } else {
                    sender.sendMessage(ChatColor.RED + "Unknown player.");
                    return true;
                }
            } else if (args.length == 2) {
                try {
                    spawnAmount = Integer.parseInt(args[1]);
                } catch (NumberFormatException e) {
                    sender.sendMessage(ChatColor.RED + "Invalid number.");
                    return true;
                }
            }
        }

        if (target != null) {
            spawnPoliceCircle(target, spawnAmount);
            sender.sendMessage(ChatColor.GREEN + "Sent " + spawnAmount + " police after " + target.getName());
        }

        return true;
    }

    private void spawnPoliceCircle(Player target, int count) {
        for (int i = 0; i < count; i++) {
            float radius = 10;

            double finalAngle = (2 * Math.PI * i / count) + (rand.nextDouble() - 0.5) * 0.5;
            double finalRadius = (rand.nextDouble() - 0.5) * 4.0 * radius;

            double x = Math.cos(finalAngle) * finalRadius;
            double z = Math.sin(finalAngle) * finalRadius;

            Location spawnLoc = target.getLocation().clone().add(x, 0, z);
            spawnLoc.setY(spawnLoc.getWorld().getHighestBlockYAt(spawnLoc) + 1);

            spawnLoc.setDirection(target.getLocation().subtract(spawnLoc).toVector());

            copManager.spawnCop(spawnLoc, target);
        }
    }
}