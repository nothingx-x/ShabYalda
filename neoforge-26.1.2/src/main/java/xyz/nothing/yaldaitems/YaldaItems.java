package xyz.nothing.yaldaitems;


import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

@Mod(YaldaItems.MODID)
public class YaldaItems {
    public static final String MODID = "yalda_items";
    public static final Logger LOGGER = LogUtils.getLogger();

    public YaldaItems() {
        NeoForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onEntityJump(LivingEvent.LivingJumpEvent event) {
        LOGGER.info("entity {} is jumping..", event.getEntity().getName().getString());
    }
}
