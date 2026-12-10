package net.krabby7.createmetallurgyvents.block.entity;

import net.krabby7.createmetallurgyvents.CreateMetallurgyVents;
import net.krabby7.createmetallurgyvents.block.ModBlocks;
import net.krabby7.createmetallurgyvents.block.entity.custom.CopperMoltenVentBlockEntity;
import net.krabby7.createmetallurgyvents.block.entity.custom.IronMoltenVentBlockEntity;
import net.krabby7.createmetallurgyvents.block.entity.custom.MoltenVentBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, CreateMetallurgyVents.MOD_ID);

    public static final Supplier<BlockEntityType<CopperMoltenVentBlockEntity>> COPPER_VENT_BE =
            BLOCK_ENTITIES.register("copper_vent_be", () -> BlockEntityType.Builder.of(
                    CopperMoltenVentBlockEntity::new, ModBlocks.MOLTEN_COPPER_VENT.get()).build(null));

    public static final Supplier<BlockEntityType<IronMoltenVentBlockEntity>> IRON_VENT_BE =
            BLOCK_ENTITIES.register("iron_vent_be", () -> BlockEntityType.Builder.of(
                    IronMoltenVentBlockEntity::new, ModBlocks.MOLTEN_IRON_VENT.get()).build(null));


    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}