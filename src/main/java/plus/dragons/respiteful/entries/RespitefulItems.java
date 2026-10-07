package plus.dragons.respiteful.entries;

import com.mojang.datafixers.util.Pair;
import com.teamabnormals.blueprint.core.util.TradeUtil.BlueprintTrade;
import com.teamabnormals.neapolitan.common.block.FlavoredCakeBlock;
import com.teamabnormals.neapolitan.common.item.IceCreamItem;
import com.teamabnormals.neapolitan.common.item.MilkshakeItem;
import com.teamabnormals.neapolitan.core.other.tags.NeapolitanItemTags;
import com.teamabnormals.neapolitan.core.registry.NeapolitanItems;
import com.teamabnormals.neapolitan.core.registry.NeapolitanMobEffects;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.util.DataIngredient;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator;
import net.minecraft.Util;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import plus.dragons.respiteful.Respiteful;
import plus.dragons.respiteful.RespitefulConfig;
import plus.dragons.respiteful.RespitefulRegistrate;
import plus.dragons.respiteful.common.item.EffectExtendingDrinkItem;
import plus.dragons.respiteful.common.item.EffectStrengtheningDrinkItem;
import plus.dragons.respiteful.core.mixin.FoodPropertiesAccessor;
import plus.dragons.respiteful.data.RespitefulRecipes;
import com.farmersrespite.core.registry.FREffects;
import com.farmersrespite.core.registry.FRItems;
import com.farmersrespite.core.utility.FRFoods;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.DrinkableItem;
import vectorwing.farmersdelight.common.registry.ModEffects;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static plus.dragons.respiteful.Respiteful.REGISTRATE;

