package gh.qv.realconcrete.block.custom;

import gh.qv.realconcrete.block.ModBlocks;
import gh.qv.realconcrete.util.ModTags;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Random;

public class LiquidConcreteLiquidBlock extends LiquidBlock {
    private final DyeColor color;

    public LiquidConcreteLiquidBlock(FlowingFluid fluid, Properties properties, DyeColor color) {
        super(fluid, properties);
        this.color = color;
    }

    public DyeColor getColor(){
        return this.color;
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (entity instanceof LivingEntity livingEntity) {
            if (!level.isClientSide){
                if (livingEntity.causeFallDamage(entity.fallDistance, 1f, level.damageSources().fall())){
                    livingEntity.setDeltaMovement(livingEntity.getDeltaMovement().x, -livingEntity.getDeltaMovement().y / 2, livingEntity.getDeltaMovement().z); }
                livingEntity.fallDistance = 0f;
                livingEntity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1, 0, true, false, false));
            }else{
                livingEntity.setDeltaMovement(
                        Math.clamp(livingEntity.getDeltaMovement().x, -0.065, 0.065),
                        Math.clamp(livingEntity.getDeltaMovement().y, -0.095, 0.005),
                        Math.clamp(livingEntity.getDeltaMovement().z, -0.065, 0.65));
            }
        }

        super.entityInside(state, level, pos, entity);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int liquidLevel = state.getValue(LEVEL);
        BlockState[] adjacentBlock = {level.getBlockState(pos.north()),
                level.getBlockState(pos.west()),
                level.getBlockState(pos.south()),
                level.getBlockState(pos.east())};
        BlockState blockBelow = level.getBlockState(pos.below());
        BlockState blockAbove = level.getBlockState(pos.above());

        if (!blockBelow.isAir() && !blockBelow.is(ModTags.Blocks.LIQUID_CONCRETE)) {
            for (int i = 0, j = 0; i < 4; i++) {
                if (adjacentBlock[i].is(ModTags.Blocks.LIQUID_CONCRETE)){
                    if ((adjacentBlock[i].getValue(LEVEL) > liquidLevel && !(liquidLevel == 1 && adjacentBlock[i].getValue(LEVEL) == 8)) || (
                            liquidLevel == 8 && blockAbove.is(ModTags.Blocks.LIQUID_CONCRETE) && adjacentBlock[i].getValue(LEVEL) == 1)){
                        break;
                    }
                } else {
                    j++;
                }
                if (i == 3 || j == 4) {
                    level.setBlockAndUpdate(pos,
                            BuiltInRegistries.BLOCK.get(ResourceLocation.withDefaultNamespace(
                                    color.getName() + "_concrete")).defaultBlockState());
                }
            }
        }

        super.randomTick(state, level, pos, random);
    }

    private void checkWater(Level level, BlockPos pos){
        BlockState[] adjacentBlock = {level.getBlockState(pos.north()),
                level.getBlockState(pos.west()),
                level.getBlockState(pos.south()),
                level.getBlockState(pos.east())};
        BlockState blockBelow = level.getBlockState(pos.below());

        for (BlockState blockState : adjacentBlock){
            if (blockState.getFluidState().is(FluidTags.WATER)){
                level.setBlockAndUpdate(pos, Blocks.SAND.defaultBlockState());
                level.playSound(null, pos, SoundEvents.MUD_FALL, SoundSource.BLOCKS, 1f, 1f);
                break;
            }
            if (blockBelow.getFluidState().is(FluidTags.WATER)){
                level.setBlockAndUpdate(pos.below(), Blocks.SAND.defaultBlockState());
                level.playSound(null, pos, SoundEvents.MUD_FALL, SoundSource.BLOCKS, 1f, 1f);
                break;
            }
        }
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
        checkWater(level, pos);
        super.neighborChanged(state, level, pos, block, fromPos, isMoving);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        checkWater(level, pos);
        super.onPlace(state, level, pos, oldState, isMoving);
    }
}
