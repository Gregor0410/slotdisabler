package com.gregor0410.oneslot.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(HandledScreen.class)
public class HandledScreenMixin {
    @ModifyConstant(method = "handleHotbarKeyPressed", constant = @Constant(intValue = 9))
    private int setHotbarSize(int value) {
        return 1;
    }
    @ModifyConstant(method = "handleHotbarKeyPressed", constant = @Constant(intValue = 40))
    private int preventOffhandSwap(int value) {
        return 0;
    }
}