public class RespitefulItems {
    public static final ItemEntry<DrinkableItem> MINT_GREEN_TEA = REGISTRATE.item("mint_green_tea", prop -> new DrinkableItem(prop, true))
        .properties(prop -> prop.food(Foods.MINT_GREEN_TEA).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE))
        .register();

    public static final ItemEntry<DrinkableItem> VANILLA_MILK_TEA = REGISTRATE.item("vanilla_milk_tea", prop -> new DrinkableItem(prop, true))
        .properties(prop -> prop.food(Foods.VANILLA_MILK_TEA).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE))
        .register();

    public static final ItemEntry<DrinkableItem> ADZUKI_MILK_TEA = REGISTRATE.item("adzuki_milk_tea", prop -> new DrinkableItem(prop, true))
        .properties(prop -> prop.food(Foods.ADZUKI_MILK_TEA).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE))
        .register();

    public static final ItemEntry<DrinkableItem> MOCHA_COFFEE = REGISTRATE.item("mocha_coffee", prop -> new DrinkableItem(prop, true))
        .properties(prop -> prop.food(Foods.MOCHA_COFFEE).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE))
        .register();

    public static final ItemEntry<EffectStrengtheningDrinkItem> SNOW_TOP_GREEN_TEA = REGISTRATE.item("snow_top_green_tea",
            prop -> new EffectStrengtheningDrinkItem(MobEffectCategory.BENEFICIAL, prop))
        .properties(prop -> prop.food(Foods.SNOW_TOP_DRINK).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE))
        .recipe((ctx, prov) -> RespitefulRecipes.snowTopDrink(ctx, prov, FRItems.GREEN_TEA::get))
        .transform(tooltip("Strengthen all beneficial effects and reduce their duration"))
        .register();

    public static final ItemEntry<EffectExtendingDrinkItem> SNOW_TOP_YELLOW_TEA = REGISTRATE.item("snow_top_yellow_tea",
            prop -> new EffectExtendingDrinkItem(MobEffectCategory.HARMFUL, prop))
        .properties(prop -> prop.food(Foods.SNOW_TOP_DRINK).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE))
        .recipe((ctx, prov) -> RespitefulRecipes.snowTopDrink(ctx, prov, FRItems.YELLOW_TEA::get))
        .transform(tooltip("Weaken all harmful effects and extend their duration"))
        .register();

    public static final ItemEntry<EffectExtendingDrinkItem> SNOW_TOP_BLACK_TEA = REGISTRATE.item("snow_top_black_tea",
            prop -> new EffectExtendingDrinkItem(MobEffectCategory.BENEFICIAL, prop))
        .properties(prop -> prop.food(Foods.SNOW_TOP_DRINK).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE))
        .recipe((ctx, prov) -> RespitefulRecipes.snowTopDrink(ctx, prov, FRItems.BLACK_TEA::get))
        .transform(tooltip("Extend all beneficial effects' duration and weaken them"))
        .register();

    public static final ItemEntry<EffectStrengtheningDrinkItem> SNOW_TOP_COFFEE = REGISTRATE.item("snow_top_coffee",
            prop -> new EffectStrengtheningDrinkItem(MobEffectCategory.HARMFUL, prop))
        .properties(prop -> prop.food(Foods.SNOW_TOP_DRINK).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE))
        .recipe((ctx, prov) -> RespitefulRecipes.snowTopDrink(ctx, prov, FRItems.COFFEE::get))
        .transform(tooltip("Reduce all harmful effects' duration and strengthen them"))
        .register();

    public static final ItemEntry<ConsumableItem> GREEN_TEA_CAKE_SLICE = cakeSlice(RespitefulBlocks.GREEN_TEA_CAKE,
        Foods.GREEN_TEA_CAKE_SLICE).lang("Slice of Green Tea Cake").register();

    public static final ItemEntry<ConsumableItem> YELLOW_TEA_CAKE_SLICE = cakeSlice(RespitefulBlocks.YELLOW_TEA_CAKE,
        Foods.YELLOW_TEA_CAKE_SLICE).lang("Slice of Yellow Tea Cake").register();

    public static final ItemEntry<ConsumableItem> BLACK_TEA_CAKE_SLICE = cakeSlice(RespitefulBlocks.BLACK_TEA_CAKE,
        Foods.BLACK_TEA_CAKE_SLICE).lang("Slice of Black Tea Cake").register();

    public static final ItemEntry<IceCreamItem> GREEN_TEA_ICE_CREAM = iceCream("green_tea_ice_cream",
        Foods.GREEN_TEA_ICE_CREAM)
        .recipe((ctx, prov) -> RespitefulRecipes.iceCream(ctx, prov, FRItems.GREEN_TEA_LEAVES::get))
        .register();

    public static final ItemEntry<IceCreamItem> YELLOW_TEA_ICE_CREAM = iceCream("yellow_tea_ice_cream",
        Foods.YELLOW_TEA_ICE_CREAM)
        .recipe((ctx, prov) -> RespitefulRecipes.iceCream(ctx, prov, FRItems.YELLOW_TEA_LEAVES::get))
        .register();

    public static final ItemEntry<IceCreamItem> BLACK_TEA_ICE_CREAM = iceCream("black_tea_ice_cream",
        Foods.BLACK_TEA_ICE_CREAM)
        .recipe((ctx, prov) -> RespitefulRecipes.iceCream(ctx, prov, FRItems.BLACK_TEA_LEAVES::get))
        .register();

    public static final ItemEntry<IceCreamItem> COFFEE_ICE_CREAM = iceCream("coffee_ice_cream",
        Foods.COFFEE_ICE_CREAM)
        .recipe((ctx, prov) -> RespitefulRecipes.iceCream(ctx, prov, FRItems.COFFEE_BEANS::get))
        .register();

    public static final ItemEntry<IceCreamItem> RESPITEFUL_ICE_CREAM = iceCream("respiteful_ice_cream",
        Foods.RESPITEFUL_ICE_CREAM)
        .recipe((ctx, prov) -> {
            var greenTea = DataIngredient.items(FRItems.GREEN_TEA_LEAVES.get());
            var yellowTea = DataIngredient.items(FRItems.YELLOW_TEA_LEAVES.get());
            var blackTea = DataIngredient.items(FRItems.BLACK_TEA_LEAVES.get());
            ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ctx.getEntry())
                .requires(Items.BOWL)
                .requires(greenTea.toVanilla())
                .requires(yellowTea.toVanilla())
                .requires(blackTea.toVanilla())
                .requires(RespitefulRecipes.MILK)
                .requires(NeapolitanItems.ICE_CUBES.get())
                .requires(Items.SUGAR)
                .unlockedBy("has_" + prov.safeName(greenTea), greenTea.getCriterion(prov))
                .unlockedBy("has_" + prov.safeName(yellowTea), yellowTea.getCriterion(prov))
                .unlockedBy("has_" + prov.safeName(blackTea), blackTea.getCriterion(prov))
                .save(prov);
        })
        .register();

    public static final ItemEntry<MilkshakeItem> GREEN_TEA_MILKSHAKE = milkshake("green_tea_milkshake",
        Foods.GREEN_TEA_MILKSHAKE, ResourceLocation.fromNamespaceAndPath("neapolitan", "item/mint_milkshake"))
        .recipe((ctx, prov) -> RespitefulRecipes.milkshake(ctx, prov, GREEN_TEA_ICE_CREAM))
        .register();

    public static final ItemEntry<MilkshakeItem> YELLOW_TEA_MILKSHAKE = milkshake("yellow_tea_milkshake",
        Foods.YELLOW_TEA_MILKSHAKE, ResourceLocation.fromNamespaceAndPath("neapolitan", "item/banana_milkshake"))
        .recipe((ctx, prov) -> RespitefulRecipes.milkshake(ctx, prov, YELLOW_TEA_ICE_CREAM))
        .register();

    public static final ItemEntry<MilkshakeItem> BLACK_TEA_MILKSHAKE = milkshake("black_tea_milkshake",
        Foods.BLACK_TEA_MILKSHAKE, ResourceLocation.fromNamespaceAndPath("neapolitan", "item/adzuki_milkshake"))
        .recipe((ctx, prov) -> RespitefulRecipes.milkshake(ctx, prov, BLACK_TEA_ICE_CREAM))
        .register();

    public static final ItemEntry<MilkshakeItem> COFFEE_MILKSHAKE = milkshake("coffee_milkshake",
        Foods.COFFEE_MILKSHAKE, ResourceLocation.fromNamespaceAndPath("neapolitan", "item/chocolate_milkshake"))
        .recipe((ctx, prov) -> RespitefulRecipes.milkshake(ctx, prov, COFFEE_ICE_CREAM))
        .register();

    private static <T extends Item> NonNullUnaryOperator<ItemBuilder<T, RespitefulRegistrate>> tooltip(String tooltip) {
        return builder -> {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(builder.getOwner().getModid(), builder.getName());
            return builder.addMiscData(ProviderType.LANG, prov -> prov.add(Util.makeDescriptionId("tooltip", id), tooltip));
        };
    }

    private static ItemBuilder<ConsumableItem, RespitefulRegistrate> cakeSlice(BlockEntry<? extends FlavoredCakeBlock> cake, FoodProperties food) {
        return REGISTRATE.item(cake.getId().getPath() + "_slice",
                prop -> new ConsumableItem(prop, true))
            .properties(prop -> prop.food(food));
    }

    private static ItemBuilder<IceCreamItem, RespitefulRegistrate> iceCream(String name, FoodProperties food) {
        return REGISTRATE.item(name, IceCreamItem::new)
            .properties(prop -> prop.food(food).stacksTo(1).craftRemainder(Items.BOWL))
            .tag(NeapolitanItemTags.FOODS_ICE_CREAM);
    }

    private static ItemBuilder<MilkshakeItem, RespitefulRegistrate> milkshake(
        String name, FoodProperties food, ResourceLocation texture) {
        return REGISTRATE.item(name, MilkshakeItem::new)
            .properties(prop -> prop.food(food).stacksTo(16).craftRemainder(Items.GLASS_BOTTLE))
            .model((ctx, prov) -> prov.generated(ctx, texture));
    }

    public static void register(IEventBus modBus) {
    }

    public static class Foods {
        public static final FoodProperties MINT_GREEN_TEA = new FoodProperties.Builder().alwaysEdible()
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.VITALITY, 1200), 1F)
            .effect(() -> new MobEffectInstance(NeapolitanMobEffects.BERSERKING, 1200), 1F)
            .build();
        public static final FoodProperties VANILLA_MILK_TEA = new FoodProperties.Builder().alwaysEdible()
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.TENACITY, 1200), 1F)
            .effect(() -> new MobEffectInstance(NeapolitanMobEffects.VANILLA_SCENT, 1200), 1F)
            .build();
        public static final FoodProperties ADZUKI_MILK_TEA = new FoodProperties.Builder().alwaysEdible()
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.MATURITY, 1200), 1F)
            .effect(() -> new MobEffectInstance(NeapolitanMobEffects.HARMONY, 1200), 1F)
            .build();
        public static final FoodProperties MOCHA_COFFEE = new FoodProperties.Builder().alwaysEdible()
            .effect(() -> new MobEffectInstance(NeapolitanMobEffects.SUGAR_RUSH, 3600), 1F)
            .effect(() -> new MobEffectInstance(FREffects.CAFFEINATED, 6000), 1F)
            .build();
        public static final FoodProperties SNOW_TOP_DRINK = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.6F).build();
        public static final FoodProperties GREEN_TEA_MILKSHAKE = new FoodProperties.Builder().alwaysEdible()
            .nutrition(2).saturationModifier(1.5F)
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.VITALITY, 1200), 1F)
            .build();
        public static final FoodProperties YELLOW_TEA_MILKSHAKE = new FoodProperties.Builder().alwaysEdible()
            .nutrition(2).saturationModifier(1.5F)
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.TENACITY, 1200), 1F)
            .build();
        public static final FoodProperties BLACK_TEA_MILKSHAKE = new FoodProperties.Builder().alwaysEdible()
            .nutrition(2).saturationModifier(1.5F)
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.MATURITY, 1200), 1F)
            .build();
        public static final FoodProperties COFFEE_MILKSHAKE = new FoodProperties.Builder().alwaysEdible()
            .nutrition(2).saturationModifier(1.5F)
            .effect(() -> new MobEffectInstance(FREffects.CAFFEINATED, 1200), 1F)
            .build();
        public static final FoodProperties GREEN_TEA_CAKE = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.1F).fast().alwaysEdible()
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.VITALITY, 400), 1F)
            .build();
        public static final FoodProperties GREEN_TEA_CAKE_SLICE = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.1F).fast().alwaysEdible()
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.VITALITY, 400), 1F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 400), 1F)
            .build();
        public static final FoodProperties YELLOW_TEA_CAKE = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.1F).fast().alwaysEdible()
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.TENACITY, 400), 1F)
            .build();
        public static final FoodProperties YELLOW_TEA_CAKE_SLICE = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.1F).fast().alwaysEdible()
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.TENACITY, 400), 1F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 400), 1F)
            .build();
        public static final FoodProperties BLACK_TEA_CAKE = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.1F).fast().alwaysEdible()
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.MATURITY, 400), 1F)
            .build();
        public static final FoodProperties BLACK_TEA_CAKE_SLICE = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.1F).fast().alwaysEdible()
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.MATURITY, 400), 1F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 400), 1F)
            .build();
        public static final FoodProperties GREEN_TEA_ICE_CREAM = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.VITALITY, 600, 1), 1F)
            .build();
        public static final FoodProperties YELLOW_TEA_ICE_CREAM = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.TENACITY, 600, 1), 1F)
            .build();
        public static final FoodProperties BLACK_TEA_ICE_CREAM = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.MATURITY, 600, 1), 1F)
            .build();
        public static final FoodProperties COFFEE_ICE_CREAM = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(FREffects.CAFFEINATED, 1200, 2), 1F)
            .build();
        public static final FoodProperties RESPITEFUL_ICE_CREAM = new FoodProperties.Builder()
            .nutrition(12).saturationModifier(0.3F)
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.VITALITY, 900), 1F)
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.TENACITY, 900), 1F)
            .effect(() -> new MobEffectInstance(RespitefulMobEffects.MATURITY, 900), 1F)
            .build();

        private static final Map<FoodProperties, Pair<
            List<FoodProperties.PossibleEffect>,
            List<FoodProperties.PossibleEffect>
            >> FOOD_EFFECTS_REPLACEMENTS = new HashMap<>();

        private static Map<Item, Supplier<MobEffectInstance>> drinkEffects;

        static {
            addReplacement(FRFoods.GREEN_TEA_COOKIE, effect(RespitefulMobEffects.VITALITY, 100, 0));
            addReplacement(FRFoods.TEA_CURRY,
                effect(ModEffects.NOURISHMENT, 3600, 0),
                effect(RespitefulMobEffects.TENACITY, 600, 0));
            addReplacement(FRFoods.BLACK_COD,
                effect(ModEffects.NOURISHMENT, 3600, 0),
                effect(RespitefulMobEffects.MATURITY, 600, 0));
        }

        private static Map<Item, Supplier<MobEffectInstance>> drinkEffects() {
            if (drinkEffects == null) {
                // The unofficial port applies tea drink effects from item code instead of FoodProperties.
                drinkEffects = new HashMap<>();
                drinkEffects.put(FRItems.GREEN_TEA.get(), () -> new MobEffectInstance(RespitefulMobEffects.VITALITY, 1800));
                drinkEffects.put(FRItems.GREEN_TEA_WITH_MILK.get(), () -> new MobEffectInstance(RespitefulMobEffects.VITALITY, 3600));
                drinkEffects.put(FRItems.GREEN_TEA_WITH_SUGAR.get(), () -> new MobEffectInstance(RespitefulMobEffects.VITALITY, 1200, 1));
                drinkEffects.put(FRItems.YELLOW_TEA.get(), () -> new MobEffectInstance(RespitefulMobEffects.TENACITY, 1800));
                drinkEffects.put(FRItems.YELLOW_TEA_WITH_MILK.get(), () -> new MobEffectInstance(RespitefulMobEffects.TENACITY, 3600));
                drinkEffects.put(FRItems.YELLOW_TEA_WITH_SUGAR.get(), () -> new MobEffectInstance(RespitefulMobEffects.TENACITY, 1200, 1));
                drinkEffects.put(FRItems.BLACK_TEA.get(), () -> new MobEffectInstance(RespitefulMobEffects.MATURITY, 1800));
                drinkEffects.put(FRItems.BLACK_TEA_WITH_MILK.get(), () -> new MobEffectInstance(RespitefulMobEffects.MATURITY, 3600));
                drinkEffects.put(FRItems.BLACK_TEA_WITH_SUGAR.get(), () -> new MobEffectInstance(RespitefulMobEffects.MATURITY, 1200, 1));
            }
            return drinkEffects;
        }

        private static FoodProperties.PossibleEffect effect(net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect, int duration, int amplifier) {
            return new FoodProperties.PossibleEffect(() -> new MobEffectInstance(effect, duration, amplifier), 1F);
        }

        private static void addReplacement(FoodProperties food, FoodProperties.PossibleEffect... effects) {
            FOOD_EFFECTS_REPLACEMENTS.put(food, new Pair<>(
                List.copyOf(((FoodPropertiesAccessor) (Object) food).getEffects()),
                List.of(effects)));
        }

        /**
         * Swaps Farmer's Respite food effects for Respiteful's effects, or restores the originals.
         */
        public static void replaceFoodEffects(boolean replace) {
            FOOD_EFFECTS_REPLACEMENTS.forEach((food, pair) ->
                ((FoodPropertiesAccessor) (Object) food).setEffects(replace ? pair.getSecond() : pair.getFirst()));
        }

        public static void applyDrinkReplacement(ItemStack stack, LivingEntity entity) {
            if (!RespitefulConfig.COMMON.replaceFarmersRespiteFoodEffects.get()) {
                return;
            }
            Supplier<MobEffectInstance> effect = drinkEffects().get(stack.getItem());
            if (effect != null) {
                entity.addEffect(effect.get());
            }
        }

    }

    @EventBusSubscriber(modid = Respiteful.ID)
    public static class ForgeEventHandler {

        @SubscribeEvent
        public static void onFinishDrink(LivingEntityUseItemEvent.Finish event) {
            if (event.getEntity() instanceof LivingEntity living) {
                Foods.applyDrinkReplacement(event.getItem(), living);
            }
        }

        @SubscribeEvent
        public static void onWandererTrades(WandererTradesEvent event) {
            if (Configuration.ENABLE_FARMERS_BUY_FD_CROPS.get()) {
                List<VillagerTrades.ItemListing> trades = event.getGenericTrades();
                trades.add(new BlueprintTrade(RespitefulBlocks.GREEN_TEA_CAKE.get().asItem(), 1, 13, 12, 30));
                trades.add(new BlueprintTrade(RespitefulBlocks.YELLOW_TEA_CAKE.get().asItem(), 1, 13, 12, 30));
                trades.add(new BlueprintTrade(RespitefulBlocks.BLACK_TEA_CAKE.get().asItem(), 1, 13, 12, 30));
            }
        }

    }

}
