package gh.qv.realconcrete.block.custom;

import gh.qv.realconcrete.block.ModBlocks;
import gh.qv.realconcrete.util.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;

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
                livingEntity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1, 1, true, false, false));
            }else{
                livingEntity.setDeltaMovement(
                        Math.clamp(livingEntity.getDeltaMovement().x, -0.05, 0.05),
                        Math.clamp(livingEntity.getDeltaMovement().y, -0.08, 0),
                        Math.clamp(livingEntity.getDeltaMovement().z, -0.05, 0.5));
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

        if (/*!blockBelow.canBeReplaced() && */!(blockBelow.is(ModTags.Blocks.LIQUID_CONCRETE))) {
            for (int i = 0; i < 4; i++) {
                if (/*adjacentBlock[i].canBeReplaced() ||*/
                        (adjacentBlock[i].is(ModTags.Blocks.LIQUID_CONCRETE) &&
                                adjacentBlock[i].getValue(LEVEL) > liquidLevel)) {
                    break;
                }
                if (i == 3){
                    level.setBlockAndUpdate(pos,
                            BuiltInRegistries.BLOCK.get(ResourceLocation.withDefaultNamespace(
                                    color.getName() + "_concrete")).defaultBlockState());
                }
            }
        }

        super.randomTick(state, level, pos, random);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        BlockState[] adjacentBlock = {level.getBlockState(pos.north()),
                level.getBlockState(pos.west()),
                level.getBlockState(pos.south()),
                level.getBlockState(pos.east())};
        BlockState blockBelow = level.getBlockState(pos.below());

        if (state.getFluidState().isSource() && !(blockBelow.is(ModTags.Blocks.LIQUID_CONCRETE))) {
            for (int i = 0; i < 4; i++) {
                if (adjacentBlock[i].canBeReplaced() ||
                        (adjacentBlock[i].is(ModTags.Blocks.LIQUID_CONCRETE) &&
                                !adjacentBlock[i].getFluidState().isSource())) {
                    break;
                }
                if (i == 3) {
                    level.setBlockAndUpdate(pos,
                            BuiltInRegistries.BLOCK.get(ResourceLocation.withDefaultNamespace(
                                    color.getName() + "_concrete")).defaultBlockState());
                }
            }

            super.tick(state, level, pos, random);
        }
    }
}
