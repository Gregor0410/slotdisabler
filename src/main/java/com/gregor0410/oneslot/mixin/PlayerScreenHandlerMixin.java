package com.gregor0410.oneslot.mixin;

import com.gregor0410.oneslot.mixin.access.SlotAccess;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.CraftingInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.AbstractRecipeScreenHandler;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(PlayerScreenHandler.class)
public abstract class PlayerScreenHandlerMixin extends AbstractRecipeScreenHandler<CraftingInventory> {
    @Shadow @Final private PlayerEntity owner;

    public PlayerScreenHandlerMixin(ScreenHandlerType<?> screenHandlerType, int i) {
        super(screenHandlerType, i);
    }

    @Redirect(method = "<init>",at=@At(value="INVOKE",target="Lnet/minecraft/screen/PlayerScreenHandler;addSlot(Lnet/minecraft/screen/slot/Slot;)Lnet/minecraft/screen/slot/Slot;"))
    private Slot onAddSlot(PlayerScreenHandler instance, Slot slot) {
        if(slot.inventory!=owner.inventory||((SlotAccess)slot).getIndex()==0 || (((SlotAccess) slot).getIndex()>35&&((SlotAccess) slot).getIndex()<40)) {
            return this.addSlot(slot);
        }
        return this.addSlot(new Slot(slot.inventory, ((SlotAccess)slot).getIndex(), slot.x, slot.y){
            @Override
            public boolean canInsert(ItemStack stack) {
                return false;
            }
            @Override
            public ItemStack getStack() {
                return ItemStack.EMPTY;
            }
        });
    }
}
