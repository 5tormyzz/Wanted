package org.a2s.wanted.Listeners;

import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import org.a2s.wanted.Managers.copManager;
import org.a2s.wanted.Managers.wantedManager;
import org.a2s.wanted.Wanted;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Effect;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.UUID;

public class playerListener implements Listener {

    private final wantedManager wantedManager;


    public playerListener(wantedManager wantedManager) {
        this.wantedManager = wantedManager;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        wantedManager.initPlayer(event.getPlayer());
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        final String victimUUID = victim.getUniqueId().toString();
        Player killer = victim.getKiller();

        new BukkitRunnable() {
            @Override
            public void run() {
                for (NPC npc : CitizensAPI.getNPCRegistry()) {
                    String plainName = ChatColor.stripColor(npc.getName());
                    if (!plainName.equalsIgnoreCase("Cop")) continue;

                    Object data = npc.data().get("target-uuid");

                    if (data != null && data.toString().equals(victimUUID)) {

                        if (copManager.activeTasks.containsKey(npc)) {
                            copManager.activeTasks.get(npc).cancel();
                            copManager.activeTasks.remove(npc);
                        }

                        npc.destroy();
                        Bukkit.getLogger().info("[Wanted] Succesfully removed cop(s)");
                        killer.sendMessage(ChatColor.RED + "You got caught and lost $");
                    }
                }
            }
        }.runTaskLater(Wanted.getInstance(), 1L);
    }
}

