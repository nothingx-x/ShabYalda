package xyz.nothing.shabyalda;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.shabyalda.data.YaldaWorldData;
import xyz.nothing.shabyalda.item.YaldaItemFabric;
import xyz.nothing.shabyalda.item.builtin.anar.Anar;
import xyz.nothing.shabyalda.listener.GreetingListener;
import xyz.nothing.shabyalda.listener.WorldListener;
import xyz.nothing.shabyalda.manager.ItemManagerImpl;
import xyz.nothing.shabyalda.packet.GreetedPayload;
import xyz.nothing.shabyalda.registry.YaldaItemRegistry;

import java.util.Random;
import java.util.Set;

public class ShabYalda implements ModInitializer {
    public static final String MOD_ID = "shab-yalda";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private final Random random = new Random();
    private YaldaItemRegistry yaldaItemRegistry;

    @Override
    public void onInitialize() {

        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.

        LOGGER.info("Hello Yalda Items!");
        yaldaItemRegistry = new YaldaItemRegistry();
        ItemManagerImpl itemManager = new ItemManagerImpl(yaldaItemRegistry);

        yaldaItemRegistry.register(new Anar().build());

        YaldaComponents.initialize();
        itemManager.initialize();
        YaldaBlocks.initialize();

        PayloadTypeRegistry.clientboundPlay().register(GreetedPayload.TYPE, GreetedPayload.CODEC);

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

        WorldListener worldListener = new WorldListener();
        ServerTickEvents.END_SERVER_TICK.register(worldListener);
        ServerLifecycleEvents.SERVER_STOPPING.register(worldListener);
        
        ServerPlayerEvents.JOIN.register(new GreetingListener());
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    private Item getRandomItem() {
        int i = 0;
        Set<YaldaItemFabric> all = yaldaItemRegistry.all();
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
