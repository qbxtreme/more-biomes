package dev.morebiomes.registry;

import dev.morebiomes.MoreBiomes;
import dev.morebiomes.item.GodArmorItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.UnbreakableComponent;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Rarity;

public final class ModItems {
	public static final Item GOD_HELMET = register(
		"god_helmet",
		new GodArmorItem(
			ModArmorMaterials.GOD,
			ArmorItem.Type.HELMET,
			godSettings(ArmorItem.Type.HELMET)
		)
	);
	public static final Item GOD_CHESTPLATE = register(
		"god_chestplate",
		new GodArmorItem(
			ModArmorMaterials.GOD,
			ArmorItem.Type.CHESTPLATE,
			godSettings(ArmorItem.Type.CHESTPLATE)
		)
	);
	public static final Item GOD_LEGGINGS = register(
		"god_leggings",
		new GodArmorItem(
			ModArmorMaterials.GOD,
			ArmorItem.Type.LEGGINGS,
			godSettings(ArmorItem.Type.LEGGINGS)
		)
	);
	public static final Item GOD_BOOTS = register(
		"god_boots",
		new GodArmorItem(
			ModArmorMaterials.GOD,
			ArmorItem.Type.BOOTS,
			godSettings(ArmorItem.Type.BOOTS)
		)
	);

	private ModItems() {}

	private static Item.Settings godSettings(ArmorItem.Type type) {
		return new Item.Settings()
			.maxDamage(type.getMaxDamage(77))
			.fireproof()
			.rarity(Rarity.EPIC)
			.component(DataComponentTypes.UNBREAKABLE, new UnbreakableComponent(true));
	}

	private static Item register(String path, Item item) {
		return Registry.register(Registries.ITEM, MoreBiomes.id(path), item);
	}

	public static void bootstrap() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
			entries.add(GOD_HELMET);
			entries.add(GOD_CHESTPLATE);
			entries.add(GOD_LEGGINGS);
			entries.add(GOD_BOOTS);
		});
		MoreBiomes.LOGGER.info("Registered God Armor");
	}

	public static boolean isGodArmor(ItemStack stack) {
		if (stack == null || stack.isEmpty()) {
			return false;
		}
		Item item = stack.getItem();
		return item == GOD_HELMET || item == GOD_CHESTPLATE || item == GOD_LEGGINGS || item == GOD_BOOTS;
	}
}
