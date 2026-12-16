package xyz.nothing.shabyalda.item.builtin.anar;


import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.shabyalda.ShabYalda;
import xyz.nothing.shabyalda.core.Priority;
import xyz.nothing.shabyalda.core.mechanic.AbstractMechanic;
import xyz.nothing.shabyalda.item.mechanic.ItemFinishUseMechanicFabric;
import xyz.nothing.shabyalda.util.YaldaTime;

public class AnarEatMechanic extends AbstractMechanic implements ItemFinishUseMechanicFabric {
    public static final String ID = "anar_eat";
    private static final Logger LOGGER = LoggerFactory.getLogger(ShabYalda.MOD_ID);
    private static final int NIGHT_BUFF_DURATION_TICKS = 20 * 30;

    protected AnarEatMechanic() {
        super(ID);
        priority = Priority.HIGH;
    }

    @Override
    public void onFinishUse(Ctx<Player, Item> ctx) {
        Player player = ctx.player();
        LOGGER.info("AnarEatMechanic executed for player {}", player.getDisplayName().getString());
        if (player.level().isClientSide()) {
            return;
        }

        ServerLevel level = (ServerLevel) player.level();
        int radius = 2;
        double total = radius * Math.PI * 2;
        for (int i = 0; i < total; i++) {
            double angle = 2 * Math.PI * i / total;
            double x = Math.cos(angle) * radius;
            double z = Math.sin(angle) * radius;
            Vec3 pos = player.position();
            level.getServer().execute(() -> {
                level.sendParticles(
                        ParticleTypes.FLAME,
                        true,
                        true,
                        pos.x + x,
                        pos.y + 0.5,
                        pos.z + z,
                        2,
                        0, 0, 0,    // no random spread
                        0           // speed
                );
            });
        }

        if (YaldaTime.isNight(level)) {
            player.addEffect(new MobEffectInstance(MobEffects.SPEED, NIGHT_BUFF_DURATION_TICKS, 0));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, NIGHT_BUFF_DURATION_TICKS, 0));
        }
    }
}
