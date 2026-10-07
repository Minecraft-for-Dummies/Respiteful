package plus.dragons.respiteful.entries;

import com.farmersrespite.core.FarmersRespite;
import com.farmersrespite.core.registry.FRItems;
import com.teamabnormals.neapolitan.core.registry.NeapolitanBlocks;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import plus.dragons.respiteful.Respiteful;

import java.util.function.Supplier;

@EventBusSubscriber(bus = Bus.MOD, modid = Respiteful.ID)
public class RespitefulCreativeModeTab {
    @SafeVarargs
    private static void addBefore(BuildCreativeModeTabContentsEvent event, Supplier<? extends ItemLike> target, Supplier<? extends ItemLike>... values) {
        place(event, new ItemStack(target.get()), true, values);
    }

    @SafeVarargs
    private static void addAfter(BuildCreativeModeTabContentsEvent event, Supplier<? extends ItemLike> target, Supplier<? extends ItemLike>... values) {
        place(event, new ItemStack(target.get()), false, values);
    }

    /**
     * NeoForge rejects an insert whose anchor is missing from that half of the tab.
     * Farmer's Respite drinks are not in the vanilla food tab, so those entries are appended.
     */
    @SafeVarargs
    private static void place(BuildCreativeModeTabContentsEvent event, ItemStack anchor, boolean before, Supplier<? extends ItemLike>... values) {
        boolean inParent = event.getParentEntries().contains(anchor);
        boolean inSearch = event.getSearchEntries().contains(anchor);
        if (inParent) {
            insert(event, anchor, before, CreativeModeTab.TabVisibility.PARENT_TAB_ONLY, values);
        } else {
            append(event, CreativeModeTab.TabVisibility.PARENT_TAB_ONLY, values);
        }
        if (inSearch) {
            insert(event, anchor, before, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY, values);
        } else {
            append(event, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY, values);
        }
    }

    @SafeVarargs
    private static void insert(BuildCreativeModeTabContentsEvent event, ItemStack anchor, boolean before, CreativeModeTab.TabVisibility visibility, Supplier<? extends ItemLike>... values) {
        if (before) {
            for (Supplier<? extends ItemLike> value : values) {
                event.insertBefore(anchor, new ItemStack(value.get()), visibility);
            }
        } else {
            for (int i = values.length - 1; i >= 0; i--) {
                event.insertAfter(anchor, new ItemStack(values[i].get()), visibility);
            }
        }
    }

    @SafeVarargs
    private static void append(BuildCreativeModeTabContentsEvent event, CreativeModeTab.TabVisibility visibility, Supplier<? extends ItemLike>... values) {
        for (Supplier<? extends ItemLike> value : values) {
            event.accept(new ItemStack(value.get()), visibility);
        }
    }

    private static void foodAndDrinks(BuildCreativeModeTabContentsEvent event) {
        addBefore(event, FRItems.COFFEE,
            RespitefulItems.MINT_GREEN_TEA,
            RespitefulItems.VANILLA_MILK_TEA,
            RespitefulItems.ADZUKI_MILK_TEA
        );
        addAfter(event, FRItems.COFFEE, RespitefulItems.MOCHA_COFFEE);
        addBefore(event, FRItems.GREEN_TEA_COOKIE,
            RespitefulItems.SNOW_TOP_GREEN_TEA,
            RespitefulItems.SNOW_TOP_YELLOW_TEA,
            RespitefulItems.SNOW_TOP_BLACK_TEA,
            RespitefulItems.SNOW_TOP_COFFEE,
            RespitefulItems.GREEN_TEA_MILKSHAKE,
            RespitefulItems.YELLOW_TEA_MILKSHAKE,
            RespitefulItems.BLACK_TEA_MILKSHAKE,
            RespitefulItems.COFFEE_MILKSHAKE,
            RespitefulItems.GREEN_TEA_ICE_CREAM,
            RespitefulItems.YELLOW_TEA_ICE_CREAM,
            RespitefulItems.BLACK_TEA_ICE_CREAM,
            RespitefulItems.COFFEE_ICE_CREAM,
            RespitefulItems.RESPITEFUL_ICE_CREAM);
        addBefore(event, FRItems.COFFEE_CAKE,
            RespitefulBlocks.GREEN_TEA_CAKE,
            RespitefulBlocks.YELLOW_TEA_CAKE,
            RespitefulBlocks.BLACK_TEA_CAKE);
        addBefore(event, FRItems.COFFEE_CAKE_SLICE,
            RespitefulItems.GREEN_TEA_CAKE_SLICE,
            RespitefulItems.YELLOW_TEA_CAKE_SLICE,
            RespitefulItems.BLACK_TEA_CAKE_SLICE);
    }

    private static void buildingBlocks(BuildCreativeModeTabContentsEvent event) {
        addAfter(event, NeapolitanBlocks.ADZUKI_ICE_CREAM_BLOCK,
            RespitefulBlocks.GREEN_TEA_ICE_CREAM_BLOCK,
            RespitefulBlocks.YELLOW_TEA_ICE_CREAM_BLOCK,
            RespitefulBlocks.BLACK_TEA_ICE_CREAM_BLOCK,
            RespitefulBlocks.COFFEE_ICE_CREAM_BLOCK);
    }

    @SubscribeEvent
    public static void buildCreativeModeTab(BuildCreativeModeTabContentsEvent event) {
        var tab = event.getTabKey();
        if (event.getTab() == FarmersRespite.CREATIVE_TAB.get() || tab == CreativeModeTabs.FOOD_AND_DRINKS) {
            foodAndDrinks(event);
        } else if (tab == CreativeModeTabs.BUILDING_BLOCKS) {
            buildingBlocks(event);
        }
    }
}
