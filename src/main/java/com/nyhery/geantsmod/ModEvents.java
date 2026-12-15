package com.nyhery.geantsmod;

import com.nyhery.geantsmod.entity.PureGiant;
import com.nyhery.geantsmod.entity.StoneColossus;
import com.nyhery.geantsmod.registry.ModEntities;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GeantsMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents
{
    @SubscribeEvent
    public static void onAttributes(EntityAttributeCreationEvent event)
    {
        event.put(ModEntities.PURE_GIANT.get(), PureGiant.createAttributes().build());
        event.put(ModEntities.STONE_COLOSSUS.get(), StoneColossus.createColossusAttributes().build());
    }
}
