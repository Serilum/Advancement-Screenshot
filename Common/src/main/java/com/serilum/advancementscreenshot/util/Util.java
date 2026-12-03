package com.serilum.advancementscreenshot.util;

import com.serilum.advancementscreenshot.config.ConfigHandler;

public class Util {
	public static boolean screenshotScheduled = false;
	public static int ticksUntilScreenshot = 0;

	public static void takeScreenshot() {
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
