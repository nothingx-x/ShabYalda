package xyz.nothing.yaldaitems.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import xyz.nothing.yaldaitems.YaldaComponents;
import xyz.nothing.yaldaitems.YaldaItems;
import xyz.nothing.yaldaitems.core.YaldaItem;
import xyz.nothing.yaldaitems.core.mechanic.Mechanic;
import xyz.nothing.yaldaitems.item.mechanic.ItemFinishUseMechanicNeoforge;
import xyz.nothing.yaldaitems.item.mechanic.ItemUseMechanicNeoforge;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class YaldaItemNeoforgeImpl implements YaldaItemNeoforge {
    protected final String internalName;
    protected String displayName;
    protected int maxStackSize = 64;
    protected ResourceKey<Item> itemKey;
    protected List<Mechanic> mechanics = new ArrayList<>();
    protected List<ItemUseMechanicNeoforge> itemUseMechanicNeoforges = new ArrayList<>();
    protected Function<YaldaItem<Item>, Item> delegate;

    public YaldaItemNeoforgeImpl(String internalName) {
        this.internalName = internalName;
        this.itemKey = ResourceKey.create(Registries.ITEM, YaldaItems.id(getInternalName()));
    }

    @Override
    public String getInternalName() {
        return internalName;
    }

    @Override
    public String getDisplayName() {
        return displayName;
    }

    @Override
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public int getMaxStackSize() {
        return maxStackSize;
    }

    @Override
    public void setMaxStackSize(int maxStackSize) {
        this.maxStackSize = maxStackSize;
    }

    @Override
    public List<Mechanic> getMechanics() {
        return mechanics;
    }

    @Override
    public void addMechanic(Mechanic mechanic) {
        mechanics.add(mechanic);
    }

    @Override
    public ResourceKey<Item> itemKey() {
        return itemKey;
    }

    @Override
    public void setDelegateConstructor(Function<YaldaItem<Item>, Item> delegate) {
        this.delegate = delegate;
    }

    @Override
    public void setup() {
        getMechanics().sort(Comparator
                .comparingInt(mechanic -> ((Mechanic)mechanic).getPriority().ordinal())
                .thenComparing(mechanic-> ((Mechanic)mechanic).getId())
        );

        itemUseMechanicNeoforges = getMechanics().stream()
                .filter(mechanic -> mechanic instanceof ItemUseMechanicNeoforge)
                .map(mechanic -> (ItemUseMechanicNeoforge) mechanic)
                .toList();
    }

    @Override
    public Item createItem() {
        if (delegate != null) {
            return delegate.apply(this);
        }

        Item.Properties properties = new Item.Properties();

        properties.stacksTo(getMaxStackSize());
        properties.component(YaldaComponents.ITEM_INTERNAL_NAME, getInternalName());
        properties.component(DataComponents.CUSTOM_NAME, Component.literal(getDisplayName()));
        properties.setId(itemKey());

        Item item = new Item(properties);

        return item;
    }

    @Override
    public List<ItemUseMechanicNeoforge> getItemUseMechanic() {
        return itemUseMechanicNeoforges;
    }

    @Override
    public List<ItemFinishUseMechanicNeoforge> getItemFinishUseMechanic() {
        return List.of();
    }

    @Override
    public void handleUse(Mechanic.Ctx<Player, Item> ctx) {
        for (ItemUseMechanicNeoforge mechanic : getItemUseMechanic()) {
            mechanic.onUse(ctx);
        }
    }

    @Override
    public void handleFinishUse(Mechanic.Ctx<Player, Item> ctx) {
        for (ItemFinishUseMechanicNeoforge mechanic : getItemFinishUseMechanic()) {
            mechanic.onFinishUse(ctx);
        }
    }
}
