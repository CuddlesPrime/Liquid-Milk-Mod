package com.cuddles.liquidmilk;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

/**
 * Makes NeoForge's milk fluid (the one modded pipes, pumps and tanks carry) placeable in the world. NeoForge
 * registers it without a block, so it can't exist outside a tank and open-ended pipes refuse to pour it out. This
 * gives it one, and lets a milk bucket place it like a water bucket.
 */
@Mod(LiquidMilk.MOD_ID)
public class LiquidMilk {
    // Must match mod_id in gradle.properties
    public static final String MOD_ID = "liquidmilk";

    public LiquidMilk(IEventBus modEventBus, ModContainer modContainer) {
        MilkFluidBlock.register(modEventBus);
    }
}
