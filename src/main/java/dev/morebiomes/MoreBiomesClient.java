package dev.morebiomes;

import dev.morebiomes.fog.BiomeFogProfiles;
import dev.morebiomes.fog.FogDensityHandler;
import net.fabricmc.api.ClientModInitializer;

public class MoreBiomesClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BiomeFogProfiles.bootstrap();
		FogDensityHandler.register();
	}
}
