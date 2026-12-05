package net.mll.nbtcrashfix.config;

public class ModSettings {
    private static volatile Settings settings = Settings.DEFAULT;
    public static Settings get() { return settings; }
    public static void set(Settings s) { settings = s; }
}
