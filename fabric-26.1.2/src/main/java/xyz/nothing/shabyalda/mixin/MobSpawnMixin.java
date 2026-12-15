package xyz.nothing.shabyalda.mixin;


import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.cow.Cow;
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

@Mixin(Mob.class)
public class MobSpawnMixin {
    @Unique
    private final Random r = new SecureRandom();

    @Inject(method = "finalizeSpawn", at = @At("HEAD"), cancellable = true)
    private void onFinalizeSpawn(ServerLevelAccessor level,
                                 DifficultyInstance difficulty, EntitySpawnReason spawnReason,
                                 SpawnGroupData groupData, CallbackInfoReturnable<SpawnGroupData> cir) {
        Mob mob = (Mob) (Object) this;

        if (mob instanceof Sheep || mob instanceof Chicken) {
            convertMob(level, difficulty, spawnReason, groupData, mob);
        } else if (mob instanceof Cow || mob instanceof Wolf) {
            int r = this.r.nextInt(100);
            if (r < 70) { // 70%
                convertMob(level, difficulty, spawnReason, groupData, mob);
            }
        } else if (mob instanceof Pig || mob instanceof Zoglin) {
            cir.cancel();
            mob.discard();
        }
    }

    @Unique
    private static void convertMob(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason spawnReason, SpawnGroupData groupData, Mob mob) {
        mob.convertTo(EntityType.SNOW_GOLEM,
                ConversionParams.single(mob, false, true),
                EntitySpawnReason.CONVERSION,
                newMob -> {
//                    newMob.finalizeSpawn(level, difficulty, spawnReason, groupData);
                });
    }
}
