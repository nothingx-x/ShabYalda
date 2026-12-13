package xyz.nothing.yaldaitems;


import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;

public class YaldaComponents {
    public static DataComponentType<String> ITEM_INTERNAL_NAME = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            YaldaItems.id("internal_name"),
            DataComponentType.<String>builder().persistent(Codec.STRING).build()
    );

    public static void initialize() {

    }
}
