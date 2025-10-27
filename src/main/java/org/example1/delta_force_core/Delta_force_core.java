package org.example1.delta_force_core;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.example1.delta_force_core.listener.CustomContainerListener;
import org.example1.delta_force_core.listener.ListenerManager;
import org.example1.delta_force_core.listener.LockedPlayerListener;
import org.example1.delta_force_core.listener.PlayerQuitListener;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public final class Delta_force_core extends JavaPlugin {
    public static Delta_force_core instance;
    UUID uuid ;
        // 存储处于"锁定状态"的玩家UUID
        private final Set<UUID> lockedPlayers = new HashSet<>();
    @Override
    public void onEnable() {
        // Plugin startup logic
         uuid = null;
        getServer().getPluginManager().registerEvents(new LockedPlayerListener(this), this);
        System.out.println("Injecting Delta Force core");
        System.out.println("Code by PacketJuzi & AquaVase");
        Objects.requireNonNull(Bukkit.getPluginCommand("Deltaforce")).setExecutor(new Command());
        Bukkit.getPluginManager().registerEvents(new ListenerManager(this), this);
        getServer().getPluginManager().registerEvents(new CustomContainerListener(), this);
        getServer().getPluginManager().registerEvents(new PlayerQuitListener(this), this);
        getServer().getPluginManager().registerEvents(new LockedPlayerListener(this), this);
        // Plugin startup logic
        instance = this;


    }
    public void lockPlayer(Player player) {
        uuid = player.getUniqueId();
        if (lockedPlayers.contains(uuid)) return; // 避免重复操作
        player.sendMessage("§c你被击倒了！需要队友救援！");
        // 1. 下移一格（计算目标位置）
        Location currentLoc = player.getLocation();
        Location targetLoc = currentLoc.clone().subtract(0, 1, 0); // Y轴减1（下移一格）
        // 确保Y坐标在合法范围内（0-255）
        if (targetLoc.getY() < 0) targetLoc.setY(0);
        player.teleport(targetLoc); // 强制传送

        // 2. 标记为锁定状态
        this.lockedPlayers.add(uuid);
    }



    public void unlockPlayer(Player player) {
        UUID uuid = player.getUniqueId();
        lockedPlayers.remove(uuid);
    }



    public boolean isLocked(UUID uuid) {
        return lockedPlayers.contains(uuid);
    }


    @Override
    public void onDisable() {
        uuid = null;
        System.out.println("Thank for using!");
        // Plugin shutdown logic
    }
    public static Delta_force_core getInstance() {
        return instance;
    }




}

