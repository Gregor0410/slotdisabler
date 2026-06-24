package com.gregor0410.oneslot.mixin;

import com.gregor0410.oneslot.Oneslot;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin extends DrawableHelper {

    @Shadow protected abstract void renderHotbarItem(int i, int j, float f, PlayerEntity playerEntity, ItemStack itemStack);

    @Shadow
    private int scaledHeight;

    @Shadow
    private int scaledWidth;

    @Shadow
    protected abstract PlayerEntity getCameraPlayer();

    @ModifyConstant(method = "renderHotbar",constant = @Constant(intValue = 9))
    private int setHotbarSize(int original) {
        return Oneslot.hotbarSize;
    }

    @Redirect(method = "renderHotbar",at= @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/InGameHud;drawTexture(Lnet/minecraft/client/util/math/MatrixStack;IIIIII)V",ordinal = 0))
    private void trimHotbar(InGameHud instance, MatrixStack matrixStack, int x, int y, int u, int v, int width, int height){
        width = 2 + Oneslot.hotbarSize * 20;
        this.drawTexture(matrixStack, this.scaledWidth/2 - width/2,y,u,v,width-1,height);
        this.drawTexture(matrixStack, this.scaledWidth/2 + width/2 -1,y,u,v,1,height);
    }

    @Redirect(method = "renderHotbar", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getOffHandStack()Lnet/minecraft/item/ItemStack;"))
    private ItemStack setOffhandRender(PlayerEntity instance){
        return Oneslot.offhandEnabled ? instance.getOffHandStack() : ItemStack.EMPTY;
    }
    @Redirect(method = "renderHotbar", at = @At(value = "INVOKE",ordinal = 0, target = "Lnet/minecraft/client/gui/hud/InGameHud;renderHotbarItem(IIFLnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/item/ItemStack;)V"))
    private void centerSlot(InGameHud instance, int i, int j, float f, PlayerEntity playerEntity, ItemStack itemStack){
        int offset = (9-Oneslot.hotbarSize)*10;
        this.renderHotbarItem(i+offset,j,f,playerEntity,itemStack);
    }
    @Redirect(method="renderHotbar",at=@At(value="INVOKE",ordinal=1,target="Lnet/minecraft/client/gui/hud/InGameHud;drawTexture(Lnet/minecraft/client/util/math/MatrixStack;IIIIII)V"))
    private void centerSlotSelect(InGameHud instance, MatrixStack matrices, int x, int y, int u, int v, int width, int height){
        int offset = (9-Oneslot.hotbarSize)*10;
        this.drawTexture(matrices,x+offset,y,u,v,width,height);
    }
}
