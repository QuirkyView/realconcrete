package gh.qv.realconcrete.item;

import gh.qv.realconcrete.RealConcrete;
import gh.qv.realconcrete.fluid.ModFluids;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RealConcrete.MOD_ID);

//    public static final DeferredItem<Item> BUCKET_OF_LIQUID_CONCRETE = ITEMS.register("liquidconcretebucket",
//            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> BUCKET_OF_LIQUID_CONCRETE = ITEMS.register("liquidconcretebucket",
            () -> new BucketItem(ModFluids.SOURCE_LIQUID_CONCRETE.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
