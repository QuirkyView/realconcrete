package gh.qv.realconcrete.datagen;

import gh.qv.realconcrete.RealConcrete;
import gh.qv.realconcrete.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, RealConcrete.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for (DyeColor color : DyeColor.values()){
            basicItem(ModItems.BUCKET_OF_LIQUID_CONCRETE.get(color).get());
        }
    }
}
