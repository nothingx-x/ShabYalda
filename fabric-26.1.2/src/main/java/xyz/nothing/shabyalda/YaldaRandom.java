package xyz.nothing.shabyalda;


import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import xyz.nothing.shabyalda.core.YaldaItemRegistry;
import xyz.nothing.shabyalda.item.YaldaItemFabric;

import java.security.SecureRandom;
import java.util.Random;
import java.util.Set;

public class YaldaRandom {
    private final SecureRandom random = new SecureRandom();
    private final YaldaItemRegistry<YaldaItemFabric> registry;

    public YaldaRandom(YaldaItemRegistry<YaldaItemFabric> registry) {
        this.registry = registry;
    }

    public Item getRandomItem() {
        int i = 0;
        Set<YaldaItemFabric> all = registry.all();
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
