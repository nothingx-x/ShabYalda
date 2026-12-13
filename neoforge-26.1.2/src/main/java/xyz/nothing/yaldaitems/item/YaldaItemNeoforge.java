package xyz.nothing.yaldaitems.item;


import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import xyz.nothing.yaldaitems.core.YaldaItem;
import xyz.nothing.yaldaitems.core.mechanic.Mechanic;
import xyz.nothing.yaldaitems.item.mechanic.ItemFinishUseMechanicNeoforge;
import xyz.nothing.yaldaitems.item.mechanic.ItemUseMechanicNeoforge;

import java.util.List;

public interface YaldaItemNeoforge extends YaldaItem<Item> {
    List<ItemUseMechanicNeoforge> getItemUseMechanic();

    List<ItemFinishUseMechanicNeoforge> getItemFinishUseMechanic();
    ResourceKey<Item> itemKey();

    void handleUse(Mechanic.Ctx<Player, Item> ctx);

    void handleFinishUse(Mechanic.Ctx<Player, Item> ctx);
}
