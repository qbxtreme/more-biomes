package dev.morebiomes.item;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;

import java.util.List;

/**
 * Unbreakable divine armor. Binding Curse is forced on every tick so it cannot be stripped.
 */
public class GodArmorItem extends ArmorItem {
	public GodArmorItem(RegistryEntry<ArmorMaterial> material, Type type, Settings settings) {
		super(material, type, settings);
	}

	@Override
	public void inventoryTick(ItemStack stack, World world, net.minecraft.entity.Entity entity, int slot, boolean selected) {
		super.inventoryTick(stack, world, entity, slot, selected);
		if (!world.isClient) {
			ensureBindingCurse(stack, world);
		}
	}

	@Override
	public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
		tooltip.add(Text.translatable("item.morebiomes.god_armor.desc").formatted(Formatting.GOLD));
		tooltip.add(Text.translatable("item.morebiomes.god_armor.soulbound").formatted(Formatting.DARK_PURPLE));
	}

	public static void ensureBindingCurse(ItemStack stack, World world) {
		var registry = world.getRegistryManager().getOptional(RegistryKeys.ENCHANTMENT).orElse(null);
		if (registry == null) {
			return;
		}
		RegistryEntry<Enchantment> binding = registry.getEntry(Enchantments.BINDING_CURSE).orElse(null);
		if (binding == null) {
			return;
		}
		if (EnchantmentHelper.getLevel(binding, stack) < 1) {
			stack.addEnchantment(binding, 1);
		}
	}
}
