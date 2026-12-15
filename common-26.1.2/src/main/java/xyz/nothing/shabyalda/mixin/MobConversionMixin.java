package xyz.nothing.shabyalda.mixin;


import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.Zoglin;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.security.SecureRandom;
import java.util.Random;

/**
 * Converts certain mobs to snowgolem
 */
@Mixin(ServerLevel.class)
public class MobConversionMixin {
    @Inject(method = "addFreshEntity", at = @At("RETURN"))
    private void shabYalda$convertAfterAdd(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() || !(entity instanceof Mob mob) || mob.isRemoved()) {
            return;
        }

        ServerLevel level = (ServerLevel) (Object) this;
        if (entity.level() != level) {
            return;
        }

        // Do not touch already-converted mobs, player pets, named mobs,
        // persistent mobs, or mobs that are riding/being ridden.
        if (mob instanceof SnowGolem
                || mob.isVehicle()
                || mob.isPassenger()
                || mob.isPersistenceRequired()
                || mob.hasCustomName()) {
            return;
        }

        if (mob instanceof Wolf wolf && wolf.isTame()) {
            return;
        }

        boolean convert = mob instanceof Sheep || mob instanceof Chicken
                || ((mob instanceof Cow || mob instanceof Wolf) && level.getRandom().nextFloat() < 0.70F);

        if (!convert) {
            return;
        }

        mob.convertTo(
                EntityType.SNOW_GOLEM,
                ConversionParams.single(mob, false, true),
                EntitySpawnReason.CONVERSION,
                golem -> golem.finalizeSpawn(
                        level,
                        level.getCurrentDifficultyAt(golem.blockPosition()),
                        EntitySpawnReason.CONVERSION,
                        null
                )
        );
    }
}
