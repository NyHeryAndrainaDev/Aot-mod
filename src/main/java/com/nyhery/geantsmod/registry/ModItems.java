package com.nyhery.geantsmod.registry;

import com.nyhery.geantsmod.GeantsMod;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems
{
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, GeantsMod.MODID);

    public static final RegistryObject<Item> PURE_GIANT_SPAWN_EGG = ITEMS.register("pure_giant_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PURE_GIANT, 0xD9B79A, 0x5A3B2A,
                    new Item.Properties().tab(CreativeModeTab.TAB_MISC)));

    public static final RegistryObject<Item> STONE_COLOSSUS_SPAWN_EGG = ITEMS.register("stone_colossus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STONE_COLOSSUS, 0x5E6573, 0x3CDCC8,
                    new Item.Properties().tab(CreativeModeTab.TAB_MISC)));
}
