package org.a2s.wanted.Managers;

import org.a2s.wanted.Traits.SwimmingTrait;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.trait.trait.Equipment;
import net.citizensnpcs.trait.SkinTrait;
import org.bukkit.*;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.a2s.wanted.Wanted;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scheduler.BukkitTask;

import java.util.*;


public class copManager implements Listener {

    private static final Set<UUID> messagedPlayers = new HashSet<>();
    public static final Map<NPC, BukkitTask> activeTasks = new HashMap<>();

    public void spawnCop(Location location, Player target){

        NPC cop = CitizensAPI.getNPCRegistry().createNPC(EntityType.PLAYER, ChatColor.AQUA + "Cop");
        cop.setProtected(false);

        cop.data().set("target-uuid", target.getUniqueId().toString());
        cop.data().set(NPC.Metadata.SWIM, true);

        cop.addTrait(SwimmingTrait.class);

        SkinTrait skin = cop.getOrAddTrait(SkinTrait.class);
        skin.setSkinPersistent("police", "eWhHs2rmiK6k6Z3aym6tAM9T6wQ8de6BNvXtxMN9jqSFu1glAk+9MIO0uR0la3hbb4Wd4c1X54KnKzmgguICzQgEr+ChGB5AYRfzj3GVD7z8LhVnxyKIIAcH7b+HbbLxESc/I5WpJaiWs3xg4w7rUKhvkHslSuWlaO4w4oRtlvxfwLo0/NK6iDIRzYyCn0JFcG4J9gcXbT4SWWcMTgxQeO4y7X/smm69fYO4FOnSfcaOrkijQTbKp/Giq0q+VOPXoQqyFFekFYzDmXEGdXjTiEjbucMt0uR18UC8Rib5Ucv9Q8f+PikQ/0U0kBuS+rGxBxh0rEBN4YC1XoZFEqkYdWhJRVhqCNkkf8KELxKdJC6NgXAx5GgSy0HKOkGGjwqdg7l6IxkB7NMekBPbj03O71lb1gRW1dEfYFxt/NCnmReWMiKVkMv/M+Dub3odle7E0ZeCy6DLt6Wi30piCbmOBr0t3B8ULqswSrglto/VjhVZkIXWryqcihN/w1iSTMc+Efk6AWikOmoIIPu9I1ILZD+kdz00oz3YBksJrLg2nYoAQ6UJ3Q9Hbm3wRMecgDT4S5+ngBKaVCf47yvJntKRL4nwLBwIIucI2BYndspvanUsz3EMMx7K8Y/uSga24cUIs294/XJqDNx68fBWGBmQTHqolelG7jSikGNMBQ5r3CQ=", "ewogICJ0aW1lc3RhbXAiIDogMTczNTQ5Nzk1MDc1MCwKICAicHJvZmlsZUlkIiA6ICJjNWY3OWQ3ODkyNDA0ZGMwOGVhZjZiZDVlNGM4ZGYyYyIsCiAgInByb2ZpbGVOYW1lIiA6ICJMb25naG9ybnM3MDkiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTIwYzMwNjRmY2I3NzM2MTc2M2NmOWYwYzk3MDBjOWUzZGE2Y2RlODc4NzQ1YjFkYWY4YWY0MjY0NzAxZTlhOCIKICAgIH0KICB9Cn0=");

        Equipment equipment = cop.getOrAddTrait(Equipment.class);
        equipment.set(Equipment.EquipmentSlot.HAND, new ItemStack(Material.COPPER_SWORD));

        cop.spawn(location);

        Bukkit.getScheduler().runTaskLater(Wanted.getInstance(), () -> {
            if(cop.isSpawned() && cop.getEntity() != null) {

                NamespacedKey key = new NamespacedKey(Wanted.getInstance(), "target-uuid");
                cop.getEntity().getPersistentDataContainer().set(key, PersistentDataType.STRING, target.getUniqueId().toString());

                cop.getNavigator().getLocalParameters()
                        .range(100f)
                        .avoidWater(false)
                        .useNewPathfinder(false)
                        .pathDistanceMargin(0.0)
                        .distanceMargin(1.0)
                        .stuckAction(null)
                        .stationaryTicks(600)
                        .speedModifier(1.5f);

                cop.data().set(NPC.Metadata.PATHFINDER_OPEN_DOORS, true);

                cop.getNavigator().setTarget(target, true);
            }
        }, 1L);

        messagedPlayers.remove(target.getUniqueId());

        BukkitTask timer = Bukkit.getScheduler().runTaskLater(Wanted.getInstance(), () ->{
           if(cop != null && cop.isSpawned()) {
               cop.getStoredLocation().getWorld().playEffect(cop.getStoredLocation(), Effect.SMOKE, 4);

               if(!messagedPlayers.contains(target.getUniqueId())) {
                   target.sendMessage(ChatColor.RED + "You got away this time...");
                   messagedPlayers.add(target.getUniqueId());
               }

               cop.destroy();
               activeTasks.remove(cop);

           }
        }, 800L);

        activeTasks.put(cop, timer);

    }

    @EventHandler
    public void onNPCDamage(EntityDamageByEntityEvent event) {
        if (CitizensAPI.getNPCRegistry().isNPC(event.getDamager())) {
            NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getDamager());

            if (npc.getName().equalsIgnoreCase("Cop")) {
                double customDamage = 10.0;
                event.setDamage(customDamage);
            }
        }
    }


}
