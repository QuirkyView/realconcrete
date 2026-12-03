package gh.qv.realconcrete.block;

import gh.qv.realconcrete.RealConcrete;
import gh.qv.realconcrete.block.custom.LiquidConcreteLiquidBlock;
import gh.qv.realconcrete.fluid.ModFluids;
import gh.qv.realconcrete.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(RealConcrete.MOD_ID);

//    public static final DeferredBlock<LiquidBlock> LIQUID_CONCRETE_BLOCK = BLOCKS.register("liquid_concrete_block",
//        () -> new LiquidConcreteLiquidBlock(ModFluids.LIQUID_CONCRETE_SOURCE.get(color).get(), BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)));

    public static final Map<DyeColor, DeferredBlock<LiquidBlock>> LIQUID_CONCRETE_BLOCK =
            new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()){
            String name = color.getName();

            DeferredBlock<LiquidBlock> block = BLOCKS.register(
                    name + "_liquid_concrete_block", () -> new
                            LiquidConcreteLiquidBlock(ModFluids.LIQUID_CONCRETE_SOURCE.get(color).get(),
                            BlockBehaviour.Properties.ofFullCopy(Blocks.WATER), color));

            LIQUID_CONCRETE_BLOCK.put(color, block);
        }
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block){
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItems(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItems(String name, DeferredBlock<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}

