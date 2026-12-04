package gh.qv.realconcrete.datagen;

import gh.qv.realconcrete.RealConcrete;
import gh.qv.realconcrete.block.ModBlocks;
import gh.qv.realconcrete.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, RealConcrete.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        for (DyeColor color : DyeColor.values()){
            tag(ModTags.Blocks.LIQUID_CONCRETE)
                    .add(ModBlocks.LIQUID_CONCRETE_BLOCK.get(color).get());
            tag(ModTags.Blocks.CONCRETE)
                    .add(BuiltInRegistries.BLOCK.get(ResourceLocation.withDefaultNamespace(
                            color.getName() + "_concrete")));
        }
    }
}
