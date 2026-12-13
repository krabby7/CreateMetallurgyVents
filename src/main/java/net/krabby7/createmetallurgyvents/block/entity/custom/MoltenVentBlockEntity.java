package net.krabby7.createmetallurgyvents.block.entity.custom;
import com.simibubi.create.AllBlockEntityTypes;
import com.simibubi.create.content.fluids.tank.FluidTankBlockEntity;
import com.simibubi.create.foundation.fluid.FluidHelper;
import fr.lucreeper74.createmetallurgy.registries.CMFluids;
import net.krabby7.createmetallurgyvents.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.level.material.Fluid;

public class MoltenVentBlockEntity extends BlockEntity{

    int count = 0;
    Fluid metal = CMFluids.MOLTEN_SLAG.get();
    int ingotRatePerMin = 20;
    protected IFluidHandler fluidCapability;

    public final ItemStackHandler itemHandler = new ItemStackHandler(1) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if(!level.isClientSide()) {
                level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
            }
        }

        @Override
        public int getSlotLimit(int slot) {
            return slot == 1 ? 1 : super.getSlotLimit(slot);
        }
    };

    private final FluidTank FLUID_TANK = createFluidTank();
    private FluidTank createFluidTank() {
        return new FluidTank(450) {


//            @Override
//            protected void onContentsChanged() {
//                setChanged();
//                if(!level.isClientSide()) {
//                    level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
//                }
//            }

//            @Override
//            public boolean isFluidValid(FluidStack stack) {
//                return stack.is(metal);
//            }
        };
    }

    public MoltenVentBlockEntity(BlockEntityType blockEntity, BlockPos pos, BlockState blockState) {
        super(blockEntity, pos, blockState);
    }

    public FluidStack getFluid() {
        return FLUID_TANK.getFluid();
    }

    public IFluidHandler getTank(@Nullable Direction direction) {
        return FLUID_TANK;
    }

    public void tick(Level pLevel, BlockPos pPos, BlockState pState) {
        if(pLevel.isClientSide()) {
            return;
        }

        //Every 20 ticks (aka 1 sec) produce x amount of mb of fluid
        this.count++;
        if(this.count >= 20){
            this.count = 0;
            this.makeFluid(getMetalType(), (ingotRatePerMin * 90) / 60);
        }

//        this.pushFluidToAboveNeighbour();
    }

//    private void pushFluidToAboveNeighbour() {
//        FluidUtil.getFluidHandler(level, worldPosition.above(), null).ifPresent(iFluidHandler -> {
//            FluidUtil.tryFluidTransfer(iFluidHandler, this.FLUID_TANK, Integer.MAX_VALUE, true);
//        });
//    }

    //Fills Vent with the desired fluid with the desired amount
    protected void makeFluid(Fluid fluid, int amount){
        this.FLUID_TANK.fill(new FluidStack(FluidHelper.convertToStill(fluid), amount), IFluidHandler.FluidAction.EXECUTE);
    }

    public void setMetalType(Fluid fluid){
        metal = fluid;
    }

    public Fluid getMetalType(){
        return metal;
    }

    public void setIngotRatePerMin(int input){
        ingotRatePerMin = input;
    }

    @Override
    protected void saveAdditional(CompoundTag pTag, HolderLookup.Provider pRegistries) {
        pTag.put("tank.inventory", itemHandler.serializeNBT(pRegistries));
        pTag = FLUID_TANK.writeToNBT(pRegistries, pTag);

        super.saveAdditional(pTag, pRegistries);
    }

    @Override
    protected void loadAdditional(CompoundTag pTag, HolderLookup.Provider pRegistries) {
        super.loadAdditional(pTag, pRegistries);
        itemHandler.deserializeNBT(pRegistries, pTag.getCompound("tank.inventory"));
        FLUID_TANK.readFromNBT(pRegistries, pTag);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider pRegistries) {
        return saveWithoutMetadata(pRegistries);
    }

    @Override
    public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt, HolderLookup.Provider pRegistries) {
        super.onDataPacket(net, pkt, pRegistries);
    }

    public FluidTank getFLUID_TANK() {
        return FLUID_TANK;
    }
}