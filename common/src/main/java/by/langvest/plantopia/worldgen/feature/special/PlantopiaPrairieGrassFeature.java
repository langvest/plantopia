package by.langvest.plantopia.worldgen.feature.special;

import by.langvest.plantopia.worldgen.feature.config.PlantopiaPrairieGrassConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class PlantopiaPrairieGrassFeature extends Feature<PlantopiaPrairieGrassConfiguration> {
    public PlantopiaPrairieGrassFeature(Codec<PlantopiaPrairieGrassConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<PlantopiaPrairieGrassConfiguration> context) {
        var level = context.level();
        var origin = context.origin();
        var random = context.random();
        var config = context.config();
        var allowedPlacement = config.allowedPlacement();
        var allowedBiomes = config.allowedBiomes();

        var mutablePos = new BlockPos.MutableBlockPos();

        for (int dx = 0; dx < 16; dx++) {
            for (int dz = 0; dz < 16; dz++) {
                int x = origin.getX() + dx;
                int z = origin.getZ() + dz;
                int y = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
                mutablePos.set(x, y, z);

                if (random.nextFloat() >= config.chance()) {
                    continue;
                }

                double noise = config.noiseProvider().getValue(x, z);

                @Nullable BlockStateProvider blockStateProvider = null;
                if (noise >= config.aboveNoiseLevel()) {
                    blockStateProvider = config.aboveProvider();
                } else if (noise < config.belowNoiseLevel()) {
                    blockStateProvider = config.belowProvider();
                }

                if (blockStateProvider == null) {
                    continue;
                }

                if (!isBiomeAllowed(allowedBiomes, level.getBiome(mutablePos))) {
                    continue;
                }

                if (allowedPlacement.test(level, mutablePos)) {
                    var state = blockStateProvider.getState(random, mutablePos);
                    PlantopiaNaturalBlockFeature.place(level, state, mutablePos, random, Block.UPDATE_CLIENTS);
                }
            }
        }

        return true;
    }

    private boolean isBiomeAllowed(HolderSet<Biome> allowedBiomes, Holder<Biome> biomeHolder) {
        return allowedBiomes.contains(biomeHolder);
    }
}
