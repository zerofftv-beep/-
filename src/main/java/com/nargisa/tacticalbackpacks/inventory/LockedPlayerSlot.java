package com.nargisa.tacticalbackpacks.inventory;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class LockedPlayerSlot extends Slot {
    private final boolean locked;

    public LockedPlayerSlot(Inventory inventory, int slot, int x, int y, boolean locked) {
        super(inventory, slot, x, y);
        this.locked = locked;
    }

    @Override
    public boolean mayPickup(Player player) {
        return !locked && super.mayPickup(player);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return !locked && super.mayPlace(stack);
    }
}
