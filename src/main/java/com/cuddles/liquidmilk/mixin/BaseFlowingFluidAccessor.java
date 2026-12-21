package com.cuddles.liquidmilk.mixin;

import java.util.function.Supplier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

/**
 * Lets {@link com.cuddles.liquidmilk.MilkFluidBlock} give NeoForge's milk fluid a block after NeoForge has already
 * built it without one.
 */
@Mixin(BaseFlowingFluid.class)
public interface BaseFlowingFluidAccessor {
    @Mutable
    @Accessor(value = "block", remap = false)
    void liquidmilk$setBlock(Supplier<? extends LiquidBlock> block);
}
