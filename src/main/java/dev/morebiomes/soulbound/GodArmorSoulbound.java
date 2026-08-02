package dev.morebiomes.soulbound;

import dev.morebiomes.registry.ModItems;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * God Armor never vanishes to Binding Curse and never drops — it follows the soul on respawn.
 */
public final class GodArmorSoulbound {
	private static final Map<UUID, SavedGear> STASH = new ConcurrentHashMap<>();

	private record SavedGear(Map<EquipmentSlot, ItemStack> equipped, List<ItemStack> inventory) {}

	private GodArmorSoulbound() {}

	public static void register() {
		ServerPlayerEvents.COPY_FROM.register(GodArmorSoulbound::copyToRespawn);
	}

	/**
	 * Called from mixins before vanish/drop: pull God Armor off the player into the stash.
	 */
	public static void stashFrom(ServerPlayerEntity player) {
		EnumMap<EquipmentSlot, ItemStack> equipped = new EnumMap<>(EquipmentSlot.class);
		List<ItemStack> bags = new ArrayList<>();

		for (EquipmentSlot slot : new EquipmentSlot[] {
			EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
		}) {
			ItemStack stack = player.getEquippedStack(slot);
			if (ModItems.isGodArmor(stack)) {
				equipped.put(slot, stack.copy());
				player.equipStack(slot, ItemStack.EMPTY);
			}
		}

		for (int i = 0; i < player.getInventory().size(); i++) {
			ItemStack stack = player.getInventory().getStack(i);
			if (ModItems.isGodArmor(stack)) {
				bags.add(stack.copy());
				player.getInventory().setStack(i, ItemStack.EMPTY);
			}
		}

		if (!equipped.isEmpty() || !bags.isEmpty()) {
			STASH.put(player.getUuid(), new SavedGear(equipped, bags));
		}
	}

	private static void copyToRespawn(ServerPlayerEntity oldPlayer, ServerPlayerEntity newPlayer, boolean alive) {
		if (alive) {
			return;
		}

		SavedGear saved = STASH.remove(oldPlayer.getUuid());
		if (saved == null) {
			// Fallback: read whatever is still on the old body
			saved = capture(oldPlayer);
		}

		for (Map.Entry<EquipmentSlot, ItemStack> entry : saved.equipped().entrySet()) {
			newPlayer.equipStack(entry.getKey(), entry.getValue());
		}
		for (ItemStack stack : saved.inventory()) {
			newPlayer.getInventory().offerOrDrop(stack);
		}
	}

	private static SavedGear capture(ServerPlayerEntity player) {
		EnumMap<EquipmentSlot, ItemStack> equipped = new EnumMap<>(EquipmentSlot.class);
		List<ItemStack> bags = new ArrayList<>();
		for (EquipmentSlot slot : new EquipmentSlot[] {
			EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
		}) {
			ItemStack stack = player.getEquippedStack(slot);
			if (ModItems.isGodArmor(stack)) {
				equipped.put(slot, stack.copy());
			}
		}
		for (int i = 0; i < player.getInventory().size(); i++) {
			ItemStack stack = player.getInventory().getStack(i);
			if (ModItems.isGodArmor(stack)) {
				bags.add(stack.copy());
			}
		}
		return new SavedGear(equipped, bags);
	}
}
