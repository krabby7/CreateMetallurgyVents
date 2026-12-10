package net.krabby7.createmetallurgyvents.block.custom;
import com.mojang.serialization.MapCodec;
import net.krabby7.createmetallurgyvents.block.entity.ModBlockEntities;
import net.krabby7.createmetallurgyvents.block.entity.custom.MoltenVentBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class MoltenVentBlock extends BaseEntityBlock {
    public MoltenVentBlock(Properties properties) {

        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @Override
    public RenderShape getRenderShape(BlockState pState) {
        return RenderShape.MODEL;
    }

//    @Override
//    protected ItemInteractionResult useItemOn(ItemStack pStack, BlockState pState, Level pLevel, BlockPos pPos,
//                                              Player pPlayer, InteractionHand pHand, BlockHitResult pHitResult) {
//        if (!pLevel.isClientSide()) {
//            BlockEntity entity = pLevel.getBlockEntity(pPos);
//            if(entity instanceof TankBlockEntity tankBlockEntity) {
//                pPlayer.openMenu(new SimpleMenuProvider(tankBlockEntity, Component.literal("Tank")), pPos);
//            } else {
//                throw new IllegalStateException("Our Container provider is missing!");
//            }
//        }
//
//        return ItemInteractionResult.sidedSuccess(pLevel.isClientSide());
//    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new MoltenVentBlockEntity(blockPos, blockState);
    }

//    @Nullable
//    @Override
//    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
//        if(pLevel.isClientSide()) {
//            return null;
//        }
//
//        return createTickerHelper(pBlockEntityType, ModBlockEntities.VENT_BE.get(),
//                ((level, blockPos, blockState, moltenVentBlockEntity) -> moltenVentBlockEntity.tick(level, blockPos, blockState, pBlockEntity)));
//    }
}