package net.krabby7.createmetallurgyvents.block.entity.custom;

import fr.lucreeper74.createmetallurgy.registries.CMFluids;
import net.krabby7.createmetallurgyvents.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

public class CopperMoltenVentBlockEntity extends MoltenVentBlockEntity{

    protected BlockPos controller;
    
    public CopperMoltenVentBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.COPPER_VENT_BE.get(), pos, blockState);
        setMetalType(CMFluids.MOLTEN_COPPER.get());
        setIngotRatePerMin(10);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                ModBlockEntities.COPPER_VENT_BE.get(),
                (be, context) -> {
                    if (be.fluidCapability == null)
                        be.refreshCapability();
                    return be.fluidCapability;
                }
        );
    }

    void refreshCapability() {
        fluidCapability = handlerForCapability();
        invalidateCapabilities();
    }

    private IFluidHandler handlerForCapability() {
        return ((getControllerBE() != null) ? getControllerBE().getFLUID_TANK() : new FluidTank(0));
    }

    public boolean isController() {
        return controller == null || worldPosition.getX() == controller.getX()
                && worldPosition.getY() == controller.getY() && worldPosition.getZ() == controller.getZ();
    }

    public CopperMoltenVentBlockEntity getControllerBE() {
        if (isController() || !hasLevel())
            return this;
        BlockEntity blockEntity = level.getBlockEntity(controller);
        if (blockEntity instanceof CopperMoltenVentBlockEntity)
            return (CopperMoltenVentBlockEntity) blockEntity;
        return null;
    }
}
