package plus.dragons.respiteful.entries;

import com.tterrag.registrate.util.entry.FluidEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import plus.dragons.respiteful.Respiteful;
import plus.dragons.respiteful.common.fluid.RespitefulTeaFluidType;

import static plus.dragons.respiteful.Respiteful.REGISTRATE;

public final class RespitefulFluids {
    private static final DeferredRegister<FluidType> FLUID_TYPES =
        DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, Respiteful.ID);
    private static final DeferredRegister<Fluid> FLUIDS =
        DeferredRegister.create(Registries.FLUID, Respiteful.ID);

    private static final TeaFluidRegistration MINT_GREEN_TEA_REGISTRATION =
        tea("mint_green_tea", -3975284);
    private static final TeaFluidRegistration VANILLA_MILK_TEA_REGISTRATION =
        tea("vanilla_milk_tea", -14068339);
    private static final TeaFluidRegistration ADZUKI_MILK_TEA_REGISTRATION =
        tea("adzuki_milk_tea", -12676715);
    private static final TeaFluidRegistration MOCHA_COFFEE_REGISTRATION =
        tea("mocha_coffee", -4795163);

    public static final FluidEntry<BaseFlowingFluid.Flowing> MINT_GREEN_TEA =
        MINT_GREEN_TEA_REGISTRATION.asFluidEntry();
    public static final FluidEntry<BaseFlowingFluid.Flowing> VANILLA_MILK_TEA =
        VANILLA_MILK_TEA_REGISTRATION.asFluidEntry();
    public static final FluidEntry<BaseFlowingFluid.Flowing> ADZUKI_MILK_TEA =
        ADZUKI_MILK_TEA_REGISTRATION.asFluidEntry();
    public static final FluidEntry<BaseFlowingFluid.Flowing> MOCHA_COFFEE =
        MOCHA_COFFEE_REGISTRATION.asFluidEntry();

    static {
        REGISTRATE.addRawLang("fluid.respiteful.mint_green_tea", "Mint Green Tea");
        REGISTRATE.addRawLang("fluid.respiteful.vanilla_milk_tea", "Vanilla Milk Tea");
        REGISTRATE.addRawLang("fluid.respiteful.adzuki_milk_tea", "Adzuki Milk Tea");
        REGISTRATE.addRawLang("fluid.respiteful.mocha_coffee", "Mocha Coffee");
    }

    private RespitefulFluids() {
    }

    public static void register(IEventBus modBus) {
        FLUID_TYPES.register(modBus);
        FLUIDS.register(modBus);
    }

    private static TeaFluidRegistration tea(String name, int tint) {
        return new TeaFluidRegistration(name, tint);
    }

    @EventBusSubscriber(modid = Respiteful.ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class ClientEvents {
        @SubscribeEvent
        public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
            registerTeaClient(event, MINT_GREEN_TEA_REGISTRATION);
            registerTeaClient(event, VANILLA_MILK_TEA_REGISTRATION);
            registerTeaClient(event, ADZUKI_MILK_TEA_REGISTRATION);
            registerTeaClient(event, MOCHA_COFFEE_REGISTRATION);
        }

        private static void registerTeaClient(RegisterClientExtensionsEvent event, TeaFluidRegistration reg) {
            event.registerFluidType(new IClientFluidTypeExtensions() {
                private static final ResourceLocation STILL = ResourceLocation.withDefaultNamespace("block/water_still");
                private static final ResourceLocation FLOW = ResourceLocation.withDefaultNamespace("block/water_flow");

                @Override
                public ResourceLocation getStillTexture() {
                    return STILL;
                }

                @Override
                public ResourceLocation getFlowingTexture() {
                    return FLOW;
                }

                @Override
                public int getTintColor() {
                    return reg.tint;
                }
            }, reg.type.get());
        }
    }

    private static final class TeaFluidRegistration {
        private final int tint;
        private final DeferredHolder<FluidType, FluidType> type;
        private final DeferredHolder<Fluid, BaseFlowingFluid.Source> source;
        private final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> flowing;

        private TeaFluidRegistration(String name, int tint) {
            this.tint = tint;
            this.type = FLUID_TYPES.register(name, () -> new RespitefulTeaFluidType(name, tint));
            this.source = FLUIDS.register(name, () -> new BaseFlowingFluid.Source(this.properties()));
            this.flowing = FLUIDS.register("flowing_" + name,
                () -> new BaseFlowingFluid.Flowing(this.properties()));
        }

        private BaseFlowingFluid.Properties properties() {
            return new BaseFlowingFluid.Properties(this.type, this.source, this.flowing);
        }

        private FluidEntry<BaseFlowingFluid.Flowing> asFluidEntry() {
            return new FluidEntry<>(REGISTRATE, this.flowing);
        }
    }
}
