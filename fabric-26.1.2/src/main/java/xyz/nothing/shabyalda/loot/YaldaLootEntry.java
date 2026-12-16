package xyz.nothing.shabyalda.loot;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import xyz.nothing.shabyalda.YaldaRandom;

import java.util.List;
import java.util.function.Consumer;

public class YaldaLootEntry extends LootPoolSingletonContainer {
    private final YaldaRandom random;

    private YaldaLootEntry(int weight, int quality, List<LootItemCondition> conditions,
                           List<LootItemFunction> functions, YaldaRandom random) {
        super(weight, quality, conditions, functions);
        this.random = random;
    }

    public static LootPoolSingletonContainer.Builder<?> builder(YaldaRandom random) {
        return simpleBuilder((weight, quality, conditions, functions) ->
                new YaldaLootEntry(weight, quality, conditions, functions, random)
        );
    }

    @Override
    protected void createItemStack(Consumer<ItemStack> consumer, LootContext context) {
        consumer.accept(new ItemStack(random.getRandomItem()));
    }

    @Override
    public MapCodec<YaldaLootEntry> codec() {
        return MapCodec.unit(this);
    }
}
