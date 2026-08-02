package dev.morebiomes.fog;

import dev.morebiomes.MoreBiomes;
import net.minecraft.util.Identifier;

import java.util.HashMap;
import java.util.Map;

/**
 * Per-biome fog density profiles. Vanilla already applies fog_color from biome JSON;
 * these values tighten or loosen fog start/end distance on the client.
 */
public final class BiomeFogProfiles {
	public record Profile(float density, float startScale, float endScale) {
		/** denser = fog starts closer and ends sooner */
		public static Profile of(float density) {
			float start = Math.max(0.05f, 1.0f - density * 0.85f);
			float end = Math.max(0.2f, 1.0f - density * 0.65f);
			return new Profile(density, start, end);
		}
	}

	private static final Map<Identifier, Profile> PROFILES = new HashMap<>();
	private static final Profile DEFAULT = Profile.of(0.25f);

	private BiomeFogProfiles() {}

	public static void bootstrap() {
		// Heavy fog
		put("peat_bog", 0.88f);
		put("cloud_forest", 0.85f);
		put("frost_caverns", 0.82f);
		put("reed_marsh", 0.78f);
		put("wetland", 0.72f);
		put("bioluminescent_grove", 0.7f);
		put("fungal_woodland", 0.68f);
		put("mirror_lake_basin", 0.65f);
		put("flooded_forest", 0.62f);
		put("corrupted_waste", 0.7f);
		put("storm_plains", 0.75f);
		put("volcanic_ash_plain", 0.6f);
		put("birch_grove", 0.45f);
		put("rolling_hills", 0.4f);
		put("tundra", 0.55f);
		put("snowy_taiga", 0.5f);
		put("kelp_forest", 0.48f);
		put("mangrove_coast", 0.5f);

		// Medium
		put("maple_forest", 0.35f);
		put("oak_highland", 0.3f);
		put("jungle_canopy", 0.4f);
		put("bamboo_thicket", 0.38f);
		put("ancient_ruins", 0.42f);
		put("crystal_caverns", 0.55f);
		put("lava_tubes", 0.5f);
		put("glacier_fields", 0.45f);
		put("ice_cliffs", 0.4f);
		put("river_delta", 0.35f);
		put("rocky_shore", 0.32f);
		put("tide_pools", 0.3f);
		put("alpine_scree", 0.28f);
		put("wind_scoured_peaks", 0.35f);
		put("floating_isles", 0.33f);

		// Light / clear
		put("meadow", 0.12f);
		put("prairie", 0.1f);
		put("flowering_savanna", 0.15f);
		put("scrubland", 0.18f);
		put("red_desert", 0.08f);
		put("dune_sea", 0.12f); // heat haze
		put("salt_flats", 0.05f);
		put("badlands", 0.14f);
		put("coral_shallows", 0.1f);

		MoreBiomes.LOGGER.info("Registered fog profiles for {} biomes", PROFILES.size());
	}

	private static void put(String path, float density) {
		PROFILES.put(MoreBiomes.id(path), Profile.of(density));
	}

	public static Profile get(Identifier biomeId) {
		return PROFILES.getOrDefault(biomeId, DEFAULT);
	}

	public static boolean isOurs(Identifier biomeId) {
		return MoreBiomes.MOD_ID.equals(biomeId.getNamespace());
	}
}
