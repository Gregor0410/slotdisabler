package com.gregor0410.oneslot;

import me.contaria.speedrunapi.config.api.SpeedrunConfig;
import me.contaria.speedrunapi.config.api.annotations.Config;
import net.minecraft.client.MinecraftClient;

@Config(init = Config.InitPoint.PRELAUNCH)
public class OneslotConfig implements SpeedrunConfig {

    @Config.Numbers.Whole.Bounds(min=1,max=37)
    public int inventorySize;

    {
        Oneslot.config = this;
    }
    @Override
    public String modID() {
        return "oneslot";
    }

    @Override
    public boolean hasConfigScreen(){
        return MinecraftClient.getInstance().world==null;
    }

    @Override
    public void finishSaving() {
        Oneslot.calculateEnabledSlots();
        SpeedrunConfig.super.finishSaving();
    }
}
