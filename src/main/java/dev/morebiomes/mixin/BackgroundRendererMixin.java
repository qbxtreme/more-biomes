package dev.morebiomes.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.morebiomes.fog.BiomeFogProfiles;
import dev.morebiomes.fog.FogDensityHandler;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Scales terrain fog start/end when standing in a More Biomes biome.
 */
@Mixin(BackgroundRenderer.class)
public class BackgroundRendererMixin {
	@Inject(method = "applyFog", at = @At("RETURN"))
	private static void morebiomes$scaleFog(
		Camera camera,
		BackgroundRenderer.FogType fogType,
		float viewDistance,
		boolean thickenFog,
		float tickDelta,
		CallbackInfo ci
	) {
		if (!FogDensityHandler.shouldModifyFog() || fogType != BackgroundRenderer.FogType.FOG_TERRAIN) {
			return;
		}

		BiomeFogProfiles.Profile profile = FogDensityHandler.current();
		float start = RenderSystem.getShaderFogStart() * profile.startScale();
		float end = RenderSystem.getShaderFogEnd() * profile.endScale();
		if (end <= start) {
			end = start + 8.0f;
		}

		RenderSystem.setShaderFogStart(start);
		RenderSystem.setShaderFogEnd(end);
	}
}
