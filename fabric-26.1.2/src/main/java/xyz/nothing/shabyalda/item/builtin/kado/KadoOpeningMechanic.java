package xyz.nothing.shabyalda.item.builtin.kado;


import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xyz.nothing.shabyalda.YaldaRandom;
import xyz.nothing.shabyalda.core.Priority;
import xyz.nothing.shabyalda.core.mechanic.AbstractMechanic;
import xyz.nothing.shabyalda.item.mechanic.ItemUseMechanicFabric;

public class KadoOpeningMechanic extends AbstractMechanic implements ItemUseMechanicFabric {
    public static final String ID = "kado_opening";
    private final YaldaRandom yaldaRandom;
    public KadoOpeningMechanic(YaldaRandom yaldaRandom) {
        super(ID);
        this.yaldaRandom = yaldaRandom;
        priority = Priority.HIGH;
    }

    @Override
    public void onUse(Ctx<Player, Item> ctx) {
        Player player = ctx.player();
        if (player.level().isClientSide()) {
            return;
        }

        ItemStack gift;
        if (player.getMainHandItem().getItem() == ctx.item()) {
            gift = player.getMainHandItem();
        } else if (player.getOffhandItem().getItem() == ctx.item()) {
            gift = player.getOffhandItem();
        } else {
            return;
        }

        gift.shrink(1);
        Item item = yaldaRandom.getRandomItem();
        player.level().playSound(null, player.blockPosition(), SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 1.0F, 1.0F);
        player.getInventory().placeItemBackInInventory(new ItemStack(item, 1));
    }
}
