package org.example1.delta_force_core;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

public class Command implements CommandExecutor {


    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull org.bukkit.command.Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
            String a1 = strings[0];
            String a2 = strings[1];
         Player p1 = (Player) commandSender;
            if (strings.length == 2 && a1.equals("gm") &&a2.equals("1")){
                p1.setGameMode(GameMode.CREATIVE);
                p1.sendTitle(
                        ChatColor.YELLOW + "krgjd",
                        ChatColor.GRAY + "is gay",
                        10,
                        60,
                        20
                );
                return true;
            }

        if (strings.length == 2 && a1.equals("docker") && a2.equals("1")) {
            Inventory inv = Bukkit.createInventory(null, 9, "保险箱解锁界面");
            Inventory inv2 = Bukkit.createInventory(null, 27, "保险箱");
            p1.openInventory(inv);

            ItemStack namedDiamond = new ItemStack(Material.DIAMOND, 1);
            ItemMeta meta = namedDiamond.getItemMeta();
            meta.setDisplayName("解锁中");
            namedDiamond.setItemMeta(meta);

            // 使用调度器定时设置物品，避免主线程阻塞
            new BukkitRunnable() {
                int slot = 0;
                @Override
                public void run() {
                    if (slot < 9) {
                        inv.setItem(slot, namedDiamond);
                        slot++;
                    } else {
                        this.cancel();
                        // 解锁完成后打开最终界面
                        p1.openInventory(inv2);
                    }
                }
            }.runTaskTimer(Delta_force_core.getInstance(), 0, 15); // 每250刻执行一次
        }




        return false;
    }
}
