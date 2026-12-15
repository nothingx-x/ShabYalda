package xyz.nothing.shabyalda.mixin;


import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityType.class)
public abstract class SnowGolemMobCapMixin {
    @Inject(method = "getCategory", at = @At("HEAD"), cancellable = true)
    private void shabYalda$countSnowGolemsAsCreatures(CallbackInfoReturnable<MobCategory> cir) {
        if ((Object) this == EntityType.SNOW_GOLEM) {
            cir.setReturnValue(MobCategory.CREATURE);
        }
    }
}
