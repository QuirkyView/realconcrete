package gh.qv.realconcrete.fluid;

import gh.qv.realconcrete.RealConcrete;
import gh.qv.realconcrete.block.ModBlocks;
import gh.qv.realconcrete.fluid.custom.RandomTickFluidFlowing;
import gh.qv.realconcrete.fluid.custom.RandomTickFluidSource;
import gh.qv.realconcrete.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, RealConcrete.MOD_ID);

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> SOURCE_LIQUID_CONCRETE = FLUIDS.register(
            "liquid_concrete_fluid", () -> new RandomTickFluidSource(ModFluids.LIQUID_CONCRETE_FLUID_PROPERTIES));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_LIQUID_CONCRETE = FLUIDS.register(
            "flowing_liquid_concrete", () -> new RandomTickFluidFlowing(ModFluids.LIQUID_CONCRETE_FLUID_PROPERTIES));

    public static final BaseFlowingFluid.Properties LIQUID_CONCRETE_FLUID_PROPERTIES = new BaseFlowingFluid.Properties(
            ModFluidTypes.LIQUID_CONCRETE_FLUID_TYPE, SOURCE_LIQUID_CONCRETE, FLOWING_LIQUID_CONCRETE)
            .slopeFindDistance(1).levelDecreasePerBlock(1).tickRate(10)
            .block(ModBlocks.LIQUID_CONCRETE_BLOCK).bucket(ModItems.BUCKET_OF_LIQUID_CONCRETE);

    public static void register(IEventBus eventBus){
        FLUIDS.register(eventBus);
    }
}
