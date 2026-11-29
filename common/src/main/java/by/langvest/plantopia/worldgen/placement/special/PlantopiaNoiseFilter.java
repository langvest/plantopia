package by.langvest.plantopia.worldgen.placement.special;

import by.langvest.plantopia.worldgen.noise.special.PlantopiaNoiseProvider;
import by.langvest.plantopia.worldgen.util.PlantopiaThresholdType;
import by.langvest.plantopia.worldgen.placement.PlantopiaPlacementModifierTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.util.valueproviders.UniformFloat;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.math.BigDecimal;
import java.math.RoundingMode;

@ParametersAreNonnullByDefault
public class PlantopiaNoiseFilter extends PlacementFilter {
    public static final Codec<PlantopiaNoiseFilter> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        PlantopiaNoiseProvider.CODEC.fieldOf("noise_provider").forGetter(it -> it.noiseProvider),
        PlantopiaThresholdType.CODEC.fieldOf("activation_type").forGetter(it -> it.activationType),
        Codec.FLOAT.fieldOf("noise_level").forGetter(it -> it.noiseLevel),
        FloatProvider.codec(-1.0F, 1.0F).fieldOf("erosion_level").forGetter(it -> it.erosionLevel)
    ).apply(instance, PlantopiaNoiseFilter::new));

    private final PlantopiaNoiseProvider noiseProvider;
    private final PlantopiaThresholdType activationType;
    private final float noiseLevel;
    private final FloatProvider erosionLevel;

    private PlantopiaNoiseFilter(PlantopiaNoiseProvider noiseProvider, PlantopiaThresholdType activationType, float noiseLevel, FloatProvider erosionLevel) {
        this.noiseProvider = noiseProvider;
        this.activationType = activationType;
        this.noiseLevel = noiseLevel;
        this.erosionLevel = erosionLevel;
    }

    @Contract("_, _ -> new")
    public static @NotNull PlantopiaNoiseFilter above(PlantopiaNoiseProvider noiseProvider, float noiseLevel) {
        return above(noiseProvider, noiseLevel, 0);
    }

    @Contract("_, _, _ -> new")
    public static @NotNull PlantopiaNoiseFilter above(PlantopiaNoiseProvider noiseProvider, float noiseLevel, float erosion) {
        return above(noiseProvider, noiseLevel, getErosionLevel(noiseLevel, erosion));
    }

    @Contract("_, _, _ -> new")
    public static @NotNull PlantopiaNoiseFilter above(PlantopiaNoiseProvider noiseProvider, float noiseLevel, FloatProvider erosionLevel) {
        return new PlantopiaNoiseFilter(noiseProvider, PlantopiaThresholdType.ABOVE, noiseLevel, erosionLevel);
    }

    @Contract("_, _ -> new")
    public static @NotNull PlantopiaNoiseFilter below(PlantopiaNoiseProvider noiseProvider, float noiseLevel) {
        return below(noiseProvider, noiseLevel, 0);
    }

    @Contract("_, _, _ -> new")
    public static @NotNull PlantopiaNoiseFilter below(PlantopiaNoiseProvider noiseProvider, float noiseLevel, float erosion) {
        return below(noiseProvider, noiseLevel, getErosionLevel(noiseLevel, erosion));
    }

    @Contract("_, _, _ -> new")
    public static @NotNull PlantopiaNoiseFilter below(PlantopiaNoiseProvider noiseProvider, float noiseLevel, FloatProvider erosionLevel) {
        return new PlantopiaNoiseFilter(noiseProvider, PlantopiaThresholdType.BELOW, noiseLevel, erosionLevel);
    }

    private static @NotNull FloatProvider getErosionLevel(float noiseLevel, float erosion) {
        erosion = Math.abs(erosion);

        if(erosion == 0.0F) return ConstantFloat.of(noiseLevel);

        float minErosionLevel = Math.max(-1.0F, noiseLevel - erosion);
        float maxErosionLevel = Math.min(1.0F, noiseLevel + erosion);

        return UniformFloat.of(
            new BigDecimal(minErosionLevel).setScale(4, RoundingMode.HALF_UP).floatValue(),
            new BigDecimal(maxErosionLevel).setScale(4, RoundingMode.HALF_UP).floatValue()
        );
    }

    @Override
    public boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
        double noiseValue = noiseProvider.getValue(pos);
        float minErosionLevel = erosionLevel.getMinValue();
        float maxErosionLevel = erosionLevel.getMaxValue();

        if(activationType == PlantopiaThresholdType.BELOW) {
            if(noiseValue < noiseLevel) {
                if(noiseLevel == minErosionLevel) return true;
                return !(noiseValue >= minErosionLevel) || !random.nextBoolean();
            } else {
                if(noiseLevel == maxErosionLevel) return false;
                return noiseValue < maxErosionLevel && random.nextBoolean();
            }
        }

        if(activationType == PlantopiaThresholdType.ABOVE) {
            if(noiseValue >= noiseLevel) {
                if(noiseLevel == maxErosionLevel) return true;
                return !(noiseValue < maxErosionLevel) || !random.nextBoolean();
            } else {
                if(noiseLevel == minErosionLevel) return false;
                return noiseValue >= minErosionLevel && random.nextBoolean();
            }
        }

        return false;
    }

    @Override
    public @NotNull PlacementModifierType<?> type() {
        return PlantopiaPlacementModifierTypes.NOISE_FILTER.get();
    }
}
