package com.nargisa.tacticalbackpacks.registry;

import com.nargisa.tacticalbackpacks.TacticalBackpacks;
import com.nargisa.tacticalbackpacks.item.BackpackItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    private ModItems() {}

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TacticalBackpacks.MOD_ID);

    public static final RegistryObject<Item> PRIVATE_FIELD_PACK = ITEMS.register("private_field_pack",
            () -> new BackpackItem(9, new Item.Properties().stacksTo(1).rarity(Rarity.COMMON)));

    public static final RegistryObject<Item> SERGEANT_TACTICAL_RUCK = ITEMS.register("sergeant_tactical_ruck",
            () -> new BackpackItem(18, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));

    public static final RegistryObject<Item> COMMANDER_ASSAULT_PACK = ITEMS.register("commander_assault_pack",
            () -> new BackpackItem(27, new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));

    public static final RegistryObject<Item> SPECNAZ_PHANTOM_PACK = ITEMS.register("specnaz_phantom_pack",
            () -> new BackpackItem(36, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
