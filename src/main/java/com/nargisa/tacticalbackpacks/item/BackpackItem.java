package com.nargisa.tacticalbackpacks.item;

import com.nargisa.tacticalbackpacks.inventory.BackpackMenu;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BackpackItem extends Item {
    private final int slotCount;

    public BackpackItem(int slotCount, Properties properties) {
        super(properties);
        if (slotCount < 9 || slotCount > 36 || slotCount % 9 != 0) {
            throw new IllegalArgumentException("Backpack slot count must be 9, 18, 27 or 36");
        }
        this.slotCount = slotCount;
    }

    public int getSlotCount() {
        return slotCount;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            int lockedSlot = hand == InteractionHand.MAIN_HAND ? player.getInventory().selected : BackpackMenu.NO_LOCKED_SLOT;

            NetworkHooks.openScreen(serverPlayer,
                    new SimpleMenuProvider(
                            (containerId, playerInventory, menuPlayer) -> new BackpackMenu(containerId, playerInventory, stack, slotCount, lockedSlot),
                            stack.getHoverName()
                    ),
                    extraData -> {
                        extraData.writeInt(slotCount);
                        extraData.writeInt(lockedSlot);
                    });
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public boolean canFitInsideContainerItems() {
        return false;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.tactical_backpacks.capacity", slotCount).withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.tactical_backpacks.no_nested").withStyle(ChatFormatting.DARK_GRAY));
        super.appendHoverText(stack, level, tooltip, flag);
    }
}
