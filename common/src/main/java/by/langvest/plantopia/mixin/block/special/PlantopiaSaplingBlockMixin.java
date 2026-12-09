package by.langvest.plantopia.mixin.block.special;

import by.langvest.plantopia.tag.PlantopiaBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SaplingBlock.class)
public abstract class PlantopiaSaplingBlockMixin {
    @Inject(
        method = "randomTick(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    public void randomTick(BlockState state, @NotNull ServerLevel level, @NotNull BlockPos pos, RandomSource random, CallbackInfo ci) {
        if (level.getBlockState(pos.below()).is(PlantopiaBlockTags.TREES_CANNOT_GROW_ON)) {
            ci.cancel();
        }
    }

    @Inject(
        method = "isValidBonemealTarget(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    public void isValidBonemealTarget(@NotNull LevelReader level, @NotNull BlockPos pos, BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (level.getBlockState(pos.below()).is(PlantopiaBlockTags.TREES_CANNOT_GROW_ON)) {
            cir.setReturnValue(false);
        }
    }
}
