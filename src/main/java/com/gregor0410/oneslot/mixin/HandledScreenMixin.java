package com.gregor0410.oneslot.mixin;

import com.gregor0410.oneslot.Oneslot;
import com.gregor0410.oneslot.mixin.access.SlotAccess;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public class HandledScreenMixin<T extends ScreenHandler> extends Screen {
    @Shadow
    @Final
    protected T handler;

    protected HandledScreenMixin(Text title) {
        super(title);
    }

    @ModifyConstant(method = "handleHotbarKeyPressed", constant = @Constant(intValue = 9))
    private int setHotbarSize(int value) {
        return Oneslot.hotbarSize;
    }

    @ModifyConstant(method = "method_30107", constant = @Constant(intValue = 9))
    private int setHotbarSize2(int value) {
        return Oneslot.hotbarSize;
    }

    @ModifyConstant(method = "handleHotbarKeyPressed", constant = @Constant(intValue = 40))
    private int preventOffhandSwap(int value) {
        return Oneslot.offhandEnabled ? Oneslot.config.inventorySize + 3: 0;
    }

    @Inject(method = "render",at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;popMatrix()V"))
    private void coverDisabledSlots(MatrixStack matrices, int mouseX, int mouseY, float delta, CallbackInfo ci){
        for(Slot slot: this.handler.slots){
            if(slot.inventory instanceof PlayerInventory && ((SlotAccess)slot).getIndex()>=slot.inventory.size()){
                fill(matrices, slot.x-1, slot.y-1, slot.x + 17, slot.y + 17, 0xffc6c6c6);
            }
        }
    }

}
