package com.nyhery.geantsmod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.nyhery.geantsmod.GeantsMod;
import com.nyhery.geantsmod.entity.PureGiant;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PureGiantRenderer extends MobRenderer<PureGiant, HumanoidModel<PureGiant>>
{
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(GeantsMod.MODID, "textures/entity/pure_giant.png");
    private static final float SCALE = 6.0F;

    public PureGiantRenderer(EntityRendererProvider.Context context)
    {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.5F * SCALE);
    }

    @Override
    protected void scale(PureGiant giant, PoseStack poseStack, float partialTick)
    {
        poseStack.scale(SCALE, SCALE, SCALE);
    }

    @Override
    public ResourceLocation getTextureLocation(PureGiant giant)
    {
        return TEXTURE;
    }
}
