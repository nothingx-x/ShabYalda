package xyz.nothing.shabyalda.item.builtin.chips_slice;


import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import xyz.nothing.shabyalda.YaldaComponents;
import xyz.nothing.shabyalda.core.Builder;
import xyz.nothing.shabyalda.item.YaldaItemFabric;
import xyz.nothing.shabyalda.item.YaldaItemFabricImpl;

public class ChipsSlice implements Builder<YaldaItemFabric> {
    @Override
    public YaldaItemFabric build() {
        YaldaItemFabric item = new YaldaItemFabricImpl("chips-slice");
        item.setDisplayName("§cChips");
        item.setDelegateConstructor(existing -> {
            Item.Properties properties = new Item.Properties();

            properties.stacksTo(existing.getMaxStackSize());
            properties.component(YaldaComponents.ITEM_INTERNAL_NAME, existing.getInternalName());
            properties.component(DataComponents.CUSTOM_NAME, Component.literal(existing.getDisplayName()));
            properties.setId(((YaldaItemFabric) existing).itemKey());
            properties.food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.6F).build());

            Item newItem = new Item(properties);

            return newItem;
        });
        return item;
    }
}
