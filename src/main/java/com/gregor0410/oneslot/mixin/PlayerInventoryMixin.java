package com.gregor0410.oneslot.mixin;

import com.google.common.collect.ImmutableList;
import com.gregor0410.oneslot.Oneslot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(PlayerInventory.class)
public class PlayerInventoryMixin {
    @Mutable
    @Shadow @Final public DefaultedList<ItemStack> offHand;

    @Shadow @Final public DefaultedList<ItemStack> main;

    @Mutable
    @Shadow @Final private List<DefaultedList<ItemStack>> combinedInventory;

    @Shadow @Final public DefaultedList<ItemStack> armor;

    @Inject(method = "isValidHotbarIndex",at=@At("HEAD"),cancellable = true)
    private static void onIsValidHotbarIndex(int index, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(index<Oneslot.hotbarSize);
    }
    @Inject(method = "getHotbarSize",at=@At("HEAD"),cancellable = true)
    private static void onGetHotbarSize(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(Oneslot.hotbarSize);
    }

    @ModifyConstant(method="<init>",constant=@Constant(intValue=36))
    private int setInventorySize(int original) {
        return Math.max(Oneslot.config.inventorySize-1,1);
    }

    @ModifyConstant(method="getSwappableHotbarSlot",constant=@Constant(intValue=9))
    private int setHotbarSize(int original) {
        return Oneslot.hotbarSize;
    }
    @ModifyConstant(method="getOccupiedSlotWithRoomForStack",constant=@Constant(intValue=40))
    private int adjustOffhandIndex(int original) {
        return this.main.size() + this.armor.size();
    }

    @ModifyConstant(method="scrollInHotbar",constant=@Constant(intValue=9))
    private int setHotbarSize2(int original) {
        return Oneslot.hotbarSize;
    }

    @Inject(method="size",at=@At("HEAD"),cancellable = true)
    private void setSize(CallbackInfoReturnable<Integer> cir){
        cir.setReturnValue(this.main.size()+this.armor.size()+ (Oneslot.offhandEnabled ? 1 : 0));
    }

    @Inject(method="<init>",at=@At("TAIL"))
    private void onInit(CallbackInfo ci) {
        if(!Oneslot.offhandEnabled) {
            this.combinedInventory = ImmutableList.of(this.main, this.armor);
        }
    }
}
