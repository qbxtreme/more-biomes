package dev.morebiomes.fog;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;

/**
 * Tracks the player's current biome fog profile each tick for the render mixin.
 */
public final class FogDensityHandler {
	private static BiomeFogProfiles.Profile current = BiomeFogProfiles.Profile.of(0.25f);
	private static boolean inMoreBiome;

	private FogDensityHandler() {}

	public static void register() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.player == null || client.world == null) {
				inMoreBiome = false;
				return;
			}
			update(client);
		});
	}

	private static void update(MinecraftClient client) {
		ClientWorld world = client.world;
		BlockPos pos = client.player.getBlockPos();
		RegistryEntry<Biome> entry = world.getBiome(pos);
		Identifier id = entry.getKey().map(k -> k.getValue()).orElse(null);
		if (id != null && BiomeFogProfiles.isOurs(id)) {
			current = BiomeFogProfiles.get(id);
			inMoreBiome = true;
		} else {
			inMoreBiome = false;
		}
	}

	public static boolean shouldModifyFog() {
		return inMoreBiome;
	}

	public static BiomeFogProfiles.Profile current() {
		return current;
	}
}
