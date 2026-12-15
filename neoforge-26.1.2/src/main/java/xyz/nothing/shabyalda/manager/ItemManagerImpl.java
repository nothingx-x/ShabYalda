package xyz.nothing.shabyalda.manager;


import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.shabyalda.YaldaComponents;
import xyz.nothing.shabyalda.YaldaItems;
import xyz.nothing.shabyalda.core.ItemManager;
import xyz.nothing.shabyalda.item.YaldaItemNeoforge;
import xyz.nothing.shabyalda.registry.ItemRegistry;

public class ItemManagerImpl implements ItemManager<ItemStack, Item> {
    private static final Logger LOGGER = LoggerFactory.getLogger(YaldaItems.MODID);
    private final ItemRegistry itemRegistry;

    public ItemManagerImpl(ItemRegistry itemRegistry) {
        this.itemRegistry = itemRegistry;
    }

    public void initialize() {
        for (YaldaItemNeoforge item : itemRegistry.all()) {
            LOGGER.info("Registering item: {}", item.getInternalName());
            item.setup();
            Item itemStack = item.createItem();
            Registry.register(BuiltInRegistries.ITEM, item.itemKey(), itemStack);
        }

        // TODO:
    }

    @Override
    public YaldaItemNeoforge findYaldaItem(ItemStack itemStack) {
        String internalName = itemStack.get(YaldaComponents.ITEM_INTERNAL_NAME);

        if (internalName == null) {
            return null;
        }


        return itemRegistry.getItem(internalName);
    }
}
