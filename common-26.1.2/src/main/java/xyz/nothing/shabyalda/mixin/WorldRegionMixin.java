package xyz.nothing.shabyalda.mixin;


import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldGenRegion.class)
public class WorldRegionMixin {
    @Inject(method = "addFreshEntity", at = @At("HEAD"), cancellable = true)
    private void shabYalda$convertEntity(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (!(entity instanceof Mob mob) || mob.isRemoved()) {
            return;
        }

        WorldGenRegion region = (WorldGenRegion) (Object) this;
        ServerLevel level = ((ServerLevelAccessor) region).getLevel();
        if (mob.level() != level) {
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

        SnowGolem golem = EntityType.SNOW_GOLEM.create(level, EntitySpawnReason.CHUNK_GENERATION);
        if (golem == null) {
            return;
        }

        golem.snapTo(mob.getX(), mob.getY(), mob.getZ(), mob.getYRot(), mob.getXRot());
        golem.finalizeSpawn(
                region,
                region.getCurrentDifficultyAt(golem.blockPosition()),
                EntitySpawnReason.CHUNK_GENERATION,
                null
        );

        mob.discard();
        region.addFreshEntity(golem);
        cir.setReturnValue(true);
    }
}
