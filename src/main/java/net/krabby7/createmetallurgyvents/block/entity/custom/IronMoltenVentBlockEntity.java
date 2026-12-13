package net.krabby7.createmetallurgyvents.block.entity.custom;

import com.simibubi.create.AllBlockEntityTypes;
import com.simibubi.create.content.fluids.tank.BoilerData;
import com.simibubi.create.content.fluids.tank.FluidTankBlockEntity;
import fr.lucreeper74.createmetallurgy.registries.CMFluids;
import net.krabby7.createmetallurgyvents.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

public class IronMoltenVentBlockEntity extends MoltenVentBlockEntity{

    protected BlockPos controller;
    public BoilerData boiler;
    protected FluidTank tankInventory;


    public IronMoltenVentBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.IRON_VENT_BE.get(), pos, blockState);
        setMetalType(CMFluids.MOLTEN_IRON.get());
        setIngotRatePerMin(5);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                ModBlockEntities.IRON_VENT_BE.get(),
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

    public IronMoltenVentBlockEntity getControllerBE() {
        if (isController() || !hasLevel())
            return this;
        BlockEntity blockEntity = level.getBlockEntity(controller);
        if (blockEntity instanceof IronMoltenVentBlockEntity)
            return (IronMoltenVentBlockEntity) blockEntity;
        return null;
    }
}
