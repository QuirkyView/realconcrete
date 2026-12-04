package gh.qv.realconcrete.item.crafting;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;

public class LiquidConcreteRecipe extends ShapelessRecipe {
    public LiquidConcreteRecipe(ShapelessRecipe vanilla){
        super(vanilla.getGroup(), vanilla.category(), vanilla.getResultItem(null), vanilla.getIngredients());
    }

    public LiquidConcreteRecipe(String group, CraftingBookCategory category, ItemStack result, NonNullList<Ingredient> ingredients) {
        super(group, category, result, ingredients);
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remaining = super.getRemainingItems(input);
        for (int i = 0; i < input.size(); i++){
            if (input.getItem(i).is(Items.WATER_BUCKET)){
                remaining.set(i, ItemStack.EMPTY);
            }
        }
        return remaining;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.LIQUID_CONCRETE_MIXING.get();
    }
}
