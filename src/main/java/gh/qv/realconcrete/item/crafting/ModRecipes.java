package gh.qv.realconcrete.item.crafting;

import gh.qv.realconcrete.RealConcrete;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, RealConcrete.MOD_ID);

    public static final Supplier<RecipeSerializer<LiquidConcreteRecipe>> LIQUID_CONCRETE_MIXING =
            SERIALIZERS.register("liquid_concrete_mixing", LiquidConcreteRecipeSerializer::new);
}
