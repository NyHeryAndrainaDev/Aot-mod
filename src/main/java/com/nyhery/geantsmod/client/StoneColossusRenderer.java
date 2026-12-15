package com.nyhery.geantsmod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.nyhery.geantsmod.GeantsMod;
import com.nyhery.geantsmod.entity.StoneColossus;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class StoneColossusRenderer extends MobRenderer<StoneColossus, GiantModel<StoneColossus>>
{
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(GeantsMod.MODID, "textures/entity/stone_colossus.png");
    private static final float SCALE = 6.5F;

    public StoneColossusRenderer(EntityRendererProvider.Context context)
    {
        super(context, new GiantModel<>(context.bakeLayer(ColossusModel.LAYER)), 0.5F * SCALE);
    }

    @Override
    protected void scale(StoneColossus colossus, PoseStack poseStack, float partialTick)
    {
        poseStack.scale(SCALE, SCALE, SCALE);
    }

    @Override
    public ResourceLocation getTextureLocation(StoneColossus colossus)
    {
        return TEXTURE;
    }
}
