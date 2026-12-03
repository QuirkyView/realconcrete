package gh.qv.realconcrete.item;

import gh.qv.realconcrete.RealConcrete;
import gh.qv.realconcrete.fluid.ModFluids;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RealConcrete.MOD_ID);

//    public static final DeferredItem<Item> BUCKET_OF_LIQUID_CONCRETE = ITEMS.register("liquidconcretebucket",
//            () -> new Item(new Item.Properties()));

//    public static final DeferredItem<Item> BUCKET_OF_LIQUID_CONCRETE = ITEMS.register("liquidconcretebucket",
//            () -> new BucketItem(ModFluids.LIQUID_CONCRETE_SOURCE.get(color).get(),
//                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    public static final Map<DyeColor, DeferredItem<Item>> BUCKET_OF_LIQUID_CONCRETE =
            new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()){
            String name = color.getName();

            DeferredItem<Item> bucketitem = ITEMS.register(name + "_liquid_concrete_bucket",
                    () -> new BucketItem(ModFluids.LIQUID_CONCRETE_SOURCE.get(color).get(),
                            new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

            BUCKET_OF_LIQUID_CONCRETE.put(color, bucketitem);
        }
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
