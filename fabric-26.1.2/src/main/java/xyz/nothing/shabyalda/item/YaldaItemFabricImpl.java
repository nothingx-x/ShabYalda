package xyz.nothing.shabyalda.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import xyz.nothing.shabyalda.YaldaComponents;
import xyz.nothing.shabyalda.ShabYalda;
import xyz.nothing.shabyalda.core.YaldaItem;
import xyz.nothing.shabyalda.core.mechanic.Mechanic;
import xyz.nothing.shabyalda.item.mechanic.ItemFinishUseMechanicFabric;
import xyz.nothing.shabyalda.item.mechanic.ItemUseMechanicFabric;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class YaldaItemFabricImpl implements YaldaItemFabric {
    protected final String internalName;
    protected String displayName;
    protected int maxStackSize = 64;
    protected ResourceKey<Item> itemKey;
    protected List<Mechanic> mechanics = new ArrayList<>();
    protected List<ItemUseMechanicFabric> itemUseMechanicFabrics = new ArrayList<>();
    protected List<ItemFinishUseMechanicFabric> itemFinishUseMechanics = new ArrayList<>();
    protected Function<YaldaItem<Item>, Item> delegate;

    public YaldaItemFabricImpl(String internalName) {
        this.internalName = internalName;
        this.itemKey = ResourceKey.create(Registries.ITEM, ShabYalda.id(getInternalName()));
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

        itemUseMechanicFabrics = getMechanics().stream()
                .filter(mechanic -> mechanic instanceof ItemUseMechanicFabric)
                .map(mechanic -> (ItemUseMechanicFabric) mechanic)
                .toList();

        itemFinishUseMechanics = getMechanics().stream()
                .filter(mechanic -> mechanic instanceof ItemFinishUseMechanicFabric)
                .map(mechanic -> (ItemFinishUseMechanicFabric) mechanic)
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
    public List<ItemUseMechanicFabric> getItemUseMechanic() {
        return itemUseMechanicFabrics;
    }

    @Override
    public List<ItemFinishUseMechanicFabric> getItemFinishUseMechanic() {
        return itemFinishUseMechanics;
    }

    @Override
    public void handleUse(Mechanic.Ctx<Player, Item> ctx) {
        for (ItemUseMechanicFabric mechanic : getItemUseMechanic()) {
            mechanic.onUse(ctx);
        }
    }

    @Override
    public void handleFinishUse(Mechanic.Ctx<Player, Item> ctx) {
        for (ItemFinishUseMechanicFabric mechanic : getItemFinishUseMechanic()) {
            mechanic.onFinishUse(ctx);
        }
    }
}
