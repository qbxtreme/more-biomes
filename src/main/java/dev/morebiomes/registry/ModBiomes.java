package dev.morebiomes.registry;

import dev.morebiomes.MoreBiomes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.biome.Biome;

import java.util.List;

public final class ModBiomes {
	private ModBiomes() {}

	public static final RegistryKey<Biome> BIRCH_GROVE = key("birch_grove");
	public static final RegistryKey<Biome> OAK_HIGHLAND = key("oak_highland");
	public static final RegistryKey<Biome> MAPLE_FOREST = key("maple_forest");
	public static final RegistryKey<Biome> MEADOW = key("meadow");
	public static final RegistryKey<Biome> PRAIRIE = key("prairie");
	public static final RegistryKey<Biome> ROLLING_HILLS = key("rolling_hills");
	public static final RegistryKey<Biome> WETLAND = key("wetland");
	public static final RegistryKey<Biome> REED_MARSH = key("reed_marsh");
	public static final RegistryKey<Biome> PEAT_BOG = key("peat_bog");

	public static final RegistryKey<Biome> TUNDRA = key("tundra");
	public static final RegistryKey<Biome> SNOWY_TAIGA = key("snowy_taiga");
	public static final RegistryKey<Biome> ICE_CLIFFS = key("ice_cliffs");
	public static final RegistryKey<Biome> GLACIER_FIELDS = key("glacier_fields");
	public static final RegistryKey<Biome> FROST_CAVERNS = key("frost_caverns");
	public static final RegistryKey<Biome> ALPINE_SCREE = key("alpine_scree");
	public static final RegistryKey<Biome> WIND_SCOURRED_PEAKS = key("wind_scoured_peaks");

	public static final RegistryKey<Biome> RED_DESERT = key("red_desert");
	public static final RegistryKey<Biome> DUNE_SEA = key("dune_sea");
	public static final RegistryKey<Biome> SALT_FLATS = key("salt_flats");
	public static final RegistryKey<Biome> BADLANDS = key("badlands");
	public static final RegistryKey<Biome> SCRUBLAND = key("scrubland");
	public static final RegistryKey<Biome> VOLCANIC_ASH_PLAIN = key("volcanic_ash_plain");
	public static final RegistryKey<Biome> LAVA_TUBES = key("lava_tubes");

	public static final RegistryKey<Biome> JUNGLE_CANOPY = key("jungle_canopy");
	public static final RegistryKey<Biome> MANGROVE_COAST = key("mangrove_coast");
	public static final RegistryKey<Biome> BAMBOO_THICKET = key("bamboo_thicket");
	public static final RegistryKey<Biome> FLOWERING_SAVANNA = key("flowering_savanna");
	public static final RegistryKey<Biome> CLOUD_FOREST = key("cloud_forest");
	public static final RegistryKey<Biome> FUNGAL_WOODLAND = key("fungal_woodland");
	public static final RegistryKey<Biome> BIOLUMINESCENT_GROVE = key("bioluminescent_grove");

	public static final RegistryKey<Biome> CRYSTAL_CAVERNS = key("crystal_caverns");
	public static final RegistryKey<Biome> FLOATING_ISLES = key("floating_isles");
	public static final RegistryKey<Biome> CORRUPTED_WASTE = key("corrupted_waste");
	public static final RegistryKey<Biome> MIRROR_LAKE_BASIN = key("mirror_lake_basin");
	public static final RegistryKey<Biome> STORM_PLAINS = key("storm_plains");
	public static final RegistryKey<Biome> ANCIENT_RUINS = key("ancient_ruins");

	public static final RegistryKey<Biome> ROCKY_SHORE = key("rocky_shore");
	public static final RegistryKey<Biome> CORAL_SHALLOWS = key("coral_shallows");
	public static final RegistryKey<Biome> KELP_FOREST = key("kelp_forest");
	public static final RegistryKey<Biome> TIDE_POOLS = key("tide_pools");
	public static final RegistryKey<Biome> RIVER_DELTA = key("river_delta");
	public static final RegistryKey<Biome> FLOODED_FOREST = key("flooded_forest");

	public static final List<RegistryKey<Biome>> ALL = List.of(
		BIRCH_GROVE, OAK_HIGHLAND, MAPLE_FOREST, MEADOW, PRAIRIE, ROLLING_HILLS,
		WETLAND, REED_MARSH, PEAT_BOG, TUNDRA, SNOWY_TAIGA, ICE_CLIFFS, GLACIER_FIELDS,
		FROST_CAVERNS, ALPINE_SCREE, WIND_SCOURRED_PEAKS, RED_DESERT, DUNE_SEA, SALT_FLATS,
		BADLANDS, SCRUBLAND, VOLCANIC_ASH_PLAIN, LAVA_TUBES, JUNGLE_CANOPY, MANGROVE_COAST,
		BAMBOO_THICKET, FLOWERING_SAVANNA, CLOUD_FOREST, FUNGAL_WOODLAND, BIOLUMINESCENT_GROVE,
		CRYSTAL_CAVERNS, FLOATING_ISLES, CORRUPTED_WASTE, MIRROR_LAKE_BASIN, STORM_PLAINS,
		ANCIENT_RUINS, ROCKY_SHORE, CORAL_SHALLOWS, KELP_FOREST, TIDE_POOLS, RIVER_DELTA,
		FLOODED_FOREST
	);

	private static RegistryKey<Biome> key(String path) {
		return RegistryKey.of(RegistryKeys.BIOME, MoreBiomes.id(path));
	}
}
