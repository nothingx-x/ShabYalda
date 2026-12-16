package xyz.nothing.shabyalda.item.builtin.kado;


import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import xyz.nothing.shabyalda.YaldaComponents;
import xyz.nothing.shabyalda.YaldaRandom;
import xyz.nothing.shabyalda.core.Builder;
import xyz.nothing.shabyalda.item.YaldaItemFabric;
import xyz.nothing.shabyalda.item.YaldaItemFabricImpl;

public class Kado implements Builder<YaldaItemFabric> {
    private final YaldaRandom yaldaRandom;

    public Kado(YaldaRandom yaldaRandom) {
        this.yaldaRandom = yaldaRandom;
    }

    @Override
    public YaldaItemFabric build() {
        YaldaItemFabric item = new YaldaItemFabricImpl("kado");
        item.setDisplayName("§cKado");
        item.addMechanic(new KadoOpeningMechanic(yaldaRandom));
        item.setDelegateConstructor(existing -> {
            Item.Properties properties = new Item.Properties();

            properties.stacksTo(existing.getMaxStackSize());
            properties.component(YaldaComponents.ITEM_INTERNAL_NAME, existing.getInternalName());
            properties.component(DataComponents.CUSTOM_NAME, Component.literal(existing.getDisplayName()));
            properties.setId(((YaldaItemFabric) existing).itemKey());

            Item newItem = new Item(properties);

            return newItem;
        });
        return item;
    }
}
