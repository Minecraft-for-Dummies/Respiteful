package plus.dragons.respiteful.common;

import com.teamabnormals.neapolitan.core.other.NeapolitanCauldronInteractions;
import net.minecraft.core.cauldron.CauldronInteraction;
import plus.dragons.respiteful.Respiteful;
import plus.dragons.respiteful.entries.RespitefulBlocks;
import plus.dragons.respiteful.entries.RespitefulItems;

/** Interaction maps for Respiteful's item-backed milkshake cauldrons. */
public final class RespitefulCauldronInteractions {
    public static final CauldronInteraction.InteractionMap GREEN_TEA_MILKSHAKE =
        CauldronInteraction.newInteractionMap(Respiteful.location("green_tea_milkshake").toString());
    public static final CauldronInteraction.InteractionMap YELLOW_TEA_MILKSHAKE =
        CauldronInteraction.newInteractionMap(Respiteful.location("yellow_tea_milkshake").toString());
    public static final CauldronInteraction.InteractionMap BLACK_TEA_MILKSHAKE =
        CauldronInteraction.newInteractionMap(Respiteful.location("black_tea_milkshake").toString());
    public static final CauldronInteraction.InteractionMap COFFEE_MILKSHAKE =
        CauldronInteraction.newInteractionMap(Respiteful.location("coffee_milkshake").toString());

    private RespitefulCauldronInteractions() {
    }

    public static void registerInteractions() {
        NeapolitanCauldronInteractions.addMilkshakeInteractions(
            RespitefulItems.GREEN_TEA_MILKSHAKE.get(),
            RespitefulBlocks.GREEN_TEA_MILKSHAKE_CAULDRON.get(),
            RespitefulItems.GREEN_TEA_ICE_CREAM.get(),
            GREEN_TEA_MILKSHAKE.map());
        NeapolitanCauldronInteractions.addMilkshakeInteractions(
            RespitefulItems.YELLOW_TEA_MILKSHAKE.get(),
            RespitefulBlocks.YELLOW_TEA_MILKSHAKE_CAULDRON.get(),
            RespitefulItems.YELLOW_TEA_ICE_CREAM.get(),
            YELLOW_TEA_MILKSHAKE.map());
        NeapolitanCauldronInteractions.addMilkshakeInteractions(
            RespitefulItems.BLACK_TEA_MILKSHAKE.get(),
            RespitefulBlocks.BLACK_TEA_MILKSHAKE_CAULDRON.get(),
            RespitefulItems.BLACK_TEA_ICE_CREAM.get(),
            BLACK_TEA_MILKSHAKE.map());
        NeapolitanCauldronInteractions.addMilkshakeInteractions(
            RespitefulItems.COFFEE_MILKSHAKE.get(),
            RespitefulBlocks.COFFEE_MILKSHAKE_CAULDRON.get(),
            RespitefulItems.COFFEE_ICE_CREAM.get(),
            COFFEE_MILKSHAKE.map());
    }
}
