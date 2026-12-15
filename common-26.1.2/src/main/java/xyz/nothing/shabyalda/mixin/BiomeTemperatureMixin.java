package xyz.nothing.shabyalda.mixin;


import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Changes the temp of all biomes to be cold
 * in order for players to see snowfall
 */
@Mixin(Biome.class)
public class BiomeTemperatureMixin {
    @Inject(method = "getTemperature", at = @At("HEAD"), cancellable = true)
    private void shabYalda$forceFreezingTemperature(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(-1.0F);
    }
}
