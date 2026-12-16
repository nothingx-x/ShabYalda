package xyz.nothing.shabyalda.item.builtin.hendovane;


import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import xyz.nothing.shabyalda.core.Priority;
import xyz.nothing.shabyalda.core.mechanic.AbstractMechanic;
import xyz.nothing.shabyalda.item.mechanic.ItemFinishUseMechanicFabric;
import xyz.nothing.shabyalda.util.YaldaTime;

public class HendovaneEatMechanic extends AbstractMechanic implements ItemFinishUseMechanicFabric {
    public static final String ID = "hendovane_eat";
    private static final int NIGHT_BUFF_DURATION_TICKS = 20 * 30;

    protected HendovaneEatMechanic() {
        super(ID);
        priority = Priority.HIGH;
    }

    @Override
    public void onFinishUse(Ctx<Player, Item> ctx) {
        Player player = ctx.player();
        if (player.level().isClientSide()) {
            return;
        }

        if (!YaldaTime.isNight(player.level())) {
            return;
        }

        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, NIGHT_BUFF_DURATION_TICKS, 0));
    }
}
