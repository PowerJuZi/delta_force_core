package org.example1.delta_force_core.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import org.example1.delta_force_core.Delta_force_core;
import org.bukkit.entity.Player;

import java.awt.*;


public class ListenerManager implements Listener {
    public ListenerManager(Delta_force_core plugin) {
        this.plugin = plugin;
    }
    Delta_force_core plugin = Delta_force_core.getInstance();
            @EventHandler
            public void krgjdjoin(PlayerJoinEvent krgjdjoinevent){
                krgjdjoinevent.setJoinMessage("卧槽老资历来了。");



        }


    public static final double THRESHOLD = 4.0;

      /*  @EventHandler
        public void onPlayerDamage(EntityDamageEvent event) {
        // 只处理玩家实体
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        // 计算伤害后的最终生命值（当前生命值 - 最终伤害值）
        // getFinalDamage() 已考虑护甲、抗性等减伤效果
        double finalHealth = player.getHealth() - event.getFinalDamage();

        // 确保生命值不会低于0（Minecraft机制）
        finalHealth = Math.max(finalHealth, 0.0);

        if (finalHealth < THRESHOLD) {

            this.plugin.lockPlayer(player);


        }
    }

       */






        }
