package org.a2s.wanted.Traits;

import net.citizensnpcs.api.trait.Trait;
import org.bukkit.Location;
import org.bukkit.Material;

public class SwimmingTrait extends Trait {

    private boolean inWater = false;

    public SwimmingTrait() {
        super("swimming-trait");
    }

    @Override
    public void run() {
        if (!npc.isSpawned()) return;

        Location loc = npc.getEntity().getLocation();

        boolean water =
                loc.getBlock().isLiquid() ||
                        loc.clone().add(0, 1, 0).getBlock().isLiquid();

        if (water && !inWater) {
            enableWaterMode();
            inWater = true;
        }

        if (!water && inWater) {
            disableWaterMode();
            inWater = false;
        }
    }

    private void enableWaterMode() {
        npc.getNavigator().getLocalParameters()
                .avoidWater(false)
                .speedModifier(2.0f);
        npc.setFlyable(true);
    }

    private void disableWaterMode() {
        npc.getNavigator().getLocalParameters()
                .avoidWater(true)
                .speedModifier(1.5f);
        npc.setFlyable(false);
    }
}