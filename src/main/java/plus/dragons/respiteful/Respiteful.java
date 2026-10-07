package plus.dragons.respiteful;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import plus.dragons.respiteful.common.RespitefulCauldronInteractions;
import plus.dragons.respiteful.data.RespitefulKettleRecipes;
import plus.dragons.respiteful.entries.RespitefulBlocks;
import plus.dragons.respiteful.entries.RespitefulFluids;
import plus.dragons.respiteful.entries.RespitefulItems;
import plus.dragons.respiteful.entries.RespitefulMobEffects;
import plus.dragons.respiteful.integration.appleskin.AppleSkinIntegration;

@Mod(Respiteful.ID)
public class Respiteful {
    public static final String ID = "respiteful";
    public static final RespitefulRegistrate REGISTRATE = new RespitefulRegistrate(ID)
        .defaultCreativeTab((ResourceKey<CreativeModeTab>) null);

    public Respiteful(IEventBus modBus, ModContainer container) {
        RespitefulConfig.register(container, modBus);
        REGISTRATE.registerEventListeners(modBus);
        this.registerEntries(modBus);
        modBus.addListener(this::commonSetup);
        modBus.addListener(this::gatherData);
        this.registerIntegration();
    }

    public static ResourceLocation location(String path) {
        return ResourceLocation.fromNamespaceAndPath(ID, path);
    }

    private void registerEntries(IEventBus modBus) {
        RespitefulFluids.register(modBus);
        RespitefulBlocks.register(modBus);
        RespitefulItems.register(modBus);
        RespitefulMobEffects.register(modBus);
    }

    private void registerIntegration() {
        if (ModList.get().isLoaded("appleskin")) {
            NeoForge.EVENT_BUS.register(AppleSkinIntegration.class);
        }
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(RespitefulCauldronInteractions::registerInteractions);
    }

    private void gatherData(GatherDataEvent event) {
        var output = event.getGenerator().getPackOutput();
        event.getGenerator().addProvider(event.includeServer(),
            new RespitefulKettleRecipes(output, event.getLookupProvider()));
    }

}
