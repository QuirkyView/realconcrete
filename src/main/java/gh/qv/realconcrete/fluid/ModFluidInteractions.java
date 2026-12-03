package gh.qv.realconcrete.fluid;

import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.fluids.FluidInteractionRegistry;

import static gh.qv.realconcrete.fluid.ModFluidTypes.LIQUID_CONCRETE_FLUID_TYPE;

public class ModFluidInteractions {
    public static void register() {
        FluidInteractionRegistry.addInteraction(
                LIQUID_CONCRETE_FLUID_TYPE.get(DyeColor.LIGHT_GRAY).get(),
                new FluidInteractionRegistry.InteractionInformation(
                        (level, currentPos, relativePos, fluidState) ->
                                fluidState.is(FluidTags.WATER),
                        Blocks.SAND.defaultBlockState()
                )
        );

        FluidInteractionRegistry.addInteraction(
                LIQUID_CONCRETE_FLUID_TYPE.get(DyeColor.LIGHT_GRAY).get(),
                new FluidInteractionRegistry.InteractionInformation(
                        (level, currentPos, relativePos, fluidState) ->
                                fluidState.is(FluidTags.LAVA),
                        Blocks.GRAVEL.defaultBlockState()
                )
        );
    }
}
