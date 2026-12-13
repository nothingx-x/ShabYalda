package xyz.nothing.yaldaitems.data;


import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import xyz.nothing.yaldaitems.YaldaItems;

public class YaldaWorldData extends SavedData {
    private boolean greeted = false;

    public static Codec<YaldaWorldData> CODEC = RecordCodecBuilder.create(instance ->
        instance.group(
                Codec.BOOL.fieldOf("greeted").forGetter(YaldaWorldData::isGreeted)
        ).apply(instance,(greeted) -> {
            YaldaWorldData data = new YaldaWorldData();
            data.setGreeted(greeted);
            return data;
        })
    );

    public static final SavedDataType<YaldaWorldData> TYPE = new SavedDataType<>(
            YaldaItems.id("yaldaworld_data"), // File name: yaldaworld_data.dat
            YaldaWorldData::new, // Supplier for a new instance if none exists
            CODEC,               // The Codec from above
            null                 // DataFixer, not needed here
    );

    public boolean isGreeted() {
        return greeted;
    }

    public void setGreeted(boolean greeted) {
        this.greeted = greeted;
        setDirty(true);
    }

    public static YaldaWorldData get(MinecraftServer server) {
        return server.getDataStorage().computeIfAbsent(TYPE);
    }
}
