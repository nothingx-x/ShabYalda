package xyz.nothing.shabyalda.registry;


import xyz.nothing.shabyalda.core.YaldaItemRegistry;
import xyz.nothing.shabyalda.item.YaldaItemFabric;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class YaldaItemRegistryImpl implements YaldaItemRegistry<YaldaItemFabric> {
    private final Map<String, YaldaItemFabric> items = new ConcurrentHashMap<>();

    public YaldaItemFabric getItem(String name) {
        return items.get(name);
    }

    public void register(YaldaItemFabric item) {
        items.put(item.getInternalName(), item);
    }

    public Set<YaldaItemFabric> all() {
        return new HashSet<>(items.values());
    }
}
