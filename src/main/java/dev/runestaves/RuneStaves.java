package dev.runestaves;

import dev.runestaves.net.ImpulsePayload;
import dev.runestaves.net.SwapTonePayload;
import dev.runestaves.registry.ModContent;
import dev.runestaves.registry.ModEvents;
import dev.runestaves.wave.WaveManager;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

/** id мода оставлен прежним, чтобы не менять сборку и имя jar. */
public class RuneStaves implements ModInitializer {
	public static final String MOD_ID = "runestaves";

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModContent.init();
		ImpulsePayload.register();
		SwapTonePayload.register();
		ModEvents.register();
		WaveManager.register();
	}
}
