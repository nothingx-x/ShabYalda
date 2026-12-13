package xyz.nothing.yaldaitems.item.builtin.anar;


import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.yaldaitems.YaldaItems;
import xyz.nothing.yaldaitems.core.Priority;
import xyz.nothing.yaldaitems.item.mechanic.ItemUseMechanicNeoforge;

public class AnarUseMechanic implements ItemUseMechanicNeoforge {
    private static final Logger LOGGER = LoggerFactory.getLogger(YaldaItems.MODID);

    @Override
    public Priority getPriority() {
        return Priority.HIGHEST;
    }

    @Override
    public void onUse(Ctx<Player, Item> ctx) {
        LOGGER.info("Player {} used anar", ctx.player().getDisplayName());
    }
}
