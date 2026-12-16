package xyz.nothing.shabyalda.item.builtin.quran;


import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xyz.nothing.shabyalda.core.Priority;
import xyz.nothing.shabyalda.core.mechanic.AbstractMechanic;
import xyz.nothing.shabyalda.item.mechanic.ItemUseMechanicFabric;

import java.util.List;

public class QuranUseMechanic extends AbstractMechanic implements ItemUseMechanicFabric {
    public static final String ID = "quran_recite";
    private static final int COOLDOWN_TICKS = 20 * 60;
    private static final int RESISTANCE_DURATION_TICKS = 20 * 15;
    private static final int REGENERATION_DURATION_TICKS = 20 * 5;

    protected QuranUseMechanic() {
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

        List<Holder<MobEffect>> harmfulEffects = player.getActiveEffects().stream()
                .filter(effect -> !effect.getEffect().value().isBeneficial())
                .map(MobEffectInstance::getEffect)
                .toList();
        harmfulEffects.forEach(player::removeEffect);

        player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, RESISTANCE_DURATION_TICKS, 0));
        player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, REGENERATION_DURATION_TICKS, 0));
        player.sendSystemMessage(Component.literal("§6Allah o Akbar"));
        player.level().playSound(null, player.blockPosition(), SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, SoundSource.PLAYERS, 1.0F, 1.0F);
    }
}
