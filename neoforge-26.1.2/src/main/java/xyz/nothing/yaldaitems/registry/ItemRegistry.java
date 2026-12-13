package xyz.nothing.yaldaitems.registry;


import xyz.nothing.yaldaitems.item.YaldaItemNeoforge;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ItemRegistry {
    private final Map<String, YaldaItemNeoforge> items = new ConcurrentHashMap<>();

    public YaldaItemNeoforge getItem(String name) {
        return items.get(name);
    }

    public void register(YaldaItemNeoforge item) {
        items.put(item.getInternalName(), item);
    }

    public Set<YaldaItemNeoforge> all() {
        return new HashSet<>(items.values());
    }
}
