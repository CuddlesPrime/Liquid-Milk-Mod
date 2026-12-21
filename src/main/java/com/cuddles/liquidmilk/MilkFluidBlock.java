package com.cuddles.liquidmilk;

import java.util.function.Supplier;

import com.cuddles.liquidmilk.mixin.BaseFlowingFluidAccessor;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * The block that milk is in the world. Swimming in it does nothing: drinking milk is still the only way to clear
 * effects.
 */
public final class MilkFluidBlock {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(LiquidMilk.MOD_ID);

    public static final DeferredBlock<LiquidBlock> MILK_BLOCK = BLOCKS.register("milk", MilkFluidBlock::createBlock);

    private MilkFluidBlock() {
    }

    static void register(IEventBus modEventBus) {
        NeoForgeMod.enableMilkFluid();
        BLOCKS.register(modEventBus);
    }

    // fluids register before blocks, so NeoForge's milk already exists here
    private static LiquidBlock createBlock() {
        FlowingFluid milk = (FlowingFluid) NeoForgeMod.MILK.get();
        LiquidBlock block = new LiquidBlock(milk, BlockBehaviour.Properties.of()
                .mapColor(MapColor.SNOW)
                .replaceable()
                .noCollission()
                .strength(100.0F)
                .pushReaction(PushReaction.DESTROY)
                .noLootTable()
                .liquid()
                .sound(SoundType.EMPTY));

        // link both milk fluids back to the block, which is what lets them be placed and flow
        Supplier<LiquidBlock> self = () -> block;
        ((BaseFlowingFluidAccessor) milk).liquidmilk$setBlock(self);
        ((BaseFlowingFluidAccessor) NeoForgeMod.FLOWING_MILK.get()).liquidmilk$setBlock(self);
        return block;
    }

    /**
     * Pours a milk bucket out against the clicked block face, the same way a water bucket does. Returns a pass result
     * when the milk has nowhere to go, so the bucket is drunk instead.
     */
    public static InteractionResultHolder<ItemStack> placeFromBucket(Level level, Player player, InteractionHand hand, ItemStack stack, BlockHitResult hit) {
        BlockPos clicked = hit.getBlockPos();
        Direction face = hit.getDirection();
        BlockPos pos = clicked.relative(face);
        if (!level.mayInteract(player, clicked) || !player.mayUseItemAt(pos, face, stack)) {
            return InteractionResultHolder.fail(stack);
        }

        FluidStack milk = new FluidStack(NeoForgeMod.MILK.get(), FluidType.BUCKET_VOLUME);
        FluidTank bucket = new FluidTank(FluidType.BUCKET_VOLUME);
        bucket.setFluid(milk.copy());
        if (!FluidUtil.tryPlaceFluid(player, level, hand, pos, bucket, milk)) {
            // nowhere to put it (like a solid block in the way): the bucket is drunk instead
            return InteractionResultHolder.pass(stack);
        }

        level.gameEvent(player, GameEvent.FLUID_PLACE, pos);
        if (player instanceof ServerPlayer serverPlayer) {
            CriteriaTriggers.PLACED_BLOCK.trigger(serverPlayer, pos, stack);
        }
        player.awardStat(Stats.ITEM_USED.get(Items.MILK_BUCKET));
        ItemStack result = ItemUtils.createFilledResult(stack, player, BucketItem.getEmptySuccessItem(stack, player));
        return InteractionResultHolder.sidedSuccess(result, level.isClientSide());
    }
}
