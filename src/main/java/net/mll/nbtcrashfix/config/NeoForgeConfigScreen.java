package net.mll.nbtcrashfix.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import static net.mll.nbtcrashfix.config.NeoForgeConfigModel.*;

public class NeoForgeConfigScreen {
	public static Screen create(Screen parent) {
		var builder = ConfigBuilder.create()
			.setParentScreen(parent)
			.setTitle(Component.literal("NBTCrashFix"));
		var eb = builder.entryBuilder();
		var general = builder.getOrCreateCategory(Component.literal("General"));

		general.addEntry(eb.startBooleanToggle(Component.literal("Crash Fix Toggle"), isCrashFixEnabled.get())
				.setDefaultValue(true)
				.setSaveConsumer(isCrashFixEnabled::set)
				.build());

		general.addEntry(eb.startBooleanToggle(Component.literal("Item Frame Marker Toggle"), isItemFrameMarkerEnabled.get())
			.setDefaultValue(false)
			.setSaveConsumer(isItemFrameMarkerEnabled::set)
			.build());

		general.addEntry(eb.startBooleanToggle(Component.literal("Text Render Toggle"), shouldRenderText.get())
			.setDefaultValue(true)
			.setSaveConsumer(shouldRenderText::set)
			.build());

		general.addEntry(eb.startFloatField(Component.literal("Render Scale Factor"), renderScaleFactor.get().floatValue())
				.setDefaultValue(1.0f)
				.setMin(0.25f)
				.setMax(4.0f)
				.setSaveConsumer(value -> renderScaleFactor.set(value.doubleValue()))
			.build());

		general.addEntry(eb.startColorField(Component.literal("Marker Color"), NeoForgeConfigModel.parseColor(itemFrameColor.get()))
				.setAlphaMode(true)
				.setDefaultValue(0xFFFF3030)
				.setSaveConsumer(argb -> itemFrameColor.set(toHex(argb)))
				.build());

		// oddly enough you only need to save one field to save all of them
		builder.setSavingRunnable(isCrashFixEnabled::save);
		return builder.build();
	}
}
