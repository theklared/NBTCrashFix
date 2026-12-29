package net.mll.nbtcrashfix.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FabricConfigModel {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("nbtcrashfix.json");

	private static class Config {
		boolean isCrashFixEnabled = Settings.DEFAULT.isCrashFixEnabled();
		boolean shouldDisplayLogInChat = Settings.DEFAULT.shouldDisplayLogInChat();
		boolean isItemFrameMarkerEnabled = Settings.DEFAULT.isItemFrameMarkerEnabled();
		boolean shouldRenderText = Settings.DEFAULT.shouldRenderText();
		String itemFrameColor = Colors.toHex(Settings.DEFAULT.itemFrameColor());
		float renderScaleFactor = Settings.DEFAULT.renderScaleFactor();
	}

	public static void load() {
		if (!Files.exists(PATH)) {
			save(Settings.DEFAULT);
			return;
		}

		try (var reader = Files.newBufferedReader(PATH)) {
			Config config = GSON.fromJson(reader, Config.class);
			if (config == null)
				return;

			ModSettings.set(new Settings(
				config.isCrashFixEnabled,
				config.shouldDisplayLogInChat,
				config.isItemFrameMarkerEnabled,
				config.shouldRenderText,
				Colors.parse(config.itemFrameColor),
				Math.clamp(config.renderScaleFactor, 0.25f, 4.0f)
			));
		} catch (IOException | JsonParseException e) {
			LoggerFactory.getLogger("nbtcrashfix").warn("Could not load config, using defaults", e);
		}
	}

	public static void save(Settings settings) {
		ModSettings.set(settings);
		Config config = new Config();
		config.isCrashFixEnabled = settings.isCrashFixEnabled();
		config.shouldDisplayLogInChat = settings.isItemFrameMarkerEnabled();
		config.isItemFrameMarkerEnabled = settings.isItemFrameMarkerEnabled();
		config.shouldRenderText = settings.shouldRenderText();
		config.itemFrameColor = Colors.toHex(settings.itemFrameColor());
		config.renderScaleFactor = settings.renderScaleFactor();

		try (var writer = Files.newBufferedWriter(PATH)) {
			GSON.toJson(config, writer);
		} catch (IOException e) {
			LoggerFactory.getLogger("nbtcrashfix").warn("Could not save config", e);
		}
	}
}
