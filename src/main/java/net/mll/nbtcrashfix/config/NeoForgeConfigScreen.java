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

		general.addEntry(eb.startBooleanToggle(Component.literal("Toggle Crash Fix"), isCrashFixEnabled.get())
				.setDefaultValue(true)
				.setSaveConsumer(isCrashFixEnabled::set)
				.setTooltip(Component.literal("Enables protection from malformed packets. Disabling restores vanilla behavior."))
				.build());

		general.addEntry(eb.startBooleanToggle(Component.literal("Toggle Logging to Chat"), shouldDisplayLogInChat.get())
			.setDefaultValue(true)
			.setSaveConsumer(shouldDisplayLogInChat::set)
			.setTooltip(Component.literal("Enables logging the crash to your client-side chat. Disabling still writes your logs."))
			.build());

		general.addEntry(eb.startBooleanToggle(Component.literal("Toggle Item Frame Markers"), isItemFrameMarkerEnabled.get())
			.setDefaultValue(false)
			.setSaveConsumer(isItemFrameMarkerEnabled::set)
			.setTooltip(Component.literal("Enabling will draw solid-colored markers to your HUD on every rendered Item Frame."))
			.build());

		general.addEntry(eb.startBooleanToggle(Component.literal("Toggle Marker Text Rendering"), shouldRenderText.get())
			.setDefaultValue(true)
			.setSaveConsumer(shouldRenderText::set)
			.setTooltip(Component.literal("Shows the distance to each Item Frame beside its marker. Only has an effect when markers are enabled."))
			.build());

		general.addEntry(eb.startFloatField(Component.literal("Marker Scale Factor"), renderScaleFactor.get().floatValue())
				.setDefaultValue(1.0f)
				.setMin(0.25f)
				.setMax(4.0f)
				.setSaveConsumer(value -> renderScaleFactor.set(value.doubleValue()))
				.setTooltip(Component.literal("Scales all markers to suit your preference."))
			.build());

		general.addEntry(eb.startColorField(Component.literal("Item Frame Marker Color"), NeoForgeConfigModel.parseColor(itemFrameColor.get()))
				.setAlphaMode(true)
				.setDefaultValue(0xFFFF3030)
				.setSaveConsumer(argb -> itemFrameColor.set(toHex(argb)))
				.setTooltip(Component.literal("Defines the color of the markers when enabled."))
				.build());

		// oddly enough you only need to save one field to save all of them
		builder.setSavingRunnable(isCrashFixEnabled::save);
		return builder.build();
	}
}
