package com.nargisa.tacticalbackpacks.registry;

import com.nargisa.tacticalbackpacks.TacticalBackpacks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    private ModCreativeTabs() {}

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TacticalBackpacks.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TACTICAL_BACKPACKS_TAB = CREATIVE_TABS.register("tactical_backpacks_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.tactical_backpacks.tab"))
                    .icon(() -> new ItemStack(ModItems.SPECNAZ_PHANTOM_PACK.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.PRIVATE_FIELD_PACK.get());
                        output.accept(ModItems.SERGEANT_TACTICAL_RUCK.get());
                        output.accept(ModItems.COMMANDER_ASSAULT_PACK.get());
                        output.accept(ModItems.SPECNAZ_PHANTOM_PACK.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
    }
}
