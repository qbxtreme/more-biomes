package dev.morebiomes.world;

import dev.morebiomes.MoreBiomes;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Places a single chest filled from the God Reliquary loot table.
 */
public class GodReliquaryFeature extends Feature<DefaultFeatureConfig> {
	public static final Feature<DefaultFeatureConfig> INSTANCE = new GodReliquaryFeature();

	public GodReliquaryFeature() {
		super(DefaultFeatureConfig.CODEC);
	}

	@Override
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
		BlockPos origin = context.getOrigin();
		var world = context.getWorld();

		BlockPos.Mutable cursor = origin.mutableCopy();
		for (int dy = 0; dy < 24; dy++) {
			if (world.isAir(cursor) && !world.isAir(cursor.down())) {
				world.setBlockState(cursor, Blocks.CHEST.getDefaultState(), 3);
				BlockEntity be = world.getBlockEntity(cursor);
				if (be instanceof ChestBlockEntity chest) {
					chest.setLootTable(
						RegistryKey.of(RegistryKeys.LOOT_TABLE, MoreBiomes.id("chests/god_reliquary"))
					);
					chest.setLootTableSeed(context.getRandom().nextLong());
				}
				return true;
			}
			cursor.move(0, 1, 0);
		}
		return false;
	}

	public static void register() {
		Registry.register(Registries.FEATURE, MoreBiomes.id("god_reliquary"), INSTANCE);
	}
}
