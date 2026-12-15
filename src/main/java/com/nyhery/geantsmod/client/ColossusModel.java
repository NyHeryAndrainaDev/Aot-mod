package com.nyhery.geantsmod.client;

import com.nyhery.geantsmod.GeantsMod;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.PartPose;
import net.minecraft.resources.ResourceLocation;

/** Silhouette du Colosse de roche : corps humanoide + plaques, crete, cornes et cristaux. */
public class ColossusModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(new ResourceLocation(GeantsMod.MODID, "stone_colossus"), "main");

    public static LayerDefinition createBodyLayer()
    {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.getChild("head");
        PartDefinition body = root.getChild("body");
        PartDefinition right_arm = root.getChild("right_arm");
        PartDefinition left_arm = root.getChild("left_arm");
        PartDefinition right_leg = root.getChild("right_leg");
        PartDefinition left_leg = root.getChild("left_leg");

        head.addOrReplaceChild("brow", CubeListBuilder.create().texOffs(64, 0).addBox(-4.5F, -7.5F, -5.0F, 9.0F, 2.0F, 2.0F), PartPose.ZERO);
        head.addOrReplaceChild("crest", CubeListBuilder.create().texOffs(86, 0).addBox(-1.0F, -11.0F, -4.0F, 2.0F, 3.0F, 8.0F), PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(106, 0).addBox(-3.5F, -2.0F, -5.0F, 7.0F, 2.0F, 1.0F), PartPose.ZERO);
        head.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(64, 11).addBox(-6.0F, -9.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
        head.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(72, 11).addBox(4.0F, -9.0F, -1.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
        body.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(80, 11).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 6.0F, 2.0F), PartPose.ZERO);
        body.addOrReplaceChild("back", CubeListBuilder.create().texOffs(102, 11).addBox(-3.0F, 0.0F, 2.0F, 6.0F, 9.0F, 2.0F), PartPose.ZERO);
        body.addOrReplaceChild("spine_a", CubeListBuilder.create().texOffs(118, 11).addBox(-1.0F, -1.0F, 4.0F, 2.0F, 4.0F, 2.0F), PartPose.ZERO);
        body.addOrReplaceChild("spine_b", CubeListBuilder.create().texOffs(64, 22).addBox(-1.0F, 5.0F, 4.0F, 2.0F, 3.0F, 2.0F), PartPose.ZERO);
        body.addOrReplaceChild("belt", CubeListBuilder.create().texOffs(72, 22).addBox(-4.5F, 9.5F, -2.5F, 9.0F, 3.0F, 5.0F), PartPose.ZERO);
        right_arm.addOrReplaceChild("pad_r", CubeListBuilder.create().texOffs(100, 22).addBox(-5.0F, -4.0F, -3.5F, 7.0F, 3.0F, 7.0F), PartPose.ZERO);
        right_arm.addOrReplaceChild("spike_r", CubeListBuilder.create().texOffs(64, 32).addBox(-3.0F, -9.0F, -1.0F, 3.0F, 5.0F, 2.0F), PartPose.ZERO);
        right_arm.addOrReplaceChild("gaunt_r", CubeListBuilder.create().texOffs(74, 32).addBox(-3.5F, 5.0F, -2.5F, 5.0F, 5.0F, 5.0F), PartPose.ZERO);
        left_arm.addOrReplaceChild("pad_l", CubeListBuilder.create().texOffs(94, 32).addBox(-2.0F, -4.0F, -3.5F, 7.0F, 3.0F, 7.0F), PartPose.ZERO);
        left_arm.addOrReplaceChild("spike_l", CubeListBuilder.create().texOffs(64, 42).addBox(-1.0F, -9.0F, -1.0F, 3.0F, 5.0F, 2.0F), PartPose.ZERO);
        left_arm.addOrReplaceChild("gaunt_l", CubeListBuilder.create().texOffs(74, 42).addBox(-1.5F, 5.0F, -2.5F, 5.0F, 5.0F, 5.0F), PartPose.ZERO);
        right_leg.addOrReplaceChild("knee_r", CubeListBuilder.create().texOffs(94, 42).addBox(-2.5F, 4.5F, -3.0F, 5.0F, 4.0F, 2.0F), PartPose.ZERO);
        left_leg.addOrReplaceChild("knee_l", CubeListBuilder.create().texOffs(108, 42).addBox(-2.5F, 4.5F, -3.0F, 5.0F, 4.0F, 2.0F), PartPose.ZERO);
        right_leg.addOrReplaceChild("boot_r", CubeListBuilder.create().texOffs(64, 52).addBox(-2.5F, 9.5F, -3.5F, 5.0F, 3.0F, 6.0F), PartPose.ZERO);
        left_leg.addOrReplaceChild("boot_l", CubeListBuilder.create().texOffs(86, 52).addBox(-2.5F, 9.5F, -3.5F, 5.0F, 3.0F, 6.0F), PartPose.ZERO);

        return LayerDefinition.create(mesh, 128, 128);
    }
}
