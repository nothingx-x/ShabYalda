package xyz.nothing.shabyalda.manager;


import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.shabyalda.YaldaComponents;
import xyz.nothing.shabyalda.ShabYalda;
import xyz.nothing.shabyalda.core.ItemManager;
import xyz.nothing.shabyalda.core.YaldaItemRegistry;
import xyz.nothing.shabyalda.core.mechanic.Mechanic;
import xyz.nothing.shabyalda.event.ItemFinishUsingCallback;
import xyz.nothing.shabyalda.item.YaldaItemFabric;
import xyz.nothing.shabyalda.registry.YaldaItemRegistryImpl;

public class ItemManagerImpl implements ItemManager<ItemStack, Item> {
    private static final Logger LOGGER = LoggerFactory.getLogger(ShabYalda.MOD_ID);
    private final YaldaItemRegistry<YaldaItemFabric> yaldaItemRegistry;

    public ItemManagerImpl(YaldaItemRegistry<YaldaItemFabric> yaldaItemRegistry) {
        this.yaldaItemRegistry = yaldaItemRegistry;
    }

    public void initialize() {
        for (YaldaItemFabric item : yaldaItemRegistry.all()) {
            LOGGER.info("Registering item: {}", item.getInternalName());
            item.setup();
            Item itemStack = item.createItem();
            Registry.register(BuiltInRegistries.ITEM, item.itemKey(), itemStack);
            CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output -> {
                output.accept(itemStack);
            });
        }

        UseItemCallback.EVENT.register((player, level, hand) -> {
            if (level.isClientSide()) {
                return InteractionResult.PASS;
            }

            ItemStack itemStack = player.getItemInHand(hand);
            if (itemStack == null || itemStack.is(Items.AIR)) {
                return InteractionResult.PASS;
            }

            YaldaItemFabric yaldaItem = findYaldaItem(itemStack);
            if (yaldaItem == null) {
                return InteractionResult.PASS;
            }

            yaldaItem.handleUse(new Mechanic.Ctx<>(player, itemStack.getItem()));

            return InteractionResult.PASS;
        });

        ItemFinishUsingCallback.EVENT.register((player, stack) -> {
            ItemStack itemStack = stack;
            if (itemStack == null || itemStack.is(Items.AIR)) {
                return InteractionResult.PASS;
            }

            YaldaItemFabric yaldaItem = findYaldaItem(itemStack);
            if (yaldaItem == null) {
                return InteractionResult.PASS;
            }

            yaldaItem.handleFinishUse(new Mechanic.Ctx<>(player, itemStack.getItem()));

            return InteractionResult.PASS;
        });
    }

    @Override
    public YaldaItemFabric findYaldaItem(ItemStack itemStack) {
        String internalName = itemStack.get(YaldaComponents.ITEM_INTERNAL_NAME);

        if (internalName == null) {
            return null;
        }

        return yaldaItemRegistry.getItem(internalName);
    }
}
