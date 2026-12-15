package xyz.nothing.shabyalda.item;


import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import xyz.nothing.shabyalda.core.YaldaItem;
import xyz.nothing.shabyalda.core.mechanic.Mechanic;
import xyz.nothing.shabyalda.item.mechanic.ItemFinishUseMechanicNeoforge;
import xyz.nothing.shabyalda.item.mechanic.ItemUseMechanicNeoforge;

import java.util.List;

public interface YaldaItemNeoforge extends YaldaItem<Item> {
    List<ItemUseMechanicNeoforge> getItemUseMechanic();

    List<ItemFinishUseMechanicNeoforge> getItemFinishUseMechanic();
    ResourceKey<Item> itemKey();

    void handleUse(Mechanic.Ctx<Player, Item> ctx);

    void handleFinishUse(Mechanic.Ctx<Player, Item> ctx);
}
