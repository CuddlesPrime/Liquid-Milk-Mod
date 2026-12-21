package com.cuddles.liquidmilk;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(LiquidMilk.MOD_ID)
public class LiquidMilk {
    public static final String MOD_ID = "liquidmilk";

    public LiquidMilk(IEventBus modEventBus, ModContainer modContainer) {
        MilkFluidBlock.register(modEventBus);
    }
}
