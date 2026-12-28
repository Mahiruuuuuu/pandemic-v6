package com.pandemic.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

import com.pandemic.Pandemic;
import com.pandemic.SoldierEntity;

public class SoldierRenderer extends MobRenderer<SoldierEntity, SoldierState, SoldierModel> {
	private static final Identifier TEXTURE = Pandemic.id("textures/entity/soldier.png");

	public SoldierRenderer(EntityRendererProvider.Context context) {
		super(context, new SoldierModel(context.bakeLayer(PandemicClient.SOLDIER)), 0.5F);
	}

	@Override
	public SoldierState createRenderState() {
		return new SoldierState();
	}

	@Override
	public void extractRenderState(SoldierEntity entity, SoldierState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		state.weapon = entity.weapon();
		state.aiming = entity.isAiming();
	}

	@Override
	public Identifier getTextureLocation(SoldierState state) {
		return TEXTURE;
	}
}
