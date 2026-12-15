package xyz.nothing.shabyalda.item.builtin.anar;


import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import xyz.nothing.shabyalda.YaldaComponents;
import xyz.nothing.shabyalda.core.Builder;
import xyz.nothing.shabyalda.item.YaldaItemNeoforge;
import xyz.nothing.shabyalda.item.YaldaItemNeoforgeImpl;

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
