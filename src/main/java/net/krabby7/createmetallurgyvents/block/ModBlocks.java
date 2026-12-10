package net.krabby7.createmetallurgyvents.block;

import net.krabby7.createmetallurgyvents.block.custom.MoltenCopperVentBlock;
import net.krabby7.createmetallurgyvents.block.custom.MoltenIronVentBlock;
import net.krabby7.createmetallurgyvents.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("createmetallurgyvents");
    public static final DeferredBlock<Block> CLOSED_MOLTEN_COPPER_VENT;
    public static final DeferredBlock<Block> MOLTEN_COPPER_VENT;
    public static final DeferredBlock<Block> CLOSED_MOLTEN_IRON_VENT;
    public static final DeferredBlock<Block> MOLTEN_IRON_VENT;


    public ModBlocks() {
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem((Block)block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

    static {
        CLOSED_MOLTEN_COPPER_VENT = registerBlock("closed_molten_copper_vent", () -> new Block(Properties.of().strength(50.0F, 1200.0F)));
        MOLTEN_COPPER_VENT = registerBlock("molten_copper_vent",
                () -> new MoltenCopperVentBlock(BlockBehaviour.Properties.of().strength(50f, 1200f).requiresCorrectToolForDrops().lightLevel(p_50755_ -> 9).noOcclusion()));

        CLOSED_MOLTEN_IRON_VENT = registerBlock("closed_molten_iron_vent", () -> new Block(Properties.of().strength(50.0F, 1200.0F)));
        MOLTEN_IRON_VENT = registerBlock("molten_iron_vent",
                () -> new MoltenIronVentBlock(BlockBehaviour.Properties.of().strength(50f, 1200f).requiresCorrectToolForDrops().lightLevel(p_50755_ -> 9).noOcclusion()));
    }
}
