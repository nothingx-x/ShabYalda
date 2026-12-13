package xyz.nothing.yaldaitems;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.yaldaitems.item.YaldaItemFabric;
import xyz.nothing.yaldaitems.item.builtin.anar.Anar;
import xyz.nothing.yaldaitems.listener.GreetingListener;
import xyz.nothing.yaldaitems.listener.WorldListener;
import xyz.nothing.yaldaitems.manager.ItemManagerImpl;
import xyz.nothing.yaldaitems.registry.ItemRegistry;

import java.util.Random;
import java.util.Set;

public class YaldaItems implements ModInitializer {
    public static final String MOD_ID = "yalda-items";

    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private final Random random = new Random();
    private ItemRegistry itemRegistry;

    @Override
    public void onInitialize() {
        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.

        LOGGER.info("Hello Yalda Items!");
        itemRegistry = new ItemRegistry();
        ItemManagerImpl itemManager = new ItemManagerImpl(itemRegistry);

        itemRegistry.register(new Anar().build());

        YaldaComponents.initialize();
        itemManager.initialize();
        YaldaBlocks.initialize();

        LootTableEvents.MODIFY.register((key, tableBuilder, source, holder) -> {
            if (source.isBuiltin() &&
                    EntityType.SNOW_GOLEM.getDefaultLootTable().orElseThrow().equals(key) ||
                    EntityType.ZOMBIE.getDefaultLootTable().orElseThrow().equals(key) ||
                    EntityType.SKELETON.getDefaultLootTable().orElseThrow().equals(key)
            ) {
                LootPool.Builder pool = LootPool.lootPool()
                        .add(LootItem.lootTableItem(this::getRandomItem)
                                .when(LootItemRandomChanceCondition.randomChance(0.7F))
                        );
                tableBuilder.withPool(pool);
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(new WorldListener());
        ServerPlayerEvents.JOIN.register(new GreetingListener());
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    private Item getRandomItem() {
        int i = 0;
        Set<YaldaItemFabric> all = itemRegistry.all();
        int r = random.nextInt(all.size());
        for (YaldaItemFabric item : all) {
            if (i == r) {
                return BuiltInRegistries.ITEM.get(item.itemKey()).orElseThrow().value();
            }
            i++;
        }
        throw new IllegalArgumentException();
    }
}
