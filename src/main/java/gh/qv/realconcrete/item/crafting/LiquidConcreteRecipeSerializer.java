package gh.qv.realconcrete.item.crafting;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class LiquidConcreteRecipeSerializer implements RecipeSerializer<LiquidConcreteRecipe> {
    @Override
    public MapCodec<LiquidConcreteRecipe> codec() {
        return RecipeSerializer.SHAPELESS_RECIPE.codec()
                .xmap(vanilla -> new LiquidConcreteRecipe(vanilla),r -> r);
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, LiquidConcreteRecipe> streamCodec() {
        return RecipeSerializer.SHAPELESS_RECIPE.streamCodec()
                .map(vanilla -> new LiquidConcreteRecipe(vanilla),r -> r);
    }
}
