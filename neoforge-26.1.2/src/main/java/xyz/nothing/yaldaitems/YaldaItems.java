package xyz.nothing.yaldaitems;


import com.mojang.logging.LogUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;
import xyz.nothing.yaldaitems.item.YaldaItemNeoforge;
import xyz.nothing.yaldaitems.item.builtin.anar.Anar;
import xyz.nothing.yaldaitems.manager.ItemManagerImpl;
import xyz.nothing.yaldaitems.registry.ItemRegistry;

import java.util.Random;
import java.util.Set;

@Mod(YaldaItems.MODID)
public class YaldaItems {
    public static final String MODID = "yalda_items";
    public static final Logger LOGGER = LogUtils.getLogger();
    private final Random random = new Random();
    private ItemRegistry itemRegistry;
    
    public YaldaItems() {
        NeoForge.EVENT_BUS.register(this);
        itemRegistry = new ItemRegistry();
        ItemManagerImpl itemManager = new ItemManagerImpl(itemRegistry);

        itemRegistry.register(new Anar().build());

//        YaldaComponents.initialize();
//        itemManager.initialize();
    }

    @SubscribeEvent
    public void onEntityJump(LivingEvent.LivingJumpEvent event) {
        LOGGER.info("entity {} is jumping..", event.getEntity().getName().getString());
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    private Item getRandomItem() {
        int i = 0;
        Set<YaldaItemNeoforge> all = itemRegistry.all();
        int r = random.nextInt(all.size());
        for (YaldaItemNeoforge item : all) {
            if (i == r) {
                return item.createItem();
            }
            i++;
        }
        throw new IllegalArgumentException();
    }
}
