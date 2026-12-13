package net.krabby7.createmetallurgyvents.item.custom;

import fr.lucreeper74.createmetallurgy.registries.CMItems;
import net.krabby7.createmetallurgyvents.block.ModBlocks;
import net.krabby7.createmetallurgyvents.component.ModDataComponents;
import net.krabby7.createmetallurgyvents.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class BreacherItem extends Item {

    private static final int DEFAULT_ATTACK_DAMAGE = 12;
    private static final float DEFAULT_ATTACK_SPEED = -3.6F;
    private int chargeItemDamage = 100;

    public boolean isEmpty = true;

    public BreacherItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext pContext) {
        Level level = pContext.getLevel();
        Player player = pContext.getPlayer();

        if(!level.isClientSide()) {
            assert player != null;
            //If the breacher has a charge, attempt to open a vent/explode on block
            if (Boolean.TRUE.equals(player.getItemInHand(player.getUsedItemHand()).get(ModDataComponents.CHARGED))) {

                //Swing, cause explosion on block, and consume charge
                player.swing(player.getUsedItemHand(), true);
                level.explode(null, level.damageSources().explosion(null), new BreacherExplosionDamageCalculator(), pContext.getClickedPos().getX() + 0.5, pContext.getClickedPos().getY() + 0.5, pContext.getClickedPos().getZ() + 0.5, 1, false, Level.ExplosionInteraction.NONE);
                pContext.getItemInHand().hurtAndBreak(chargeItemDamage, ((ServerLevel) level), ((ServerPlayer) pContext.getPlayer()),
                        item -> Objects.requireNonNull(pContext.getPlayer()).onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
                player.getItemInHand(player.getUsedItemHand()).set(ModDataComponents.CHARGED, false);

                //Open molten copper vent
                if (level.getBlockState(pContext.getClickedPos()).is(ModBlocks.CLOSED_MOLTEN_COPPER_VENT.get())) {
                    level.setBlock(pContext.getClickedPos(), ModBlocks.MOLTEN_COPPER_VENT.get().defaultBlockState(), 11);
                }

                //Open molten iron vent
                if (level.getBlockState(pContext.getClickedPos()).is(ModBlocks.CLOSED_MOLTEN_IRON_VENT.get())) {
                    level.setBlock(pContext.getClickedPos(), ModBlocks.MOLTEN_IRON_VENT.get().defaultBlockState(), 11);
                }
            }
            //If the breacher does not have a charge, attempt to reload
            else{
                reload(player);
            }
            updateModel(player);
        }

        //updateModel(player);
        return InteractionResult.CONSUME;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        //If the breacher does not have a charge, attempt to reload
        if (Boolean.FALSE.equals(player.getItemInHand(player.getUsedItemHand()).get(ModDataComponents.CHARGED))){
            reload(player);
        }
        //If the breacher DOES have a charge, attempt to unload it
        else{
            unload(player);
        }
        return super.use(level, player, usedHand);
    }

    //Loads charge onto breacher, won't consume a charge in creative
    public void reload(Player player)
    {
        if (Boolean.FALSE.equals(player.getItemInHand(player.getUsedItemHand()).get(ModDataComponents.CHARGED))){
            int index = 0;
            if (player.getInventory().contains(ModItems.BREACHER_CHARGE.get().getDefaultInstance()) && !player.isCreative()) {
                for (ItemStack itemStack : player.getInventory().items) {
                    if (!itemStack.isEmpty() && itemStack.is(ModItems.BREACHER_CHARGE)) {
                        player.getInventory().removeItem(index, 1);
                        break;
                    }
                    index++;
                }
            }
            player.getItemInHand(player.getUsedItemHand()).set(ModDataComponents.CHARGED, true);
            updateModel(player);
        }
    }

    //Unloads charge from breacher, won't grant a charge in creative
    public void unload(Player player){
        int index = 0;
        //If the player already has charges in inv
        if (player.getInventory().contains(ModItems.BREACHER_CHARGE.get().getDefaultInstance()) && !player.isCreative()) {
            for (ItemStack itemStack : player.getInventory().items) {
                if (!itemStack.isEmpty() && itemStack.is(ModItems.BREACHER_CHARGE)) {
                    player.getInventory().add(index, ModItems.BREACHER_CHARGE.get().getDefaultInstance());
                    break;
                }
                index++;
            }
        }
        //If the player does not have a charge in inv
        else if(!player.isCreative()){
            player.getInventory().add(ModItems.BREACHER_CHARGE.get().getDefaultInstance());
        }
        player.getItemInHand(player.getUsedItemHand()).set(ModDataComponents.CHARGED, false);
        updateModel(player);
    }
    //Consumes a charge on entity hit, creating a small explosion
    @Override
    public boolean onLeftClickEntity(ItemStack stack, Player player, Entity entity) {
        if(entity instanceof LivingEntity livingEntity) {
            if(Boolean.TRUE.equals(player.getItemInHand(player.getUsedItemHand()).get(ModDataComponents.CHARGED))) {
                player.getItemInHand(player.getUsedItemHand()).set(ModDataComponents.CHARGED, false);
                if(player.getUsedItemHand().equals(InteractionHand.MAIN_HAND)) {
                    player.getItemInHand(player.getUsedItemHand()).hurtAndBreak(chargeItemDamage, player, EquipmentSlot.MAINHAND);
                }
                else if (player.getUsedItemHand().equals(InteractionHand.OFF_HAND)){
                    player.getItemInHand(player.getUsedItemHand()).hurtAndBreak(chargeItemDamage, player, EquipmentSlot.OFFHAND);
                }
                livingEntity.level().explode(null, entity.damageSources().explosion(null), new BreacherExplosionDamageCalculator(), livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), 1, false, Level.ExplosionInteraction.NONE);
            }
        }

        updateModel(player);
        return super.onLeftClickEntity(stack, player, entity);
    }

    public static ItemAttributeModifiers createAttributes() {
        return ItemAttributeModifiers.builder().add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, (double)DEFAULT_ATTACK_DAMAGE, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, (double)DEFAULT_ATTACK_SPEED, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).build();
    }

    public void updateModel(Player player){
        assert player != null;
        if(Boolean.TRUE.equals(player.getItemInHand(player.getUsedItemHand()).get(ModDataComponents.CHARGED))){
            player.getItemInHand(player.getUsedItemHand()).set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(1));
        }
        else{
            player.getItemInHand(player.getUsedItemHand()).set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(0));
        }
    }

    public boolean isValidRepairItem(ItemStack stack, ItemStack repairCandidate) {
        return repairCandidate.is(CMItems.TUNGSTEN_INGOT);
    }
}

class BreacherExplosionDamageCalculator extends ExplosionDamageCalculator{
    public BreacherExplosionDamageCalculator() {
    }

    @Override
    public boolean shouldBlockExplode(Explosion explosion, BlockGetter reader, BlockPos pos, BlockState state, float power) {
        return false;
    }

    @Override
    public float getEntityDamageAmount(Explosion explosion, Entity entity) {
       return 10f;
    }
}

