package org.example1.delta_force_core.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;

public class CustomContainerListener implements Listener {

    // 处理点击事件
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        // 获取玩家当前的界面视图（包含标题）
        String title = event.getView().getTitle();
        // 判断是否为自定义容器（标题匹配）
        if (isCustomContainer(title)) {
            event.setCancelled(true); // 阻止拿取
        }
    }

    // 处理拖动物品事件
    @EventHandler
    public void onInventoryDrag(InventoryDragEvent event) {
        String title = event.getView().getTitle();
        if (isCustomContainer(title)) {
            event.setCancelled(true); // 阻止拖动拿取
        }
    }

    // 判断标题是否匹配自定义容器
    private boolean isCustomContainer(String title) {
        // 替换为你的自定义容器标题（必须完全一致，包括颜色/格式）
        return title.equals("保险箱解锁界面");
    }
}