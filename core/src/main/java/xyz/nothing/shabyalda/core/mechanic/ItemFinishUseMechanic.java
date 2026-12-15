package xyz.nothing.shabyalda.core.mechanic;


public interface ItemFinishUseMechanic<P, I> extends Mechanic {

    String ID = "item_finish_use";

    void onFinishUse(Ctx<P, I> ctx);

    @Override
    default String getId() {
        return ID;
    };
}
