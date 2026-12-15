package xyz.nothing.shabyalda.core.mechanic;


import xyz.nothing.shabyalda.core.Priority;

public abstract class AbstractMechanic implements Mechanic{
    protected final String id;
    protected Priority priority = Priority.LOWEST;

    protected AbstractMechanic(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public Priority getPriority() {
        return priority;
    }
}
