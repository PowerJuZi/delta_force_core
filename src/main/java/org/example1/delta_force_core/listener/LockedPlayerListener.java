package org.example1.delta_force_core.listener;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.*;
import org.example1.delta_force_core.Delta_force_core;

import java.util.*;

public class LockedPlayerListener implements Listener {



        private final Delta_force_core plugin;

    public LockedPlayerListener(Delta_force_core plugin) {
        this.plugin = plugin;
    }






    // 1. 锁定移动（包括走路、跳跃、传送）
    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player player = e.getPlayer();
        if (plugin.isLocked(player.getUniqueId())) {
            e.setCancelled(true); // 完全禁止移动
        }
    }

    // 2. 锁定右键交互（打开箱子、放置方块等）
    @EventHandler
    public void onRightClick(PlayerInteractEvent e) {
        Player player = e.getPlayer();
        if (plugin.isLocked(player.getUniqueId())) {
            e.setCancelled(true);
        }
    }

    // 3. 锁定左键攻击
    @EventHandler
    public void onLeftClick(EntityDamageByEntityEvent e) {
        if (e.getDamager() instanceof Player attacker) {
            if (plugin.isLocked(attacker.getUniqueId())) {
                e.setCancelled(true);
            }
        }
    }

    // 4. 锁定物品操作（丢物品、切换物品、点击背包）
    @EventHandler
    public void onDropItem(PlayerDropItemEvent e) {
        if (plugin.isLocked(e.getPlayer().getUniqueId())) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onSwapItem(PlayerSwapHandItemsEvent e) {
        if (plugin.isLocked(e.getPlayer().getUniqueId())) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent e) {
        if (e.getWhoClicked() instanceof Player player && plugin.isLocked(player.getUniqueId())) {
            e.setCancelled(true); // 禁止点击背包
        }
    }



    // 6. 无敌状态（取消所有伤害）
    @EventHandler
    public void onDamage(EntityDamageEvent e) {
        if (e.getEntity() instanceof Player player && plugin.isLocked(player.getUniqueId())) {
            e.setCancelled(true); // 完全无敌
        }
    }

}