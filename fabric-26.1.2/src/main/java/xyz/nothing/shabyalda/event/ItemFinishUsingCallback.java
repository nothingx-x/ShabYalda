package xyz.nothing.shabyalda.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public interface ItemFinishUsingCallback{
    Event<ItemFinishUsingCallback> EVENT = EventFactory.createArrayBacked(ItemFinishUsingCallback.class,
            (callbacks) -> (player, itemStack) -> {
        for (ItemFinishUsingCallback callback : callbacks) {
            var result = callback.interact(player,itemStack);
            if (result != InteractionResult.PASS) {
                return result;
            }
        }
        return InteractionResult.PASS;
    });

    InteractionResult interact(Player player, ItemStack stack);
}
