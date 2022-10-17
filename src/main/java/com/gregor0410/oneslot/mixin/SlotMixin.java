package com.gregor0410.oneslot.mixin;

import com.gregor0410.oneslot.mixin.access.SlotAccess;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Slot.class)
public class SlotMixin {
    @Shadow @Final public Inventory inventory;

    @Shadow @Final private int index;

    @Inject(method = "canInsert",at=@At("HEAD"),cancellable = true)
    private void onCanInsert(CallbackInfoReturnable<Boolean> cir) {
        if (inventory instanceof PlayerInventory && !(index == 0 || (index > 35 && index < 40))) {
            cir.setReturnValue(false);
        }
    }
    @Inject(method = "getStack",at=@At("HEAD"),cancellable = true)
    private void onGetStack(CallbackInfoReturnable<ItemStack> cir) {
        if (inventory instanceof PlayerInventory && !(index == 0 || (index > 35 && index < 40))) {
            cir.setReturnValue(ItemStack.EMPTY);
        }
    }
    @Inject(method="doDrawHoveringEffect",at=@At("HEAD"),cancellable = true)
    private void onDoDrawHoveringEffect(CallbackInfoReturnable<Boolean> cir) {
        if (inventory instanceof PlayerInventory && !(index == 0 || (index > 35 && index < 40))) {
            cir.setReturnValue(false);
        }
    }
}
