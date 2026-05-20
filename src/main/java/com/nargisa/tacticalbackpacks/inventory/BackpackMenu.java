package com.nargisa.tacticalbackpacks.inventory;

import com.nargisa.tacticalbackpacks.item.BackpackItem;
import com.nargisa.tacticalbackpacks.registry.ModMenus;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class BackpackMenu extends AbstractContainerMenu {
    public static final int NO_LOCKED_SLOT = -1;

    private final Container backpackContainer;
    private final ItemStack backpackStack;
    private final int backpackSlotCount;
    private final int rows;

    public BackpackMenu(int containerId, Inventory playerInventory, FriendlyByteBuf extraData) {
        this(containerId, playerInventory, ItemStack.EMPTY, extraData.readInt(), extraData.readInt());
    }

    public BackpackMenu(int containerId, Inventory playerInventory, ItemStack backpackStack, int backpackSlotCount, int lockedPlayerSlot) {
        super(ModMenus.BACKPACK_MENU.get(), containerId);
        this.backpackStack = backpackStack;
        this.backpackSlotCount = backpackSlotCount;
        this.rows = backpackSlotCount / 9;
        this.backpackContainer = new SimpleContainer(backpackSlotCount);

        BackpackData.load(backpackStack, backpackContainer);
        backpackContainer.startOpen(playerInventory.player);

        addBackpackSlots();
        addPlayerInventorySlots(playerInventory, lockedPlayerSlot);
    }

    private void addBackpackSlots() {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < 9; column++) {
                int slot = column + row * 9;
                addSlot(new BackpackSlot(backpackContainer, slot, 8 + column * 18, 18 + row * 18));
            }
        }
    }

    private void addPlayerInventorySlots(Inventory playerInventory, int lockedPlayerSlot) {
        int inventoryY = 31 + rows * 18;
        int hotbarY = 89 + rows * 18;

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                int playerSlot = column + row * 9 + 9;
                addSlot(new LockedPlayerSlot(playerInventory, playerSlot, 8 + column * 18, inventoryY + row * 18, playerSlot == lockedPlayerSlot));
            }
        }

        for (int column = 0; column < 9; column++) {
            addSlot(new LockedPlayerSlot(playerInventory, column, 8 + column * 18, hotbarY, column == lockedPlayerSlot));
        }
    }

    public int getBackpackSlotCount() {
        return backpackSlotCount;
    }

    public int getRows() {
        return rows;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack stackInSlot = slot.getItem();
            result = stackInSlot.copy();

            if (index < backpackSlotCount) {
                if (!moveItemStackTo(stackInSlot, backpackSlotCount, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (stackInSlot.getItem() instanceof BackpackItem) {
                    return ItemStack.EMPTY;
                }
                if (!moveItemStackTo(stackInSlot, 0, backpackSlotCount, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (stackInSlot.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return result;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        backpackContainer.stopOpen(player);
        if (!player.level().isClientSide) {
            BackpackData.save(backpackStack, backpackContainer);
        }
    }
}
