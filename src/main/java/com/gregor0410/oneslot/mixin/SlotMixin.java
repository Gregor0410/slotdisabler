package com.gregor0410.oneslot.mixin;

import com.gregor0410.oneslot.Oneslot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Slot.class)
public abstract class SlotMixin {
    @Shadow @Final public Inventory inventory;

    @Mutable
    @Shadow @Final private int index;

    @Unique
    private int adjustSlotIndex(int original) {
        if (original<Math.max(Oneslot.config.inventorySize-1,1)) return original;
        if ((original>35&&original<40) || (Oneslot.offhandEnabled && original==40)) return original-36+Math.max(Oneslot.config.inventorySize-1,1);
        return inventory.size();
    }

    @Inject(method = "<init>",at=@At("TAIL"))
    private void setIndex(Inventory inventory, int index, int x, int y, CallbackInfo ci){
        if(inventory instanceof PlayerInventory){
            this.index = adjustSlotIndex(index);
        }
    }

    @Inject(method = "canInsert",at=@At("HEAD"),cancellable = true)
    private void onCanInsert(CallbackInfoReturnable<Boolean> cir) {
        if (inventory instanceof PlayerInventory && index>=inventory.size()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method="doDrawHoveringEffect",at=@At("HEAD"),cancellable = true)
    private void onDoDrawHoveringEffect(CallbackInfoReturnable<Boolean> cir) {
        if (inventory instanceof PlayerInventory && index >= inventory.size()) {
            cir.setReturnValue(false);
        }
    }
}
