package plus.dragons.respiteful.data;

import com.farmersrespite.core.registry.FRItems;
import com.farmersrespite.data.builder.KettleRecipeBuilder;
import com.teamabnormals.neapolitan.core.registry.NeapolitanItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.NeoForgeMod;
import plus.dragons.respiteful.entries.RespitefulFluids;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

/** Server data for the four Farmer's Respite kettle brews. */
public final class RespitefulKettleRecipes extends RecipeProvider {
    public RespitefulKettleRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        brew(output, Fluids.WATER, RespitefulFluids.MINT_GREEN_TEA.get().getSource(),
            NeapolitanItems.MINT_LEAVES.get(), FRItems.GREEN_TEA_LEAVES.get());
        brew(output, NeoForgeMod.MILK.get(), RespitefulFluids.VANILLA_MILK_TEA.get().getSource(),
            NeapolitanItems.DRIED_VANILLA_PODS.get(), FRItems.YELLOW_TEA_LEAVES.get());
        brew(output, NeoForgeMod.MILK.get(), RespitefulFluids.ADZUKI_MILK_TEA.get().getSource(),
            NeapolitanItems.ROASTED_ADZUKI_BEANS.get(), FRItems.BLACK_TEA_LEAVES.get());
        brew(output, NeoForgeMod.MILK.get(), RespitefulFluids.MOCHA_COFFEE.get().getSource(),
            NeapolitanItems.CHOCOLATE_BAR.get(), FRItems.COFFEE_BEANS.get());
    }

    private void brew(RecipeOutput output, Fluid input, Fluid result, net.minecraft.world.level.ItemLike first, net.minecraft.world.level.ItemLike second) {
        KettleRecipeBuilder.kettleRecipe(input, 1000, result, 1000, 2400, 0.35F)
            .addIngredient(first)
            .addIngredient(second)
            .unlockedBy("has_ingredient", has(first))
            .save(output, brewingId(result));
    }

    private static ResourceLocation brewingId(Fluid fluid) {
        return Objects.requireNonNull(BuiltInRegistries.FLUID.getKey(fluid)).withPrefix("brewing/");
    }
}
