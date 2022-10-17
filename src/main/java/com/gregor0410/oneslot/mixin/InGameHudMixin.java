package com.gregor0410.oneslot.mixin;

import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin extends DrawableHelper {
    @Shadow protected abstract void renderHotbarItem(int x, int y, float tickDelta, PlayerEntity player, ItemStack stack, int seed);

    @Shadow protected abstract void renderHotbar(float tickDelta, MatrixStack matrices);

    @ModifyConstant(method = "renderHotbar",constant = @Constant(intValue = 9))
    private int setHotbarSize(int original) {
        return 1;
    }
    @Redirect(method = "renderHotbar", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getOffHandStack()Lnet/minecraft/item/ItemStack;"))
    private ItemStack preventOffhandRender(PlayerEntity instance){
        return ItemStack.EMPTY;
    }
    @Redirect(method = "renderHotbar", at = @At(value = "INVOKE",ordinal = 0, target = "Lnet/minecraft/client/gui/hud/InGameHud;renderHotbarItem(IIFLnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/item/ItemStack;I)V"))
    private void centerSlot(InGameHud instance, int x, int y, float tickDelta, PlayerEntity player, ItemStack stack, int seed){
        this.renderHotbarItem(x+80,y,tickDelta,player,stack,seed);
    }
    @Redirect(method="renderHotbar",at=@At(value="INVOKE",ordinal=1,target="Lnet/minecraft/client/gui/hud/InGameHud;drawTexture(Lnet/minecraft/client/util/math/MatrixStack;IIIIII)V"))
    private void centerSlotSelect(InGameHud instance, MatrixStack matrices, int x, int y, int u, int v, int width, int height){
        this.drawTexture(matrices,x+80,y,u,v,width,height);
    }
}
