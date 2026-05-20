package com.nargisa.tacticalbackpacks;

import com.nargisa.tacticalbackpacks.registry.ModCreativeTabs;
import com.nargisa.tacticalbackpacks.registry.ModItems;
import com.nargisa.tacticalbackpacks.registry.ModMenus;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TacticalBackpacks.MOD_ID)
public final class TacticalBackpacks {
    public static final String MOD_ID = "tactical_backpacks";

    public TacticalBackpacks() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(modEventBus);
        ModMenus.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }
}
