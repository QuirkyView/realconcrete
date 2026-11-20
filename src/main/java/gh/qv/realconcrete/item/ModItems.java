package gh.qv.realconcrete.item;

import gh.qv.realconcrete.RealConcrete;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RealConcrete.MOD_ID);

    public static final DeferredItem<Item> BUCKET_OF_LIQUID_CONCRETE = ITEMS.register("liquidconcretebucket",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
