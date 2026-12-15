package com.nyhery.geantsmod.client;

import com.nyhery.geantsmod.entity.PureGiant;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;

public class PureGiantRenderer extends GeoEntityRenderer<PureGiant>
{
    public PureGiantRenderer(EntityRendererProvider.Context context)
    {
        super(context, new PureGiantModel());
        this.shadowRadius = 3.0F;
    }
}
