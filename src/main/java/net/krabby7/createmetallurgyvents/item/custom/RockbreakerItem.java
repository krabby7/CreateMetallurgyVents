package net.krabby7.createmetallurgyvents.item.custom;

import net.krabby7.createmetallurgyvents.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.common.ItemAbilities;

import java.util.Objects;

public class RockbreakerItem extends Item {
    public RockbreakerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        Level level = pContext.getLevel();
        Player player = pContext.getPlayer();

        if(!level.isClientSide()) {
            //Open molten copper vent
            if(level.getBlockState(pContext.getClickedPos()).is(ModBlocks.CLOSED_MOLTEN_COPPER_VENT.get())) {
                level.setBlock(pContext.getClickedPos(), ModBlocks.MOLTEN_COPPER_VENT.get().defaultBlockState(), 11);
                player.swing(player.getUsedItemHand(), true);
                level.addParticle(ParticleTypes.EXPLOSION, pContext.getClickedPos().getX(), pContext.getClickedPos().getY(), pContext.getClickedPos().getZ(), 0.0, 1.0, 0.0);
                level.playSound(null, new BlockPos(pContext.getClickedPos().getX(), pContext.getClickedPos().getY(), pContext.getClickedPos().getZ()), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS);
                pContext.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), ((ServerPlayer) pContext.getPlayer()),
                        item -> Objects.requireNonNull(pContext.getPlayer()).onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
            }

            //Open molten iron vent
            if(level.getBlockState(pContext.getClickedPos()).is(ModBlocks.CLOSED_MOLTEN_IRON_VENT.get())) {
                level.setBlock(pContext.getClickedPos(), ModBlocks.MOLTEN_IRON_VENT.get().defaultBlockState(), 11);
                player.swing(player.getUsedItemHand(), true);
                level.addParticle(ParticleTypes.EXPLOSION, pContext.getClickedPos().getX(), pContext.getClickedPos().getY(), pContext.getClickedPos().getZ(), 0.0, 1.0, 0.0);
                level.playSound(null, new BlockPos(pContext.getClickedPos().getX(), pContext.getClickedPos().getY(), pContext.getClickedPos().getZ()), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS);
                pContext.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), ((ServerPlayer) pContext.getPlayer()),
                        item -> Objects.requireNonNull(pContext.getPlayer()).onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
            }
        }

        return InteractionResult.CONSUME;
    }
}
