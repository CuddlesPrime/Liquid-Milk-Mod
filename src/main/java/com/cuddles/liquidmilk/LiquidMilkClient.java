package com.cuddles.liquidmilk;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.common.NeoForgeMod;

/** Draws milk in the world the way water is drawn. */
@EventBusSubscriber(modid = LiquidMilk.MOD_ID, value = Dist.CLIENT)
public final class LiquidMilkClient {
    private LiquidMilkClient() {
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        ItemBlockRenderTypes.setRenderLayer(NeoForgeMod.MILK.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(NeoForgeMod.FLOWING_MILK.get(), RenderType.translucent());
    }
}
