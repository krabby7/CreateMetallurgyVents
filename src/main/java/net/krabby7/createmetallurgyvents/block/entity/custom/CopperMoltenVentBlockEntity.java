package net.krabby7.createmetallurgyvents.block.entity.custom;

import fr.lucreeper74.createmetallurgy.registries.CMFluids;
import net.krabby7.createmetallurgyvents.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class CopperMoltenVentBlockEntity extends MoltenVentBlockEntity{
    public CopperMoltenVentBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.COPPER_VENT_BE.get(), pos, blockState);
        setMetalType(CMFluids.MOLTEN_COPPER.get());
        setIngotRatePerMin(20);
    }
}
