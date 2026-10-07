package plus.dragons.respiteful.integration.appleskin;

import net.minecraft.world.food.FoodProperties;
import net.neoforged.bus.api.SubscribeEvent;
import plus.dragons.respiteful.entries.RespitefulMobEffects;
import squeek.appleskin.api.event.FoodValuesEvent;

public class AppleSkinIntegration {

    @SubscribeEvent
    public static void onFoodValues(FoodValuesEvent event) {
        var maturity = event.player.getEffect(RespitefulMobEffects.MATURITY);
        FoodProperties modified = event.modifiedFoodProperties;
        if (maturity != null && modified.nutrition() > 0) {
            int increment = maturity.getAmplifier() + 1;
            event.modifiedFoodProperties = new FoodProperties(
                modified.nutrition() + increment,
                modified.saturation(),
                modified.canAlwaysEat(),
                modified.eatSeconds(),
                modified.usingConvertsTo(),
                modified.effects());
        }
    }

}
