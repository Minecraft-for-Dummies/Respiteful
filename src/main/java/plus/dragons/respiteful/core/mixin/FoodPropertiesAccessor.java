package plus.dragons.respiteful.core.mixin;

import net.minecraft.world.food.FoodProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(FoodProperties.class)
public interface FoodPropertiesAccessor {

    @Accessor("effects")
    List<FoodProperties.PossibleEffect> getEffects();

    @Mutable
    @Accessor("effects")
    void setEffects(List<FoodProperties.PossibleEffect> effects);

}
