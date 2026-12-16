package xyz.nothing.shabyalda.core;

import java.util.HashSet;
import java.util.Set;

public interface YaldaItemRegistry<T extends YaldaItem<?>> {
    T getItem(String name);

    void register(T item);

    Set<T> all();
}
