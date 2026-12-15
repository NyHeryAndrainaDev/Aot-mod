package com.nyhery.geantsmod.client;

import com.nyhery.geantsmod.GeantsMod;
import com.nyhery.geantsmod.entity.PureGiant;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

/** Indique a GeckoLib ou se trouvent le modele, la texture et les animations du geant. */
public class PureGiantModel extends AnimatedGeoModel<PureGiant>
{
    @Override
    public ResourceLocation getModelResource(PureGiant giant)
    {
        return new ResourceLocation(GeantsMod.MODID, "geo/pure_giant.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(PureGiant giant)
    {
        return new ResourceLocation(GeantsMod.MODID, "textures/entity/pure_giant.png");
    }

    @Override
    public ResourceLocation getAnimationResource(PureGiant giant)
    {
        return new ResourceLocation(GeantsMod.MODID, "animations/pure_giant.animation.json");
    }
}
