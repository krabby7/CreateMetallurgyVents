package net.krabby7.createmetallurgyvents.event;

import net.krabby7.createmetallurgyvents.block.entity.custom.CopperMoltenVentBlockEntity;
import net.krabby7.createmetallurgyvents.block.entity.custom.IronMoltenVentBlockEntity;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@EventBusSubscriber
public class ModEvents {
        @net.neoforged.bus.api.SubscribeEvent
        public static void registerCapabilities(RegisterCapabilitiesEvent event) {
            CopperMoltenVentBlockEntity.registerCapabilities(event);
            IronMoltenVentBlockEntity.registerCapabilities(event);
        }
}
