package net.krabby7.createmetallurgyvents.block.entity.custom;

import fr.lucreeper74.createmetallurgy.registries.CMFluids;
import net.krabby7.createmetallurgyvents.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class IronMoltenVentBlockEntity extends MoltenVentBlockEntity{
    public IronMoltenVentBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.IRON_VENT_BE.get(), pos, blockState);
        setMetalType(CMFluids.MOLTEN_IRON.get());
        setIngotRatePerMin(10);
    }
}
