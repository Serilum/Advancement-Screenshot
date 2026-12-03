package com.serilum.advancementscreenshot.util;

import com.serilum.advancementscreenshot.config.ConfigHandler;
import net.minecraft.network.chat.Component;

public class Util {
	public static boolean screenshotScheduled = false;
	public static int ticksUntilScreenshot = 0;

	public static void takeScreenshot(Component advancementTitle) {
		if (screenshotScheduled) {
			ticksUntilScreenshot = 0;
		}
	}

	public static void scheduleScreenshot() {
		if (screenshotScheduled) {
			return;
		}

		screenshotScheduled = true;
		ticksUntilScreenshot = ConfigHandler.takeScreenshotTickDelay;
	}
}
