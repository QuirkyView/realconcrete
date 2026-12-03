package gh.qv.realconcrete.fluid;

import gh.qv.realconcrete.RealConcrete;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.DyeColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.joml.Vector2f;
import org.joml.Vector3f;

import java.util.EnumMap;
import java.util.Map;

public class ModFluidTypes {
    public static final ResourceLocation TEXTURE_RL(String color){
        return ResourceLocation.fromNamespaceAndPath(RealConcrete.MOD_ID,"block/" + color + "_liquid_concrete");
    }
    public static final ResourceLocation OVERLAY_RL = ResourceLocation.withDefaultNamespace("block/water_overlay");

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, RealConcrete.MOD_ID);

//    public static final DeferredHolder<FluidType, FluidType> LIQUID_CONCRETE_FLUID_TYPE = register("light_gray_liquid_concrete_fluid",
//            FluidType.Properties.create().canSwim(false).canDrown(true).canPushEntity(false).canExtinguish(true).pathType(null).fallDistanceModifier(1)
//                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.MUD_PLACE)
//                    .sound(SoundActions.BUCKET_FILL, SoundEvents.MUD_BREAK),
//            new Vector3f(0.67f, 0.67f, 0.67f), TEXTURE_RL("light_gray"));

    public static final Map<DyeColor, DeferredHolder<FluidType, FluidType>> LIQUID_CONCRETE_FLUID_TYPE =
            new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()){
            String name = color.getName();

            DeferredHolder<FluidType, FluidType> fluidtype = register(
                    name + "_liquid_concrete_fluid", FluidType.Properties.create().canSwim(false).canDrown(true)
                            .canPushEntity(false).canExtinguish(true).pathType(null).fallDistanceModifier(1)
                            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.MUD_PLACE)
                            .sound(SoundActions.BUCKET_FILL, SoundEvents.MUD_BREAK),
                    new Vector3f(), TEXTURE_RL(name));

            LIQUID_CONCRETE_FLUID_TYPE.put(color, fluidtype);
        }
    }

    private static DeferredHolder<FluidType, FluidType> register(String name, FluidType.Properties properties, Vector3f fogColor, ResourceLocation resourceLocation) {
        return FLUID_TYPES.register(name, () -> new BaseFluidType(resourceLocation, resourceLocation, OVERLAY_RL,
                0xFFFFFFFF, fogColor, new Vector2f(0f, 0f), resourceLocation, properties));
    }

    public static void register(IEventBus eventBus){
        FLUID_TYPES.register(eventBus);
    }
}
