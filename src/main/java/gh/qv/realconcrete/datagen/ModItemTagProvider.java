package gh.qv.realconcrete.datagen;

import gh.qv.realconcrete.RealConcrete;
import gh.qv.realconcrete.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, RealConcrete.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
//        tag(ModTags.Items.BW_CONCRETE_POWDER)
//                .add(Items.BLACK_CONCRETE_POWDER)
//                .add(Items.LIGHT_GRAY_CONCRETE_POWDER)
//                .add(Items.GRAY_CONCRETE_POWDER)
//                .add(Items.WHITE_CONCRETE_POWDER);
    }
}