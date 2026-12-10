package net.krabby7.createmetallurgyvents.block;

import fr.lucreeper74.createmetallurgy.registries.CMBlocks;
import net.krabby7.createmetallurgyvents.block.custom.MoltenVentBlock;
import net.krabby7.createmetallurgyvents.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("createmetallurgyvents");
    public static final DeferredBlock<Block> CLOSED_MOLTEN_VENT;
    public static final DeferredBlock<Block> MOLTEN_VENT;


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
        CLOSED_MOLTEN_VENT = registerBlock("closed_molten_vent", () -> new Block(Properties.of().strength(50.0F, 1200.0F)));
        MOLTEN_VENT = registerBlock("molten_vent",
                () -> new MoltenVentBlock(BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops().noOcclusion()));
    }
}
