package xyz.nothing.shabyalda.core.mechanic;


public interface ItemUseMechanic<P, I> extends Mechanic {
    String ID = "item_use";

    void onUse(Ctx<P, I> ctx);

    @Override
    default String getId() {
        return ID;
    }
}
