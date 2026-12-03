package gh.qv.realconcrete.fluid;

import gh.qv.realconcrete.RealConcrete;
import gh.qv.realconcrete.block.ModBlocks;
import gh.qv.realconcrete.fluid.custom.RandomTickFluidFlowing;
import gh.qv.realconcrete.fluid.custom.RandomTickFluidSource;
import gh.qv.realconcrete.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, RealConcrete.MOD_ID);

//    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> SOURCE_LIGHT_GRAY_LIQUID_CONCRETE = FLUIDS.register(
//            "liquid_concrete_fluid", () -> new RandomTickFluidSource(ModFluids.LIQUID_CONCRETE_FLUID_PROPERTIES));
//    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_LIGHT_GRAY_LIQUID_CONCRETE = FLUIDS.register(
//            "flowing_liquid_concrete", () -> new RandomTickFluidFlowing(ModFluids.LIQUID_CONCRETE_FLUID_PROPERTIES));

//    public static final BaseFlowingFluid.Properties LIQUID_CONCRETE_FLUID_PROPERTIES = new BaseFlowingFluid.Properties(
//            ModFluidTypes.LIGHT_GRAY_LIQUID_CONCRETE_FLUID_TYPE, SOURCE_LIGHT_GRAY_LIQUID_CONCRETE, FLOWING_LIGHT_GRAY_LIQUID_CONCRETE)
//            .slopeFindDistance(1).levelDecreasePerBlock(1).tickRate(10)
//            .block(ModBlocks.LIGHT_GRAY_LIQUID_CONCRETE_BLOCK).bucket(ModItems.BUCKET_OF_LIQUID_CONCRETE);

    public static final Map<DyeColor, DeferredHolder<Fluid, BaseFlowingFluid.Source>> LIQUID_CONCRETE_SOURCE =
            new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, DeferredHolder<Fluid, BaseFlowingFluid.Flowing>> LIQUID_CONCRETE_FLOWING =
            new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, BaseFlowingFluid.Properties> LIQUID_CONCRETE_PROPERTIES =
            new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()){
            String name = color.getName();

            DeferredHolder<Fluid, BaseFlowingFluid.Source> source = FLUIDS.register(
                    "source_" + name + "_liquid_concrete", () -> new
                            RandomTickFluidSource(ModFluids.LIQUID_CONCRETE_PROPERTIES.get(color)));
            DeferredHolder<Fluid, BaseFlowingFluid.Flowing> flowing = FLUIDS.register(
                    "flowing_" + name + "_liquid_concrete", () -> new
                            RandomTickFluidFlowing(ModFluids.LIQUID_CONCRETE_PROPERTIES.get(color)));

            BaseFlowingFluid.Properties properties = new BaseFlowingFluid.Properties(
                    () -> ModFluidTypes.LIQUID_CONCRETE_FLUID_TYPE.get(color).get(),
                    () -> source.get(), () -> flowing.get())
                    .slopeFindDistance(1).levelDecreasePerBlock(1).tickRate(10)
                    .block(() -> ModBlocks.LIQUID_CONCRETE_BLOCK.get(color).get())
                    .bucket(() -> ModItems.BUCKET_OF_LIQUID_CONCRETE.get(color).get());

            LIQUID_CONCRETE_SOURCE.put(color, source);
            LIQUID_CONCRETE_FLOWING.put(color, flowing);
            LIQUID_CONCRETE_PROPERTIES.put(color, properties);
        }
    }

    public static void register(IEventBus eventBus){
        FLUIDS.register(eventBus);
    }
}
