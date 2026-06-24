package com.gregor0410.oneslot;

import net.fabricmc.api.ModInitializer;

public class Oneslot implements ModInitializer {
    public static Boolean offhandEnabled = true;
    public static OneslotConfig config;
    public static int hotbarSize;
    @Override
    public void onInitialize() {
        calculateEnabledSlots();
    }

    public static void calculateEnabledSlots() {
        offhandEnabled = config.inventorySize > 1;
        hotbarSize = config.inventorySize > 1 ? Math.min(config.inventorySize-1, 9) : 1;
    }
}
