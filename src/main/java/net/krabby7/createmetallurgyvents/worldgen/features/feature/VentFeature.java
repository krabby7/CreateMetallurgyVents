package net.krabby7.createmetallurgyvents.worldgen.features.feature;

import com.mojang.serialization.Codec;
import net.krabby7.createmetallurgyvents.worldgen.features.configurations.VentFeatureConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;


public class VentFeature extends Feature<VentFeatureConfiguration> {
    public VentFeature(Codec<VentFeatureConfiguration> p_65248_) {
        super(p_65248_);
    }

    public boolean place(FeaturePlaceContext<VentFeatureConfiguration> featureContext) {
        BlockPos blockpos = featureContext.origin();
        WorldGenLevel worldgenlevel = featureContext.level();
        RandomSource randomsource = featureContext.random();
        boolean placedVent = false;

        VentFeatureConfiguration ventfeatureconfiguration;
        for(ventfeatureconfiguration = (VentFeatureConfiguration)featureContext.config(); blockpos.getY() > worldgenlevel.getMinBuildHeight() + 3; blockpos = blockpos.below()) {
            if (!worldgenlevel.isEmptyBlock(blockpos.below())) {
                BlockState blockstate = worldgenlevel.getBlockState(blockpos.below());
                if (isDirt(blockstate) || isStone(blockstate)) {
                    break;
                }
            }
        }

        if (blockpos.getY() <= worldgenlevel.getMinBuildHeight() + 3) {
            return false;
        } else {
            for(int l = 0; l < 3; ++l) {
                int i = randomsource.nextInt(2);
                int j = randomsource.nextInt(2);
                int k = randomsource.nextInt(2);
                float f = (float)(i + j + k) * 0.333F + 0.5F;

                for(BlockPos blockpos1 : BlockPos.betweenClosed(blockpos.offset(-i, -j, -k), blockpos.offset(i, j, k))) {
                    if (blockpos1.distSqr(blockpos) <= (double)(f * f)) {
                        if(!placedVent){
                            worldgenlevel.setBlock(blockpos1, ventfeatureconfiguration.vent, 3);
                            placedVent = true;
                        }
                        else{
                            worldgenlevel.setBlock(blockpos1, ventfeatureconfiguration.crust, 3);
                        }
                    }
                }

                blockpos = blockpos.offset(-1 + randomsource.nextInt(2), -randomsource.nextInt(2), -1 + randomsource.nextInt(2));
            }

            return true;
        }
    }
}
