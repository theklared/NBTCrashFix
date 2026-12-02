package net.mll.nbtcrashfix.config;

public class ModSettings {
    private static volatile boolean isCrashFixEnabled;

    public static void setCrashFixEnabled(boolean enabled) {
        isCrashFixEnabled = enabled;
    }

    public static boolean isIsCrashFixEnabled() {
        return isCrashFixEnabled;
    }
}
