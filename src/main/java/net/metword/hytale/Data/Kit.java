package net.metword.hytale.Data;

import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.Inventory;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.inventory.container.ItemContainer;

import java.util.ArrayList;
import java.util.List;

/**
 * Data structure to hold data held in kits
 */
public class Kit {
    // mapping of slot to item for each storage
    private List<SlotItemStack> storage;
    private List<SlotItemStack> armor;
    private List<SlotItemStack> hotbar;
    private List<SlotItemStack> utility;
    private List<SlotItemStack> backpack;

    /**
     * Create a new kit with the given inventory
     *
     * @param player Player with inventory that will be used to create the kit with
     */
    public Kit(Player player) {
        Inventory inventory = player.getInventory();
        inventory.getStorage().getCapacity();

        storage = new ArrayList<>();
        armor = new ArrayList<>();
        hotbar = new ArrayList<>();
        utility = new ArrayList<>();
        backpack = new ArrayList<>();

        putContainerInMap(inventory.getStorage(), storage);
        putContainerInMap(inventory.getArmor(), armor);
        putContainerInMap(inventory.getHotbar(), hotbar);
        putContainerInMap(inventory.getUtility(), utility);
        putContainerInMap(inventory.getBackpack(), backpack);
    }

    private void putContainerInMap(ItemContainer container, List<SlotItemStack> list) {

        for (short i = 0; i < container.getCapacity(); i++) {
            ItemStack itemAtSlot = container.getItemStack(i);
            if (itemAtSlot != ItemStack.EMPTY) {
                list.add(new SlotItemStack(i, itemAtSlot));
            }
        }
    }

    /**
     * Claim the kit on the given player's inventory
     *
     * @param player player to claim the kit
     */
    public void Claim(Player player) {
        Inventory inventory = player.getInventory();
        putListInContainer(storage, inventory.getStorage());
        putListInContainer(armor, inventory.getArmor());
        putListInContainer(hotbar, inventory.getHotbar());
        putListInContainer(utility, inventory.getUtility());
        putListInContainer(backpack, inventory.getBackpack());
    }

    private void putListInContainer(List<SlotItemStack> list, ItemContainer container) {
        container.clear();
        for(SlotItemStack slotItemStack : list) {
            container.setItemStackForSlot(slotItemStack.slot, slotItemStack.itemStack);
        }
    }

    private static class SlotItemStack {
        public short slot;
        public ItemStack itemStack;

        public SlotItemStack(short slot, ItemStack itemStack) {
            this.slot = slot;
            this.itemStack = itemStack;
        }
    }
}
