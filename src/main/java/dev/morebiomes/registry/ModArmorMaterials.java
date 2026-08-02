package dev.morebiomes.registry;

import dev.morebiomes.MoreBiomes;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class ModArmorMaterials {
	public static final RegistryEntry<ArmorMaterial> GOD = register();

	private ModArmorMaterials() {}

	private static RegistryEntry<ArmorMaterial> register() {
		EnumMap<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
		defense.put(ArmorItem.Type.BOOTS, 5);
		defense.put(ArmorItem.Type.LEGGINGS, 10);
		defense.put(ArmorItem.Type.CHESTPLATE, 14);
		defense.put(ArmorItem.Type.HELMET, 5);
		defense.put(ArmorItem.Type.BODY, 14);

		ArmorMaterial material = new ArmorMaterial(
			Map.copyOf(defense),
			30,
			SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
			() -> Ingredient.EMPTY,
			List.of(new ArmorMaterial.Layer(MoreBiomes.id("god"))),
			6.0f,
			0.25f
		);

		return Registry.registerReference(
			Registries.ARMOR_MATERIAL,
			MoreBiomes.id("god"),
			material
		);
	}

	public static void bootstrap() {
		// Forces class load / registration
		Identifier id = MoreBiomes.id("god");
		MoreBiomes.LOGGER.info("Registered armor material {}", id);
	}
}
