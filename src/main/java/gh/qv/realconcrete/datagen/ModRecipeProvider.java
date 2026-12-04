package gh.qv.realconcrete.datagen;

import gh.qv.realconcrete.RealConcrete;
import gh.qv.realconcrete.item.ModItems;
import gh.qv.realconcrete.item.crafting.LiquidConcreteRecipe;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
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
//            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.BUCKET_OF_LIQUID_CONCRETE.get(color).get())
//                    .requires(BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(color.getName() + "_concrete_powder")))
//                    .requires(Items.WATER_BUCKET)
//                    .requires(Items.CLAY_BALL, 2)
//                    .group("liquid_concrete")
//                    .unlockedBy("has_concrete_powder", has(Tags.Items.CONCRETE_POWDERS)).save(recipeOutput);

            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(RealConcrete.MOD_ID, color.getName() + "_liquid_concrete_bucket");
            ItemStack result = new ItemStack(ModItems.BUCKET_OF_LIQUID_CONCRETE.get(color).get());
            NonNullList<Ingredient> ingredients = NonNullList.of(Ingredient.EMPTY,
                    Ingredient.of(BuiltInRegistries.ITEM.get(
                            ResourceLocation.withDefaultNamespace(color.getName() + "_concrete_powder"))),
                    Ingredient.of(Items.WATER_BUCKET),
                    Ingredient.of(Items.CLAY_BALL),
                    Ingredient.of(Items.CLAY_BALL));

            LiquidConcreteRecipe recipe = new LiquidConcreteRecipe(
                    "liquid_concrete", CraftingBookCategory.BUILDING, result, ingredients);

            Advancement.Builder advancement = recipeOutput.advancement()
                    .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                    .addCriterion("has_concrete_powder", has(Tags.Items.CONCRETE_POWDERS))
                    .rewards(AdvancementRewards.Builder.recipe(id))
                    .requirements(AdvancementRequirements.Strategy.OR);

            recipeOutput.accept(id, recipe, advancement.build(
                    id.withPrefix("recipe/" + RecipeCategory.BUILDING_BLOCKS.getFolderName() + "/")));
        }
    }
}
