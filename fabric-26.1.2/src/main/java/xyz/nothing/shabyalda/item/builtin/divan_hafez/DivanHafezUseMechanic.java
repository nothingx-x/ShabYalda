package xyz.nothing.shabyalda.item.builtin.divan_hafez;


import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xyz.nothing.shabyalda.core.Priority;
import xyz.nothing.shabyalda.core.constant.Constants;
import xyz.nothing.shabyalda.core.mechanic.AbstractMechanic;
import xyz.nothing.shabyalda.item.mechanic.ItemUseMechanicFabric;

import java.util.concurrent.ThreadLocalRandom;

public class DivanHafezUseMechanic extends AbstractMechanic implements ItemUseMechanicFabric {
    public static final String ID = "divan_hafez_fal";
    private static final int COOLDOWN_TICKS = 20 * 5;
    private static final int LUCK_DURATION_TICKS = 20 * 30;

    protected DivanHafezUseMechanic() {
        super(ID);
        priority = Priority.HIGH;
    }

    @Override
    public void onUse(Ctx<Player, Item> ctx) {
        Player player = ctx.player();
        if (player.level().isClientSide()) {
            return;
        }

        ItemStack icon = new ItemStack(ctx.item());
        if (player.getCooldowns().isOnCooldown(icon)) {
            return;
        }
        player.getCooldowns().addCooldown(icon, COOLDOWN_TICKS);

        String verse = Constants.DIVAN_HAFEZ[ThreadLocalRandom.current().nextInt(Constants.DIVAN_HAFEZ.length)];
        player.sendSystemMessage(Component.literal("§d" + verse));
        player.addEffect(new MobEffectInstance(MobEffects.LUCK, LUCK_DURATION_TICKS, 0));
        player.level().playSound(null, player.blockPosition(), SoundEvents.BOOK_PAGE_TURN, SoundSource.PLAYERS, 1.0F, 1.0F);
    }
}
