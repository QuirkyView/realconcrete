package gh.qv.realconcrete.datagen;

import gh.qv.realconcrete.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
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
        for (DyeColor color : DyeColor.values()){
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.BUCKET_OF_LIQUID_CONCRETE.get(color).get())
                    .requires(BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(color.getName() + "_concrete_powder")))
                    .requires(Items.WATER_BUCKET)
                    .requires(Items.CLAY_BALL, 2)
                    .group("liquid_concrete")
                    .unlockedBy("has_concrete_powder", has(Tags.Items.CONCRETE_POWDERS)).save(recipeOutput);
        }
    }
}
