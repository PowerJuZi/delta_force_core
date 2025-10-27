package org.example1.delta_force_core.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.example1.delta_force_core.Delta_force_core;

import java.util.UUID;

public class PlayerQuitListener implements Listener {
    private final Delta_force_core plugin; // 插件主类实例

    // 构造函数：传入主类实例，用于访问插件数据（如锁定状态集合）
    public PlayerQuitListener(Delta_force_core plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        // 1. 获取退出的玩家
        Player player = event.getPlayer();
        UUID playerId = player.getUniqueId();

        // 2. 执行退出逻辑（示例：清理玩家的锁定状态和计时数据）
        // 清除锁定状态
        plugin.unlockPlayer(player);
        // 清除救援计时（如果有）


        // 3. 可选：记录日志或发送提示
        plugin.getLogger().info("玩家 " + player.getName() + " 已退出服务器，清理其状态数据");
    }
}