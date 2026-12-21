package com.cuddles.liquidmilk.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.cuddles.liquidmilk.MilkFluidBlock;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MilkBucketItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * Right-clicking a block with a milk bucket pours the milk out like a water bucket; right-clicking with nothing in
 * reach, or where the milk can't go, still drinks it. Hooked into use() rather than a right-click event so blocks
 * that take milk buckets (modded basins and tanks, cauldrons) still get them first.
 */
@Mixin(MilkBucketItem.class)
public abstract class MilkBucketItemMixin extends Item {
    private MilkBucketItemMixin(Item.Properties properties) {
        super(properties);
    }

    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void liquidmilk$placeMilk(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
        ItemStack stack = player.getItemInHand(hand);
        if (!stack.is(Items.MILK_BUCKET)) {
            return;
        }
        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.NONE);
        if (hit.getType() == HitResult.Type.BLOCK) {
            InteractionResultHolder<ItemStack> result = MilkFluidBlock.placeFromBucket(level, player, hand, stack, hit);
            if (result.getResult() != InteractionResult.PASS) {
                cir.setReturnValue(result);
            }
        }
    }
}
