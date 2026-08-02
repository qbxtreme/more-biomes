package dev.morebiomes;

import dev.morebiomes.registry.ModArmorMaterials;
import dev.morebiomes.registry.ModItems;
import dev.morebiomes.soulbound.GodArmorSoulbound;
import dev.morebiomes.world.GodReliquaryFeature;
import dev.morebiomes.world.MoreBiomesRegion;
import dev.morebiomes.world.MoreBiomesSurfaceRules;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;
import terrablender.api.TerraBlenderApi;

public class MoreBiomes implements ModInitializer, TerraBlenderApi {
	public static final String MOD_ID = "morebiomes";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModArmorMaterials.bootstrap();
		ModItems.bootstrap();
		GodArmorSoulbound.register();
		GodReliquaryFeature.register();

		BiomeModifications.addFeature(
			BiomeSelectors.includeByKey(dev.morebiomes.registry.ModBiomes.ANCIENT_RUINS),
			GenerationStep.Feature.SURFACE_STRUCTURES,
			RegistryKey.of(RegistryKeys.PLACED_FEATURE, id("god_reliquary"))
		);

		LOGGER.info("More Biomes loaded — 42 biomes, God Armor bound to Ancient Ruins.");
	}

	@Override
	public void onTerraBlenderInitialized() {
		Regions.register(new MoreBiomesRegion(id("overworld"), 5));
		SurfaceRuleManager.addSurfaceRules(
			SurfaceRuleManager.RuleCategory.OVERWORLD,
			MOD_ID,
			MoreBiomesSurfaceRules.makeRules()
		);
	}
}
