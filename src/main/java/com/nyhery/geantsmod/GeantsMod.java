package com.nyhery.geantsmod;

import com.nyhery.geantsmod.registry.ModEntities;
import com.nyhery.geantsmod.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(GeantsMod.MODID)
public class GeantsMod
{
    public static final String MODID = "geantsmod";

    public GeantsMod()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITIES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
    }
}
