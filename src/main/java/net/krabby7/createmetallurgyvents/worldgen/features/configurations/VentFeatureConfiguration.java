package net.krabby7.createmetallurgyvents.worldgen.features.configurations;

import com.mojang.serialization.Codec;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.BlockStateConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class VentFeatureConfiguration implements FeatureConfiguration {
    //public static final Codec<VentFeatureConfiguration> CODEC;
    public final BlockState vent;
    public final BlockState crust;

    public VentFeatureConfiguration(BlockState vent, BlockState crust) {
        this.vent = vent;
        this.crust = crust;
    }

    static {
        //CODEC = BlockState.CODEC.fieldOf("state").xmap(VentFeatureConfiguration::new, (p_67552_) -> p_67552_.vent).codec();
    }
}
