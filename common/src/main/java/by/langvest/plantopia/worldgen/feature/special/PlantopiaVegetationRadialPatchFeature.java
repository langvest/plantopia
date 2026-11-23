package by.langvest.plantopia.worldgen.feature.special;

import by.langvest.plantopia.worldgen.feature.config.PlantopiaVegetationRadialPatchConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.HashSet;
import java.util.Set;

@ParametersAreNonnullByDefault
public class PlantopiaVegetationRadialPatchFeature extends Feature<PlantopiaVegetationRadialPatchConfiguration> {

    public PlantopiaVegetationRadialPatchFeature(Codec<PlantopiaVegetationRadialPatchConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<PlantopiaVegetationRadialPatchConfiguration> context) {
        var level = context.level();
        var config = context.config();
        var random = context.random();
        var origin = context.origin();

        var placementConfig = new PlantopiaVegetationPatchFeature.PlacementConfig(
            config.xzSpread().sample(random),
            config.ySpread().sample(random),
            config.surface(),
            r -> config.depth().sample(r) + config.bonusDepth().sample(r),
            config.allowedGroundPlacement(),
            config.groundProvider(),
            config.allowedVegetationPlacement(),
            config.vegetationFeature()
        );

        var groundPositions = placeGroundRadialPatch(level, random, origin, config.fading().sample(random), placementConfig);
        if (groundPositions.isEmpty()) {
            return false;
        }

        if (config.vegetationChance() > 0.0F) {
            PlantopiaVegetationPatchFeature.distributeVegetation(level, random, context.chunkGenerator(), config.vegetationChance(), groundPositions, placementConfig);
        }

        return true;
    }

    protected Set<BlockPos> placeGroundRadialPatch(WorldGenLevel level, RandomSource random, BlockPos origin, float fading, PlantopiaVegetationPatchFeature.PlacementConfig config) {
        var placedPositions = new HashSet<BlockPos>();
        int xzSpread = config.xzSpread();

        for (int dx = -xzSpread; dx <= xzSpread; ++dx) {
            for (int dz = -xzSpread; dz <= xzSpread; ++dz) {
                double distance = Math.sqrt(dx * dx + dz * dz);

                if (distance > xzSpread) {
                    continue;
                }

                double normalized = xzSpread > 0 ? distance / xzSpread : 0.0;
                double chance = Math.pow(1.0 - normalized, fading);

                if (random.nextDouble() >= chance) {
                    continue;
                }

                var columnTopPos = PlantopiaVegetationPatchFeature.tryPlaceColumn(level, random, origin, dx, dz, config);
                if (columnTopPos != null) {
                    placedPositions.add(columnTopPos);
                }
            }
        }

        return placedPositions;
    }
}
