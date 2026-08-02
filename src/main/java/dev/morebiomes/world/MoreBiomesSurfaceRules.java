package dev.morebiomes.world;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.surfacebuilder.MaterialRules;

public final class MoreBiomesSurfaceRules {
	private MoreBiomesSurfaceRules() {}

	public static MaterialRules.MaterialRule makeRules() {
		MaterialRules.MaterialRule grass = block(Blocks.GRASS_BLOCK);
		MaterialRules.MaterialRule dirt = block(Blocks.DIRT);
		MaterialRules.MaterialRule sand = block(Blocks.SAND);
		MaterialRules.MaterialRule redSand = block(Blocks.RED_SAND);
		MaterialRules.MaterialRule stone = block(Blocks.STONE);
		MaterialRules.MaterialRule snow = block(Blocks.SNOW_BLOCK);
		MaterialRules.MaterialRule mycelium = block(Blocks.MYCELIUM);
		MaterialRules.MaterialRule podzol = block(Blocks.PODZOL);
		MaterialRules.MaterialRule mud = block(Blocks.MUD);
		MaterialRules.MaterialRule terracotta = block(Blocks.TERRACOTTA);
		MaterialRules.MaterialRule blackstone = block(Blocks.BLACKSTONE);
		MaterialRules.MaterialRule calcite = block(Blocks.CALCITE);

		return MaterialRules.sequence(
			MaterialRules.condition(
				MaterialRules.biome(
					dev.morebiomes.registry.ModBiomes.RED_DESERT,
					dev.morebiomes.registry.ModBiomes.DUNE_SEA,
					dev.morebiomes.registry.ModBiomes.SALT_FLATS
				),
				MaterialRules.sequence(
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, sand),
					sand
				)
			),
			MaterialRules.condition(
				MaterialRules.biome(dev.morebiomes.registry.ModBiomes.BADLANDS),
				MaterialRules.sequence(
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, redSand),
					terracotta
				)
			),
			MaterialRules.condition(
				MaterialRules.biome(dev.morebiomes.registry.ModBiomes.VOLCANIC_ASH_PLAIN),
				MaterialRules.sequence(
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, blackstone),
					stone
				)
			),
			MaterialRules.condition(
				MaterialRules.biome(
					dev.morebiomes.registry.ModBiomes.TUNDRA,
					dev.morebiomes.registry.ModBiomes.GLACIER_FIELDS,
					dev.morebiomes.registry.ModBiomes.ICE_CLIFFS
				),
				MaterialRules.sequence(
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, snow),
					stone
				)
			),
			MaterialRules.condition(
				MaterialRules.biome(
					dev.morebiomes.registry.ModBiomes.FUNGAL_WOODLAND,
					dev.morebiomes.registry.ModBiomes.BIOLUMINESCENT_GROVE
				),
				MaterialRules.sequence(
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, mycelium),
					dirt
				)
			),
			MaterialRules.condition(
				MaterialRules.biome(dev.morebiomes.registry.ModBiomes.CLOUD_FOREST),
				MaterialRules.sequence(
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, podzol),
					dirt
				)
			),
			MaterialRules.condition(
				MaterialRules.biome(
					dev.morebiomes.registry.ModBiomes.WETLAND,
					dev.morebiomes.registry.ModBiomes.REED_MARSH,
					dev.morebiomes.registry.ModBiomes.PEAT_BOG,
					dev.morebiomes.registry.ModBiomes.RIVER_DELTA,
					dev.morebiomes.registry.ModBiomes.FLOODED_FOREST,
					dev.morebiomes.registry.ModBiomes.MANGROVE_COAST
				),
				MaterialRules.sequence(
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, mud),
					dirt
				)
			),
			MaterialRules.condition(
				MaterialRules.biome(dev.morebiomes.registry.ModBiomes.CRYSTAL_CAVERNS),
				MaterialRules.sequence(
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, calcite),
					stone
				)
			),
			MaterialRules.condition(
				MaterialRules.biome(
					dev.morebiomes.registry.ModBiomes.ALPINE_SCREE,
					dev.morebiomes.registry.ModBiomes.WIND_SCOURRED_PEAKS
				),
				MaterialRules.sequence(
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, stone),
					stone
				)
			),
			MaterialRules.condition(
				MaterialRules.aboveY(YOffset.fixed(60), 0),
				MaterialRules.sequence(
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, grass),
					MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH, dirt)
				)
			)
		);
	}

	private static MaterialRules.MaterialRule block(Block block) {
		return MaterialRules.block(block.getDefaultState());
	}
}
