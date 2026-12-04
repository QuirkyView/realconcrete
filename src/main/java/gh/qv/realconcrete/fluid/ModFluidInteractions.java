package gh.qv.realconcrete.fluid;

import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.fluids.FluidInteractionRegistry;

import static gh.qv.realconcrete.fluid.ModFluidTypes.LIQUID_CONCRETE_FLUID_TYPE;

public class ModFluidInteractions {
    public static void register() {
        for (DyeColor color : DyeColor.values()){
            FluidInteractionRegistry.addInteraction(
                    LIQUID_CONCRETE_FLUID_TYPE.get(color).get(),
                    new FluidInteractionRegistry.InteractionInformation(
                            (level, currentPos, relativePos, fluidState) ->
                                    level.getFluidState(relativePos).is(FluidTags.WATER),
                            Blocks.SAND.defaultBlockState()
                    )
            );

            FluidInteractionRegistry.addInteraction(
                    LIQUID_CONCRETE_FLUID_TYPE.get(color).get(),
                    new FluidInteractionRegistry.InteractionInformation(
                            (level, currentPos, relativePos, fluidState) ->
                                    level.getFluidState(relativePos).is(FluidTags.LAVA),
                            Blocks.GRAVEL.defaultBlockState()
                    )
            );
        }
    }
}
