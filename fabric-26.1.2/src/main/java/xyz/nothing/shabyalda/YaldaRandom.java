package xyz.nothing.shabyalda;


import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import xyz.nothing.shabyalda.core.YaldaItemRegistry;
import xyz.nothing.shabyalda.item.YaldaItemFabric;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class YaldaRandom {
    private final YaldaItemRegistry<YaldaItemFabric> registry;
    private final List<YaldaItemFabric> bag = new ArrayList<>();
    private YaldaItemFabric lastItem;

    public YaldaRandom(YaldaItemRegistry<YaldaItemFabric> registry) {
        this.registry = registry;
    }

    public synchronized Item getRandomItem() {
        if (bag.isEmpty()) {
            refillBag();
        }

        YaldaItemFabric item = bag.removeLast();
        lastItem = item;
        return BuiltInRegistries.ITEM.get(item.itemKey()).orElseThrow().value();
    }

    private void refillBag() {
        bag.clear();
        bag.addAll(registry.all());
        if (bag.isEmpty()) {
            throw new IllegalStateException("No Yalda items registered");
        }

        Collections.shuffle(bag, ThreadLocalRandom.current());

        // Avoid repeating the previous item as the first draw of the new bag.
        if (bag.size() > 1 && lastItem != null
                && bag.getLast().getInternalName().equals(lastItem.getInternalName())) {
            int swapIndex = ThreadLocalRandom.current().nextInt(bag.size() - 1);
            Collections.swap(bag, swapIndex, bag.size() - 1);
        }
    }
}
