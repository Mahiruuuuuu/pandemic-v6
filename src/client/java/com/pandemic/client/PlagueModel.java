package com.pandemic.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

import com.pandemic.PlagueEntity;

public class PlagueModel extends EntityModel<PlagueState> {
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart armLeft;
	private final ModelPart armRight;
	private final ModelPart legLeft;
	private final ModelPart legRight;

	public PlagueModel(ModelPart root) {
		super(root);
		head = root.getChild("head");
		body = root.getChild("body");
		armLeft = root.getChild("arm_l");
		armRight = root.getChild("arm_r");
		legLeft = root.getChild("leg_l");
		legRight = root.getChild("leg_r");
	}

	public static LayerDefinition mesh() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F),
				PartPose.offset(0F, 0F, 0F));
		head.addOrReplaceChild("helmet", CubeListBuilder.create().texOffs(64, 0).addBox(-4.5F, -8.8F, -4.5F, 9F, 4F, 9F).texOffs(100, 0).addBox(-0.5F, -11F, -1F, 1F, 3F, 2F),
				PartPose.offset(0F, 0F, 0F));
		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 32).addBox(-4F, 0F, -2F, 8F, 12F, 4F),
				PartPose.offset(0F, 0F, 0F));
		body.addOrReplaceChild("plate", CubeListBuilder.create().texOffs(64, 16).addBox(-4.5F, 0F, -2.5F, 9F, 9F, 5F).texOffs(64, 0).addBox(-7F, -1F, -2F, 3F, 3F, 4F).texOffs(64, 0).addBox(4F, -1F, -2F, 3F, 3F, 4F),
				PartPose.offset(0F, 0F, 0F));
		root.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(32, 32).addBox(-3F, -2F, -2F, 4F, 13F, 4F),
				PartPose.offset(-5F, 2F, 0F));
		PartDefinition arm = root.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(32, 32).addBox(-1F, -2F, -2F, 4F, 13F, 4F),
				PartPose.offset(5F, 2F, 0F));
		arm.addOrReplaceChild("cleaver", CubeListBuilder.create().texOffs(96, 32).addBox(0F, 9F, -3F, 2F, 2F, 4F).texOffs(64, 32).addBox(0.5F, 7F, -13F, 1F, 8F, 10F),
				PartPose.offset(0F, 0F, 0F));
		arm.addOrReplaceChild("club", CubeListBuilder.create().texOffs(96, 32).addBox(0F, 9F, -6F, 2F, 2F, 8F).texOffs(96, 32).addBox(-1F, 8F, -14F, 4F, 4F, 8F).texOffs(64, 0).addBox(-2F, 9.5F, -12F, 6F, 1F, 1F),
				PartPose.offset(0F, 0F, 0F));
		root.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(48, 32).addBox(-2F, 0F, -2F, 4F, 12F, 4F),
				PartPose.offset(-2F, 12F, 0F));
		root.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(48, 32).addBox(-2F, 0F, -2F, 4F, 12F, 4F),
				PartPose.offset(2F, 12F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	@Override
	public void setupAnim(PlagueState state) {
		super.setupAnim(state);
		float walk = state.walkAnimationPos * 0.7F;
		float power = state.walkAnimationSpeed;
		float age = state.ageInTicks;

		head.getChild("helmet").visible = (state.gear & PlagueEntity.HELMET) != 0;
		body.getChild("plate").visible = (state.gear & PlagueEntity.PLATE) != 0;
		armRight.getChild("cleaver").visible = (state.gear & PlagueEntity.CLEAVER) != 0;
		armRight.getChild("club").visible = (state.gear & PlagueEntity.CLUB) != 0;

		// Lurching walk with a twitching, tilted head.
		head.yRot += state.yRot * Mth.DEG_TO_RAD;
		head.xRot += state.xRot * Mth.DEG_TO_RAD;
		head.zRot += 0.25F + (Mth.sin(age * 0.13F) > 0.92F ? Mth.sin(age * 2.6F) * 0.5F : 0.0F);
		armLeft.xRot += -1.35F + Mth.sin(age * 0.11F) * 0.2F + Mth.cos(walk) * power * 0.5F;
		armRight.xRot += -0.9F + Mth.cos(age * 0.09F) * 0.2F - Mth.cos(walk) * power * 0.5F;
		legLeft.xRot += Mth.cos(walk) * power * 1.3F;
		legRight.xRot -= Mth.cos(walk) * power * 0.8F;
	}
}
