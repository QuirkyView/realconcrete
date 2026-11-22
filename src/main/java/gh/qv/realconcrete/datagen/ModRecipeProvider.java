package gh.qv.realconcrete.datagen;

import gh.qv.realconcrete.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.BUCKET_OF_LIQUID_CONCRETE.get())
                .requires(Tags.Items.CONCRETE_POWDERS)
                .requires(Items.WATER_BUCKET)
                .requires(Items.CLAY_BALL, 2)
                .unlockedBy("has_concrete_powder", has(Tags.Items.CONCRETE_POWDERS)).save(recipeOutput);
    }
}
