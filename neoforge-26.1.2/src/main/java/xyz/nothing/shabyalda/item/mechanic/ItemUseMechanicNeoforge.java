package xyz.nothing.shabyalda.item.mechanic;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import xyz.nothing.shabyalda.core.mechanic.ItemUseMechanic;

public interface ItemUseMechanicNeoforge extends ItemUseMechanic<Player, Item> {
    @Override
    default void onUse(Ctx<Player, Item> ctx) {

    }
}
