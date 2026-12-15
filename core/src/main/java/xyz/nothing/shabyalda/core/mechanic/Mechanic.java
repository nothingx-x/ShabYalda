package xyz.nothing.shabyalda.core.mechanic;


import xyz.nothing.shabyalda.core.Priority;

public interface Mechanic {
    String getId();

    Priority getPriority();

    record Ctx<P, I>(P player, I item) {

    }
}
