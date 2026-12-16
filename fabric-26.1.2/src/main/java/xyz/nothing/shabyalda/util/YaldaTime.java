package xyz.nothing.shabyalda.util;


import net.minecraft.world.level.Level;

public final class YaldaTime {
    private static final long DAY_LENGTH = 24000L;
    private static final long NIGHT_START = 13000L;
    private static final long NIGHT_END = 23000L;

    private YaldaTime() {
    }

    public static boolean isNight(Level level) {
        if (level.dimensionType().hasFixedTime()) {
            return false;
        }

        long time = Math.floorMod(level.getOverworldClockTime(), DAY_LENGTH);
        return time >= NIGHT_START && time < NIGHT_END;
    }
}
