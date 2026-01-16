package net.metword.hytale.Util;

import com.hypixel.hytale.builtin.hytalegenerator.LoggerUtil;
import com.hypixel.hytale.server.core.inventory.Inventory;
import com.hypixel.hytale.server.core.inventory.ItemStack;

public class Helper {
    public static void debugInventory(Inventory inventory) {
        for(ItemStack stack : inventory.dropAllItemStacks()) {
            LoggerUtil.getLogger().info(stack.getItemId());
        }
    }
}
