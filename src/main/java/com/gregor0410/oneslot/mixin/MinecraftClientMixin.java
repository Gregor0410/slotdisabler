package com.gregor0410.oneslot.mixin;

import com.gregor0410.oneslot.Oneslot;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.network.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {

    @Redirect(method="handleInputEvents",at=@At(value="FIELD",target="Lnet/minecraft/entity/player/PlayerInventory;selectedSlot:I"))
    private void setSelectedSlot(PlayerInventory instance, int value){
        if(value<Oneslot.hotbarSize){
            instance.selectedSlot=value;
        }
    }

    @Redirect(method="handleInputEvents",at=@At(value="INVOKE",target="Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/Packet;)V"))
    private void stopOffhandSwapping(ClientPlayNetworkHandler instance, Packet<?> packet) {
        if(Oneslot.offhandEnabled){
            instance.sendPacket(packet);
        }
    }
}
