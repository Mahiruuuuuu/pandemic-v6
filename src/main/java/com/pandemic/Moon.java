package com.pandemic;

import net.minecraft.world.level.Level;

/** Night and blood moon come straight from the world clock, so they survive restarts. */
public final class Moon {
	private Moon() { }

	public static long timeOfDay(Level level) {
		return Math.floorMod(level.getOverworldClockTime(), 24000L);
	}

	private static boolean bloodDay(Level level) {
		return Math.floorMod(level.getOverworldClockTime() / 24000L, 3L) == 2;
	}

	public static boolean isNight(Level level) {
		long time = timeOfDay(level);
		return time >= 13000 && time < 23000;
	}

	public static boolean isBloodMoon(Level level) {
		return bloodDay(level) && isNight(level);
	}

	public static boolean isWarning(Level level) {
		long time = timeOfDay(level);
		return bloodDay(level) && time >= 9000 && time < 13000;
	}
}
