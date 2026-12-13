package xyz.nothing.yaldaitems.mixin;


import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Biome.class)
public class BiomeTemperatureMixin {
    @Inject(method = "getTemperature", at = @At("HEAD"), cancellable = true)
    private void forceFreezingTemperature(CallbackInfoReturnable<Float> cir) {
        // Force the temperature to a value cold enough for snow
        cir.setReturnValue(-1.0F);
    }
}
