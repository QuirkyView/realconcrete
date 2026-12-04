package gh.qv.realconcrete;

import gh.qv.realconcrete.block.ModBlocks;
import gh.qv.realconcrete.fluid.ModFluidInteractions;
import gh.qv.realconcrete.fluid.ModFluidTypes;
import gh.qv.realconcrete.fluid.ModFluids;
import gh.qv.realconcrete.item.ModItems;
import gh.qv.realconcrete.item.crafting.ModRecipes;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(RealConcrete.MOD_ID)
public class RealConcrete {
    public static final String MOD_ID = "realconcrete";

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public RealConcrete(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (RealConcrete) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        ModFluids.register(modEventBus);
        ModFluidTypes.register(modEventBus);

        ModRecipes.SERIALIZERS.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(ModFluidInteractions::register);
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS) {
            for (DyeColor color : DyeColor.values()){
                event.accept(ModItems.BUCKET_OF_LIQUID_CONCRETE.get(color));
            }
            //event.accept(ModBlocks.LIQUID_CONCRETE);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }@EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            for (DyeColor color : DyeColor.values()) {
                ItemBlockRenderTypes.setRenderLayer(ModFluids.LIQUID_CONCRETE_SOURCE.get(color).get(), RenderType.translucent());
                ItemBlockRenderTypes.setRenderLayer(ModFluids.LIQUID_CONCRETE_FLOWING.get(color).get(), RenderType.translucent());
            }
        }

        @SubscribeEvent
        public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
            for (DyeColor color : DyeColor.values()){
                event.registerFluidType(
                    (IClientFluidTypeExtensions) ModFluidTypes.LIQUID_CONCRETE_FLUID_TYPE.get(color).get(),
                    ModFluidTypes.LIQUID_CONCRETE_FLUID_TYPE.get(color));
            }
        }
    }
}
