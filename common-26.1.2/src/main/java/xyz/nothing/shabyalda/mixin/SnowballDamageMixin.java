package xyz.nothing.shabyalda.mixin;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Increases damage of snowball projectile, which was shot by snowgolem
 * this only targets players
 */
@Mixin(Snowball.class)
public class SnowballDamageMixin {
    @Inject(method = "onHitEntity", at = @At("HEAD"))
    private void shabYalda$onHitEntity(EntityHitResult hitResult, CallbackInfo ci) {
        Snowball self = (Snowball) (Object) this;
        Entity owner = self.getOwner();

        if (owner instanceof SnowGolem && hitResult.getEntity() instanceof Player player) {
            player.hurt(self.damageSources().thrown(self, owner), 4.0F);
        }
    }
}
