package dev.fpml.scpml.registry;

import dev.fpml.scpml.item.PillBottleItem;
import net.minecraft.core.component.DataComponents;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.items.ComponentItemHandler;

public class ModCapabilities {
    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerItem(
            Capabilities.ItemHandler.ITEM,
            (stack, ctx) -> new ComponentItemHandler(stack, DataComponents.CONTAINER, PillBottleItem.SLOT_COUNT),
            ModItems.SCP_500_PILL_BOTTLE.get()
        );
    }
}
