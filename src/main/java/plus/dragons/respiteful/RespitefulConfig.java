package plus.dragons.respiteful;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.Builder;
import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;
import org.apache.commons.lang3.tuple.Pair;
import plus.dragons.respiteful.entries.RespitefulItems;

public class RespitefulConfig {
    public static final Common COMMON;
    public static final ModConfigSpec COMMON_SPEC;

    static {
        Pair<Common, ModConfigSpec> common = new Builder().configure(Common::new);
        COMMON = common.getLeft();
        COMMON_SPEC = common.getRight();
    }

    static void register(ModContainer container, IEventBus modBus) {
        container.registerConfig(ModConfig.Type.COMMON, COMMON_SPEC);
        modBus.addListener(RespitefulConfig::onConfigUpdate);
    }

    public static void onConfigUpdate(ModConfigEvent event) {
        var config = event.getConfig();
        if (config.getSpec() == COMMON_SPEC) {
            RespitefulItems.Foods.replaceFoodEffects(COMMON.replaceFarmersRespiteFoodEffects.get());
        }
    }

    public static class Common {
        public final ConfigValue<Boolean> enableSnowTopDrinkEffects;
        public final ConfigValue<Integer> snowTopDrinkEffectMinDuration;
        public final ConfigValue<Integer> snowTopDrinkEffectMaxDuration;
        public final ConfigValue<Boolean> replaceFarmersRespiteFoodEffects;

        Common(Builder builder) {
            builder.push("effects");
            this.enableSnowTopDrinkEffects = builder
                .comment("If the Snow Top drinks' special effects should be used")
                .define("enableSnowTopDrinkEffects", true);
            this.snowTopDrinkEffectMinDuration = builder
                .comment("The minimum duration requirement for an effect to be upgraded by Snow Top Green Tea / Snow Top Coffee")
                .defineInRange("snowTopDrinkEffectMinDuration", 400, 1, Integer.MAX_VALUE);
            this.snowTopDrinkEffectMaxDuration = builder
                .comment("The maximum duration of effects transformed by Snow Top Yellow Tea / Snow Top Black Tea")
                .defineInRange("snowTopDrinkEffectMaxDuration", 32766, 1, Integer.MAX_VALUE);
            this.replaceFarmersRespiteFoodEffects = builder
                .comment("If the foods made from tea in Farmer's Respite should use Respiteful's effects instead")
                .define("replaceFarmersRespiteFoodEffects", true);
            builder.pop();
        }

    }

}
