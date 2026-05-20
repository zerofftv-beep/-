package com.nargisa.tacticalbackpacks.registry;

import com.nargisa.tacticalbackpacks.TacticalBackpacks;
import com.nargisa.tacticalbackpacks.inventory.BackpackMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModMenus {
    private ModMenus() {}

    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, TacticalBackpacks.MOD_ID);

    public static final RegistryObject<MenuType<BackpackMenu>> BACKPACK_MENU = MENUS.register("backpack_menu",
            () -> IForgeMenuType.create(BackpackMenu::new));

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
