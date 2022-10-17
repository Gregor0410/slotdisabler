package com.gregor0410.oneslot.mixin;

import com.google.common.collect.ImmutableList;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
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
        cir.setReturnValue(index==0);
    }
    @Inject(method = "getHotbarSize",at=@At("HEAD"),cancellable = true)
    private static void onGetHotbarSize(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(1);
    }

    @ModifyConstant(method="<init>",constant=@Constant(intValue=36))
    private int setInventorySize(int original) {
        return 1;
    }
    @ModifyConstant(method="getSwappableHotbarSlot",constant=@Constant(intValue=9))
    private int setHotbarSize(int original) {
        return 1;
    }
    @Inject(method = "scrollInHotbar",at=@At("HEAD"),cancellable = true)
    private void onScrollInHotbar(double scrollAmount, CallbackInfo ci) {
        ci.cancel();
    }
    @ModifyVariable(method="setStack",at=@At("HEAD"),ordinal = 0, argsOnly = true)
    private int setSlotIndex(int original){
        return adjustSlotIndex(original);
    }
    @Inject(method = "setStack",at=@At("HEAD"),cancellable = true)
    private void onSetStack(int slot, ItemStack stack, CallbackInfo ci) {
        if (slot<0) {
            ci.cancel();
        }
    }

    private static int adjustSlotIndex(int original) {
        if (original==0) return 0;
        if (original>35&&original<40) return original-35;
        return -1;
    }

    @ModifyVariable(method="removeStack(I)Lnet/minecraft/item/ItemStack;",at=@At("HEAD"),ordinal = 0, argsOnly = true)
    private int setSlotIndex2(int original){
        return adjustSlotIndex(original);
    }
    @Inject(method = "removeStack(I)Lnet/minecraft/item/ItemStack;",at=@At("HEAD"),cancellable = true)
    private void onRemoveStack(int slot, CallbackInfoReturnable<ItemStack> cir) {
        if (slot<0) {
            cir.setReturnValue(ItemStack.EMPTY);
            cir.cancel();
        }
    }
    @ModifyVariable(method="removeStack(II)Lnet/minecraft/item/ItemStack;",at=@At("HEAD"),ordinal = 0, argsOnly = true)
    private int setSlotIndex3(int original){
        return adjustSlotIndex(original);
    }
    @Inject(method = "removeStack(II)Lnet/minecraft/item/ItemStack;",at=@At("HEAD"),cancellable = true)
    private void onRemoveStack2(int slot, int amount, CallbackInfoReturnable<ItemStack> cir) {
        if (slot<0) {
            cir.setReturnValue(ItemStack.EMPTY);
            cir.cancel();
        }
    }
    @ModifyVariable(method="getStack",at=@At("HEAD"),ordinal = 0, argsOnly = true)
    private int setSlotIndex4(int original){
        return adjustSlotIndex(original);
    }
    @Inject(method = "getStack",at=@At("HEAD"),cancellable = true)
    private void onGetStack(int slot, CallbackInfoReturnable<ItemStack> cir) {
        if (slot<0) {
            cir.setReturnValue(ItemStack.EMPTY);
            cir.cancel();
        }
    }
    @Inject(method="<init>",at=@At("TAIL"))
    private void onInit(CallbackInfo ci) {
        this.combinedInventory = ImmutableList.of(this.main, this.armor);
    }

}
