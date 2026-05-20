package com.nargisa.tacticalbackpacks.inventory;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;

public final class BackpackData {
    public static final String INVENTORY_TAG = "BackpackInventory";

    private BackpackData() {}

    public static void load(ItemStack backpackStack, Container container) {
        if (backpackStack.isEmpty() || !backpackStack.hasTag()) {
            return;
        }

        ListTag items = backpackStack.getOrCreateTag().getList(INVENTORY_TAG, Tag.TAG_COMPOUND);
        for (int i = 0; i < items.size(); i++) {
            CompoundTag itemTag = items.getCompound(i);
            int slot = itemTag.getByte("Slot") & 255;
            if (slot >= 0 && slot < container.getContainerSize()) {
                container.setItem(slot, ItemStack.of(itemTag));
            }
        }
    }

    public static void save(ItemStack backpackStack, Container container) {
        if (backpackStack.isEmpty()) {
            return;
        }

        ListTag items = new ListTag();
        for (int slot = 0; slot < container.getContainerSize(); slot++) {
            ItemStack itemStack = container.getItem(slot);
            if (!itemStack.isEmpty()) {
                CompoundTag itemTag = new CompoundTag();
                itemTag.putByte("Slot", (byte) slot);
                itemStack.save(itemTag);
                items.add(itemTag);
            }
        }

        backpackStack.getOrCreateTag().put(INVENTORY_TAG, items);
    }
}
