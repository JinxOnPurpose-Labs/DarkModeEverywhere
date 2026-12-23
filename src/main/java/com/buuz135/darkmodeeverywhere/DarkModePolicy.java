package com.buuz135.darkmodeeverywhere;

/** Pure color/mode policy, testable without launching the game. */
public final class DarkModePolicy {
    public static int validMode(int mode) { return mode >= 0 && mode <= 3 ? mode : 1; }
    public static int next(int mode) { return (validMode(mode) + 1) % 4; }
    public static int readableText(int color, boolean active) {
        if (!active || color == 0) return color;
        int r = (color >>> 16) & 255, g = (color >>> 8) & 255, b = color & 255;
        return r < 65 && g < 65 && b < 65 ? (color & 0xff000000) | 0x00ffffff : color;
    }
    public static boolean canShade(int mode, boolean screen, boolean overlay, boolean resourcesReady) {
        return mode >= 1 && mode <= 3 && screen && !overlay && resourcesReady;
    }
    private DarkModePolicy() {}
}
