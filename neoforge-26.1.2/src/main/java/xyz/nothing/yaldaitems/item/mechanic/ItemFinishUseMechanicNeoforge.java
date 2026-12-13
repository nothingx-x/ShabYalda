package xyz.nothing.yaldaitems.item.mechanic;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import xyz.nothing.yaldaitems.core.mechanic.ItemFinishUseMechanic;

public interface ItemFinishUseMechanicNeoforge extends ItemFinishUseMechanic<Player, Item> {
    @Override
    default void onFinishUse(Ctx<Player, Item> ctx) {

    }
}
