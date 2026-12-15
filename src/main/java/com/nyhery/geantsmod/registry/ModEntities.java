package com.nyhery.geantsmod.registry;

import com.nyhery.geantsmod.GeantsMod;
import com.nyhery.geantsmod.entity.PureGiant;
import com.nyhery.geantsmod.entity.StoneColossus;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities
{
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, GeantsMod.MODID);

    public static final RegistryObject<EntityType<PureGiant>> PURE_GIANT = ENTITIES.register("pure_giant",
            () -> EntityType.Builder.of(PureGiant::new, MobCategory.MONSTER)
                    .sized(3.6F, 12.0F)
                    .clientTrackingRange(10)
                    .build(GeantsMod.MODID + ":pure_giant"));

    public static final RegistryObject<EntityType<StoneColossus>> STONE_COLOSSUS = ENTITIES.register("stone_colossus",
            () -> EntityType.Builder.of(StoneColossus::new, MobCategory.MONSTER)
                    .sized(4.0F, 13.0F)
                    .clientTrackingRange(10)
                    .build(GeantsMod.MODID + ":stone_colossus"));
}
