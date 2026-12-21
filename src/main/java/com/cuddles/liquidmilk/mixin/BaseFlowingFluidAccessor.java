package com.cuddles.liquidmilk.mixin;

import java.util.function.Supplier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

/**
 * Mixin to give NeoForge's milk a block
 */
@Mixin(BaseFlowingFluid.class)
public interface BaseFlowingFluidAccessor {
    @Mutable
    @Accessor(value = "block", remap = false)
    void liquidmilk$setBlock(Supplier<? extends LiquidBlock> block);
}
