package xyz.nothing.shabyalda.core;


public interface ItemManager<I,S> {
    YaldaItem<S> findYaldaItem(I itemStack);
}
