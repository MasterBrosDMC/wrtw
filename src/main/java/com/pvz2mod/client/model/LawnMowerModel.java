package com.pvz2mod.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class LawnMowerModel extends EntityModel<LivingEntityRenderState> {
    public LawnMowerModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Carcasa roja de la podadora
        root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-7.0F, 16.0F, -6.0F, 14.0F, 4.0F, 12.0F),
                PartPose.ZERO);

        // Motor plateado arriba
        root.addOrReplaceChild("engine", CubeListBuilder.create()
                        .texOffs(32, 0).addBox(-4.0F, 12.0F, -4.0F, 8.0F, 4.0F, 8.0F),
                PartPose.ZERO);

        // 4 ruedas negras
        root.addOrReplaceChild("wheels", CubeListBuilder.create()
                        .texOffs(0, 32).addBox(-6.5F, 19.0F, -7.5F, 4.0F, 5.0F, 2.0F)
                        .texOffs(0, 32).addBox(2.5F, 19.0F, -7.5F, 4.0F, 5.0F, 2.0F)
                        .texOffs(0, 32).addBox(-6.5F, 19.0F, 5.5F, 4.0F, 5.0F, 2.0F)
                        .texOffs(0, 32).addBox(2.5F, 19.0F, 5.5F, 4.0F, 5.0F, 2.0F),
                PartPose.ZERO);

        // Manubrio inclinado
        root.addOrReplaceChild("handle", CubeListBuilder.create()
                        .texOffs(32, 16).addBox(6.0F, 6.0F, -5.0F, 2.0F, 11.0F, 10.0F),
                PartPose.rotation(0.0F, 0.0F, -0.35F));

        return LayerDefinition.create(mesh, 64, 64);
    }
}
