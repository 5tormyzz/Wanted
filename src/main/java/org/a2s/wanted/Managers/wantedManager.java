package org.a2s.wanted.Managers;

import org.a2s.wanted.Wanted;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

public class wantedManager {

    private final NamespacedKey wantedKey;


    public wantedManager(Wanted wanted) {
        this.wantedKey = new NamespacedKey(wanted, "wanted_level");
    }

    public void initPlayer(Player player) {
        if(!player.getPersistentDataContainer().has(wantedKey, PersistentDataType.INTEGER)) {
           player.getPersistentDataContainer().set(wantedKey, PersistentDataType.INTEGER, 0);
        }
    }

    public int getWantedLevel(Player player) {
        return player.getPersistentDataContainer().get(wantedKey, PersistentDataType.INTEGER);
    }

    public int setWantedLevel(Player player, int wantedLevel) {
        player.getPersistentDataContainer().set(wantedKey, PersistentDataType.INTEGER, wantedLevel);
        return wantedLevel;
    }

}
