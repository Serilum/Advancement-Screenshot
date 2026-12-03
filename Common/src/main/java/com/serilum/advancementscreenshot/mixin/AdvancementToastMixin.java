package com.serilum.advancementscreenshot.mixin;

import com.serilum.advancementscreenshot.util.Util;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.client.gui.components.toasts.AdvancementToast;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = AdvancementToast.class, priority = 1001)
public class AdvancementToastMixin {
	@Inject(method = "<init>(Lnet/minecraft/advancements/AdvancementHolder;)V", at = @At(value = "RETURN"))
	private void init(AdvancementHolder advancementHolder, CallbackInfo ci) {
		Util.scheduleScreenshot();
	}
}
