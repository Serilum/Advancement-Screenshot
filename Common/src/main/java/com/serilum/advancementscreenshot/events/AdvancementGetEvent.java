package com.serilum.advancementscreenshot.events;

import com.serilum.advancementscreenshot.config.ConfigHandler;
import com.serilum.advancementscreenshot.util.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;

public class AdvancementGetEvent {
	public static void onClientTick(Minecraft mc) {
		if (!Util.screenshotScheduled) {
			return;
		}

		if (Util.ticksUntilScreenshot > 0) {
			Util.ticksUntilScreenshot -= 1;
			return;
		}

		Util.screenshotScheduled = false;

		Screenshot.grab(mc.gameDirectory, mc.gameRenderer.mainRenderTarget(), (context) -> {
			mc.execute(() -> {
				if (ConfigHandler.showScreenshotTakenMessage) {
					mc.gui.hud.getChat().addClientSystemMessage(context);
				}
			});
		});
	}
}
