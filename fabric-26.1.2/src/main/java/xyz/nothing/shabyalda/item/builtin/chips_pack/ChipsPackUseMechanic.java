package xyz.nothing.shabyalda.item.builtin.chips_pack;


import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xyz.nothing.shabyalda.ShabYalda;
import xyz.nothing.shabyalda.core.Priority;
import xyz.nothing.shabyalda.core.mechanic.AbstractMechanic;
import xyz.nothing.shabyalda.item.mechanic.ItemUseMechanicFabric;

public class ChipsPackUseMechanic extends AbstractMechanic implements ItemUseMechanicFabric {
    public static final String ID = "chips_pack_open";
    private static final int SLICES_PER_PACK = 4;

    protected ChipsPackUseMechanic() {
        super(ID);
        priority = Priority.HIGH;
    }

    @Override
    public void onUse(Ctx<Player, Item> ctx) {
        Player player = ctx.player();
        if (player.level().isClientSide()) {
            return;
        }

        ItemStack pack;
        if (player.getMainHandItem().getItem() == ctx.item()) {
            pack = player.getMainHandItem();
        } else if (player.getOffhandItem().getItem() == ctx.item()) {
            pack = player.getOffhandItem();
        } else {
            return;
        }

        Item slices = BuiltInRegistries.ITEM.getValue(ShabYalda.id("chips-slice"));
        if (slices == null) {
            return;
        }

        pack.shrink(1);
        player.level().playSound(null, player.blockPosition(), SoundEvents.BUNDLE_REMOVE_ONE, SoundSource.PLAYERS, 1.0F, 1.0F);
        player.getInventory().placeItemBackInInventory(new ItemStack(slices, SLICES_PER_PACK));
    }
}
