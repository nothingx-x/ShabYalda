package xyz.nothing.shabyalda.mixin;


import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.nothing.shabyalda.event.ItemFinishUsingCallback;

@Mixin(Item.class)
public class ItemFinishUsingMixin {
    @Inject(method = "finishUsingItem", at = @At("HEAD"), cancellable = true)
    private void onFinishUsing(ItemStack itemStack, Level level, LivingEntity entity, CallbackInfoReturnable<ItemStack> cir) {
        // avoid running logic twice in client side
        if (!level.isClientSide() && entity instanceof ServerPlayer player) {
           var result = ItemFinishUsingCallback.EVENT.invoker().interact(player, itemStack);
           if (result == InteractionResult.FAIL) {
               cir.cancel();
           }
        }
    }
}
