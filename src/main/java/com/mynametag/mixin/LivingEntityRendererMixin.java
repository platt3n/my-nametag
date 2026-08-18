package com.mynametag.mixin;

import com.mynametag.MyNametagConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
	@Inject(method = "shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z", at = @At("HEAD"), cancellable = true)
	private void mynametag$showOwnName(LivingEntity entity, double distanceToCameraSq, CallbackInfoReturnable<Boolean> cir) {
		if (!MyNametagConfig.isEnabled()) {
			return;
		}

		Minecraft minecraft = Minecraft.getInstance();
		if (entity != minecraft.player || minecraft.getCameraEntity() != entity) {
			return;
		}

		if (minecraft.options.getCameraType().isFirstPerson()) {
			return;
		}

		boolean show = !(entity.isDiscrete() && distanceToCameraSq >= 1024.0)
				&& !minecraft.gui.hud.isHidden()
				&& !entity.isInvisibleTo(minecraft.player)
				&& !entity.isVehicle();
		cir.setReturnValue(show);
	}
}
