package org.a2s.wanted;

import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.trait.TraitInfo;
import org.a2s.wanted.Commands.spawnPolice;
import org.a2s.wanted.Commands.wantedLevel;
import org.a2s.wanted.Traits.SwimmingTrait;
import org.bukkit.plugin.java.JavaPlugin;
import org.a2s.wanted.Managers.wantedManager;
import org.a2s.wanted.Managers.copManager;
import org.a2s.wanted.Listeners.playerListener;

public final class Wanted extends JavaPlugin {
    private static Wanted instance;
    private wantedManager manager;

    @Override
    public void onEnable() {
        instance = this;
        this.manager = new wantedManager(this);

        copManager copManager = new copManager();
        CitizensAPI.getTraitFactory().registerTrait(TraitInfo.create(SwimmingTrait.class));
        getServer().getPluginManager().registerEvents(new playerListener(this.manager), this);
        getServer().getPluginManager().registerEvents(new copManager(), this);
        getCommand("wantedlevel").setExecutor(new wantedLevel(this.manager));
        getCommand("spawnpolice").setExecutor(new spawnPolice(copManager));
    }

    public static Wanted getInstance() {
        return instance;
    }

    @Override
    public void onDisable() {

    }
}
