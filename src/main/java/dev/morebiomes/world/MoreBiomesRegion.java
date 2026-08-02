package dev.morebiomes.world;

import com.mojang.datafixers.util.Pair;
import dev.morebiomes.registry.ModBiomes;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

/**
 * Injects More Biomes into the overworld by replacing similar vanilla biomes
 * within this TerraBlender region (weight controls how often the region is chosen).
 */
public class MoreBiomesRegion extends Region {
	public MoreBiomesRegion(Identifier name, int weight) {
		super(name, RegionType.OVERWORLD, weight);
	}

	@Override
	public void addBiomes(Registry<Biome> registry, Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> mapper) {
		this.addModifiedVanillaOverworldBiomes(mapper, builder -> {
			// Temperate
			builder.replaceBiome(BiomeKeys.BIRCH_FOREST, ModBiomes.BIRCH_GROVE);
			builder.replaceBiome(BiomeKeys.OLD_GROWTH_BIRCH_FOREST, ModBiomes.OAK_HIGHLAND);
			builder.replaceBiome(BiomeKeys.FOREST, ModBiomes.MAPLE_FOREST);
			builder.replaceBiome(BiomeKeys.FLOWER_FOREST, ModBiomes.MEADOW);
			builder.replaceBiome(BiomeKeys.SUNFLOWER_PLAINS, ModBiomes.PRAIRIE);
			builder.replaceBiome(BiomeKeys.PLAINS, ModBiomes.ROLLING_HILLS);
			builder.replaceBiome(BiomeKeys.SWAMP, ModBiomes.WETLAND);
			builder.replaceBiome(BiomeKeys.MANGROVE_SWAMP, ModBiomes.REED_MARSH);
			builder.replaceBiome(BiomeKeys.DARK_FOREST, ModBiomes.PEAT_BOG);

			// Cold
			builder.replaceBiome(BiomeKeys.SNOWY_PLAINS, ModBiomes.TUNDRA);
			builder.replaceBiome(BiomeKeys.SNOWY_TAIGA, ModBiomes.SNOWY_TAIGA);
			builder.replaceBiome(BiomeKeys.ICE_SPIKES, ModBiomes.ICE_CLIFFS);
			builder.replaceBiome(BiomeKeys.FROZEN_PEAKS, ModBiomes.GLACIER_FIELDS);
			builder.replaceBiome(BiomeKeys.DRIPSTONE_CAVES, ModBiomes.FROST_CAVERNS);
			builder.replaceBiome(BiomeKeys.WINDSWEPT_GRAVELLY_HILLS, ModBiomes.ALPINE_SCREE);
			builder.replaceBiome(BiomeKeys.JAGGED_PEAKS, ModBiomes.WIND_SCOURRED_PEAKS);

			// Arid
			builder.replaceBiome(BiomeKeys.DESERT, ModBiomes.RED_DESERT);
			builder.replaceBiome(BiomeKeys.BADLANDS, ModBiomes.DUNE_SEA);
			builder.replaceBiome(BiomeKeys.ERODED_BADLANDS, ModBiomes.SALT_FLATS);
			builder.replaceBiome(BiomeKeys.WOODED_BADLANDS, ModBiomes.BADLANDS);
			builder.replaceBiome(BiomeKeys.SAVANNA, ModBiomes.SCRUBLAND);
			builder.replaceBiome(BiomeKeys.WINDSWEPT_SAVANNA, ModBiomes.VOLCANIC_ASH_PLAIN);
			builder.replaceBiome(BiomeKeys.LUSH_CAVES, ModBiomes.LAVA_TUBES);

			// Lush
			builder.replaceBiome(BiomeKeys.JUNGLE, ModBiomes.JUNGLE_CANOPY);
			builder.replaceBiome(BiomeKeys.SPARSE_JUNGLE, ModBiomes.MANGROVE_COAST);
			builder.replaceBiome(BiomeKeys.BAMBOO_JUNGLE, ModBiomes.BAMBOO_THICKET);
			builder.replaceBiome(BiomeKeys.SAVANNA_PLATEAU, ModBiomes.FLOWERING_SAVANNA);
			builder.replaceBiome(BiomeKeys.CHERRY_GROVE, ModBiomes.CLOUD_FOREST);
			builder.replaceBiome(BiomeKeys.MUSHROOM_FIELDS, ModBiomes.FUNGAL_WOODLAND);
			builder.replaceBiome(BiomeKeys.MEADOW, ModBiomes.BIOLUMINESCENT_GROVE);

			// Fantasy
			builder.replaceBiome(BiomeKeys.DEEP_DARK, ModBiomes.CRYSTAL_CAVERNS);
			builder.replaceBiome(BiomeKeys.WINDSWEPT_HILLS, ModBiomes.FLOATING_ISLES);
			builder.replaceBiome(BiomeKeys.WINDSWEPT_FOREST, ModBiomes.CORRUPTED_WASTE);
			builder.replaceBiome(BiomeKeys.GROVE, ModBiomes.MIRROR_LAKE_BASIN);
			builder.replaceBiome(BiomeKeys.TAIGA, ModBiomes.STORM_PLAINS);
			builder.replaceBiome(BiomeKeys.OLD_GROWTH_PINE_TAIGA, ModBiomes.ANCIENT_RUINS);

			// Coastal
			builder.replaceBiome(BiomeKeys.STONY_SHORE, ModBiomes.ROCKY_SHORE);
			builder.replaceBiome(BiomeKeys.WARM_OCEAN, ModBiomes.CORAL_SHALLOWS);
			builder.replaceBiome(BiomeKeys.LUKEWARM_OCEAN, ModBiomes.KELP_FOREST);
			builder.replaceBiome(BiomeKeys.BEACH, ModBiomes.TIDE_POOLS);
			builder.replaceBiome(BiomeKeys.RIVER, ModBiomes.RIVER_DELTA);
			builder.replaceBiome(BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA, ModBiomes.FLOODED_FOREST);
		});
	}
}
