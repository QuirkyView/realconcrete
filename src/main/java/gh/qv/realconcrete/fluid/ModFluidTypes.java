package gh.qv.realconcrete.fluid;

import gh.qv.realconcrete.RealConcrete;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class ModFluidTypes {
    public static final ResourceLocation STILL_RL = ResourceLocation.withDefaultNamespace("block/light_gray_concrete_powder");
    public static final ResourceLocation FLOWING_RL = ResourceLocation.withDefaultNamespace("block/light_gray_concrete_powder");
    public static final ResourceLocation OVERLAY_RL = ResourceLocation.withDefaultNamespace("block/water_overlay");
    public static final ResourceLocation OCCLUSION_RL = ResourceLocation.withDefaultNamespace("textures/block/light_gray_concrete_powder.png");

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, RealConcrete.MOD_ID);

    public static final DeferredHolder<FluidType, FluidType> LIQUID_CONCRETE_FLUID_TYPE = register("liquid_concrete_fluid",
            FluidType.Properties.create().canSwim(false).canDrown(true).canPushEntity(false).canExtinguish(true).pathType(null).fallDistanceModifier(1)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.MUD_PLACE)
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.MUD_BREAK),
            0xFFFFFFFF, new Vector3f(0.67f, 0.67f, 0.67f), new Vector2f(0f, 0f));

    private static DeferredHolder<FluidType, FluidType> register(String name, FluidType.Properties properties, int tintColor, Vector3f fogColor, Vector2f fogDepth) {
        return FLUID_TYPES.register(name, () -> new BaseFluidType(STILL_RL, FLOWING_RL, OVERLAY_RL,
                tintColor, fogColor, fogDepth, OCCLUSION_RL, properties));
    }

    public static void register(IEventBus eventBus){
        FLUID_TYPES.register(eventBus);
    }
}
