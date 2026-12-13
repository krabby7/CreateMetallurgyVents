package net.krabby7.createmetallurgyvents.item;

import net.krabby7.createmetallurgyvents.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS;
    public static final Supplier<CreativeModeTab> CREATEMETALLURGYVENTS_TAB;

    public ModCreativeModeTabs() {
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }

    static {
        CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "createmetallurgyvents");
        CREATEMETALLURGYVENTS_TAB = CREATIVE_MODE_TABS.register("createmetallurgyvents_tab", () -> CreativeModeTab.builder().title(Component.translatable("itemGroup.createmetallurgyvents.createmetallurgyvents_tab")).icon(() -> new ItemStack((ItemLike) Items.COPPER_INGOT)).displayItems((pParameters, pOutput) -> {
            pOutput.accept(ModItems.BREACHER);
            pOutput.accept(ModItems.BREACHER_CHARGE);
            pOutput.accept(ModItems.OBDURIUM_ROD);
            pOutput.accept(ModBlocks.CLOSED_MOLTEN_COPPER_VENT);
            pOutput.accept(ModBlocks.MOLTEN_COPPER_VENT);
            pOutput.accept(ModBlocks.CLOSED_MOLTEN_IRON_VENT);
            pOutput.accept(ModBlocks.MOLTEN_IRON_VENT);

        }).build());
    }
}
