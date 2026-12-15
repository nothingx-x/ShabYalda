package xyz.nothing.shabyalda.mixin;


import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.polarbear.PolarBear;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public abstract class EntityAttackDamageMixin {
    @ModifyVariable(
            method = "hurtServer",
            at = @At("HEAD"),
            argsOnly = true,
            index = 3)
    private float shabYalda$increaseDamage(float damage, ServerLevel level,
                                 DamageSource source) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (!(self instanceof Player)) {
            return damage;
        }

        if (source.getEntity() instanceof PolarBear) {
            return damage * 1.2f;
        }

        return damage;
    }
}
