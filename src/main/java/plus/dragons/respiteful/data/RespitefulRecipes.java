package plus.dragons.respiteful.data;

import com.teamabnormals.neapolitan.core.registry.NeapolitanItems;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.DataIngredient;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.common.tag.ModTags;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

public class RespitefulRecipes {
    public static final TagKey<Item> MILK = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "milk"));
    public static final TagKey<Item> EGGS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "eggs"));

    public static void iceCreamBlock(DataGenContext<Block, ? extends Block> ctx, RegistrateRecipeProvider prov,
                                     NonNullSupplier<? extends Item> iceCreamIn) {
        var iceCream = DataIngredient.items(iceCreamIn);
        var snowBlock = DataIngredient.items(Items.SNOW_BLOCK);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ctx.getEntry(), 8)
            .define('#', Items.SNOW_BLOCK)
            .define('i', iceCream.toVanilla())
            .pattern("###").pattern("#i#").pattern("###")
            .unlockedBy("has_snow_block", snowBlock.getCriterion(prov))
            .unlockedBy("has_ice_cream", iceCream.getCriterion(prov))
            .save(prov);
    }

    public static void iceCream(DataGenContext<Item, ? extends Item> ctx, RegistrateRecipeProvider prov,
                                NonNullSupplier<? extends Item> ingredientIn) {
        var ingredient = DataIngredient.items(ingredientIn);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ctx.getEntry())
            .requires(Items.BOWL)
            .requires(ingredient.toVanilla())
            .requires(MILK)
            .requires(NeapolitanItems.ICE_CUBES.get())
            .requires(Items.SUGAR)
            .unlockedBy("has_" + prov.safeName(ingredient), ingredient.getCriterion(prov))
            .save(prov);
    }

    public static void cake(DataGenContext<Item, ? extends Item> ctx, RegistrateRecipeProvider prov,
                            NonNullSupplier<? extends Item> ingredientIn,
                            NonNullSupplier<? extends Item> sliceIn) {
        var ingredient = DataIngredient.items(ingredientIn);
        var slice = DataIngredient.items(sliceIn);
        var cake = DataIngredient.items(ctx);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ctx.getEntry())
            .requires(slice.toVanilla(), 7)
            .unlockedBy("has_" + prov.safeName(slice), slice.getCriterion(prov))
            .save(prov, ctx.getId().withSuffix("_from_slices"));
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, ctx.getEntry())
            .define('m', MILK)
            .define('s', Items.SUGAR)
            .define('t', ingredient.toVanilla())
            .define('e', EGGS)
            .define('w', Items.WHEAT)
            .pattern("msm").pattern("tet").pattern("www")
            .unlockedBy("has_" + prov.safeName(ingredient), ingredient.getCriterion(prov))
            .save(prov);
        CuttingBoardRecipeBuilder.cuttingRecipe(cake.toVanilla(), Ingredient.of(ModTags.Items.KNIVES), sliceIn.get(), 7)
            .save(prov, ResourceLocation.fromNamespaceAndPath(ctx.getId().getNamespace(), "cutting/" + ctx.getName()));
    }

    public static void milkshake(DataGenContext<Item, ? extends Item> ctx, RegistrateRecipeProvider prov,
                                 NonNullSupplier<? extends Item> iceCreamIn) {
        var iceCream = DataIngredient.items(iceCreamIn);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ctx.getEntry(), 3)
            .requires(Items.GLASS_BOTTLE, 3)
            .requires(iceCream.toVanilla())
            .requires(MILK)
            .unlockedBy("has_" + prov.safeName(iceCream), iceCream.getCriterion(prov))
            .save(prov);
    }

    public static void snowTopDrink(DataGenContext<Item, ? extends Item> ctx, RegistrateRecipeProvider prov,
                                    NonNullSupplier<? extends Item> ingredientIn) {
        var ingredient = DataIngredient.items(ingredientIn);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ctx.getEntry(), 2)
            .requires(Items.GLASS_BOTTLE, 2)
            .requires(NeapolitanItems.VANILLA_ICE_CREAM.get())
            .requires(ingredient.toVanilla())
            .requires(MILK)
            .unlockedBy("has_" + prov.safeName(ingredient), ingredient.getCriterion(prov))
            .save(prov);
    }

}
