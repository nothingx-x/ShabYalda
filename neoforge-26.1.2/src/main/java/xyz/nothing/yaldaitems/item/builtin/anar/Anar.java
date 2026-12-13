package xyz.nothing.yaldaitems.item.builtin.anar;


import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import xyz.nothing.yaldaitems.YaldaComponents;
import xyz.nothing.yaldaitems.core.Builder;
import xyz.nothing.yaldaitems.item.YaldaItemNeoforge;
import xyz.nothing.yaldaitems.item.YaldaItemNeoforgeImpl;

public class Anar implements Builder<YaldaItemNeoforge> {
    @Override
    public YaldaItemNeoforge build() {
        YaldaItemNeoforge item = new YaldaItemNeoforgeImpl("anar");
        item.setDisplayName("§cAnar");
        item.addMechanic(new AnarUseMechanic());
        item.setDelegateConstructor(existing -> {
            Item.Properties properties = new Item.Properties();

            properties.stacksTo(existing.getMaxStackSize());
            properties.component(YaldaComponents.ITEM_INTERNAL_NAME, existing.getInternalName());
            properties.component(DataComponents.CUSTOM_NAME, Component.literal(existing.getDisplayName()));
            properties.setId(((YaldaItemNeoforge) existing).itemKey());
            properties.food(new FoodProperties.Builder().build());

            Item newItem = new Item(properties);

            return newItem;
        });
        return item;
    }
}
