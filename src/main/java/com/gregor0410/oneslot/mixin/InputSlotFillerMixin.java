package com.gregor0410.oneslot.mixin;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.InputSlotFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InputSlotFiller.class)
public class InputSlotFillerMixin {
    @Shadow protected PlayerInventory inventory;
    @Redirect(method="returnSlot",at=@At(value="INVOKE",target = "Lnet/minecraft/entity/player/PlayerInventory;insertStack(ILnet/minecraft/item/ItemStack;)Z"))
    private boolean dropWhenNoRoom(PlayerInventory instance, int slot, ItemStack stack){
        if(!instance.insertStack(slot, stack)){
            instance.offerOrDrop(this.inventory.player.world,stack);
            return false;
        }
        return true;
    }
}
