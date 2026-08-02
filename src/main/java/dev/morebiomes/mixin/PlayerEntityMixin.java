package dev.morebiomes.mixin;

import dev.morebiomes.soulbound.GodArmorSoulbound;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Stash God Armor before Binding Curse vanish + inventory drop run.
 */
@Mixin(PlayerEntity.class)
public class PlayerEntityMixin {
	@Inject(method = "dropInventory", at = @At("HEAD"))
	private void morebiomes$stashGodArmor(CallbackInfo ci) {
		PlayerEntity self = (PlayerEntity) (Object) this;
		if (self instanceof ServerPlayerEntity serverPlayer) {
			GodArmorSoulbound.stashFrom(serverPlayer);
		}
	}
}
