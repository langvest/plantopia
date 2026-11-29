package by.langvest.plantopia.worldgen.placement.special;

import by.langvest.plantopia.worldgen.noise.special.PlantopiaNoiseProvider;
import by.langvest.plantopia.worldgen.util.PlantopiaThresholdType;
import by.langvest.plantopia.worldgen.placement.PlantopiaPlacementModifierTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraft.world.level.levelgen.placement.RepeatingPlacement;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class PlantopiaNoiseCountPlacement extends RepeatingPlacement {
    public static final Codec<PlantopiaNoiseCountPlacement> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        PlantopiaNoiseProvider.CODEC.fieldOf("noise_provider").forGetter(it -> it.noiseProvider),
        PlantopiaThresholdType.CODEC.fieldOf("activation_type").forGetter(it -> it.activationType),
        Codec.FLOAT.fieldOf("noise_level").forGetter(it -> it.noiseLevel),
        IntProvider.codec(0, 256).fieldOf("active_count").forGetter(it -> it.activeCount),
        IntProvider.codec(0, 256).fieldOf("passive_count").forGetter(it -> it.passiveCount)
    ).apply(instance, PlantopiaNoiseCountPlacement::new));

    private final PlantopiaNoiseProvider noiseProvider;
    private final PlantopiaThresholdType activationType;
    private final float noiseLevel;
    private final IntProvider activeCount;
    private final IntProvider passiveCount;

    private PlantopiaNoiseCountPlacement(PlantopiaNoiseProvider noiseProvider, PlantopiaThresholdType activationType, float noiseLevel, IntProvider activeCount, IntProvider passiveCount) {
        this.noiseProvider = noiseProvider;
        this.activationType = activationType;
        this.noiseLevel = noiseLevel;
        this.activeCount = activeCount;
        this.passiveCount = passiveCount;
    }

    @Contract("_, _, _ -> new")
    public static @NotNull PlantopiaNoiseCountPlacement below(PlantopiaNoiseProvider noiseProvider, float noiseLevel, int count) {
        return below(noiseProvider, noiseLevel, count, 0);
    }

    @Contract("_, _, _ -> new")
    public static @NotNull PlantopiaNoiseCountPlacement below(PlantopiaNoiseProvider noiseProvider, float noiseLevel, IntProvider count) {
        return below(noiseProvider, noiseLevel, count, ConstantInt.of(0));
    }

    @Contract("_, _, _, _ -> new")
    public static @NotNull PlantopiaNoiseCountPlacement below(PlantopiaNoiseProvider noiseProvider, float noiseLevel, int activeCount, int passiveCount) {
        return below(noiseProvider, noiseLevel, ConstantInt.of(activeCount), ConstantInt.of(passiveCount));
    }

    @Contract("_, _, _, _ -> new")
    public static @NotNull PlantopiaNoiseCountPlacement below(PlantopiaNoiseProvider noiseProvider, float noiseLevel, IntProvider activeCount, IntProvider passiveCount) {
        return new PlantopiaNoiseCountPlacement(noiseProvider, PlantopiaThresholdType.BELOW, noiseLevel, activeCount, passiveCount);
    }

    @Contract("_, _, _ -> new")
    public static @NotNull PlantopiaNoiseCountPlacement above(PlantopiaNoiseProvider noiseProvider, float noiseLevel, int count) {
        return above(noiseProvider, noiseLevel, count, 0);
    }

    @Contract("_, _, _ -> new")
    public static @NotNull PlantopiaNoiseCountPlacement above(PlantopiaNoiseProvider noiseProvider, float noiseLevel, IntProvider count) {
        return above(noiseProvider, noiseLevel, count, ConstantInt.of(0));
    }

    @Contract("_, _, _, _ -> new")
    public static @NotNull PlantopiaNoiseCountPlacement above(PlantopiaNoiseProvider noiseProvider, float noiseLevel, int activeCount, int passiveCount) {
        return above(noiseProvider, noiseLevel, ConstantInt.of(activeCount), ConstantInt.of(passiveCount));
    }

    @Contract("_, _, _, _ -> new")
    public static @NotNull PlantopiaNoiseCountPlacement above(PlantopiaNoiseProvider noiseProvider, float noiseLevel, IntProvider activeCount, IntProvider passiveCount) {
        return new PlantopiaNoiseCountPlacement(noiseProvider, PlantopiaThresholdType.ABOVE, noiseLevel, activeCount, passiveCount);
    }

    @Override
    protected int count(RandomSource random, BlockPos pos) {
        return shouldActivateChunk(pos) ? activeCount.sample(random) : passiveCount.sample(random);
    }

    private boolean shouldActivateChunk(BlockPos chunkPos) {
        int x = chunkPos.getX();
        int z = chunkPos.getZ();

        return shouldActivatePos(x, z)
            || shouldActivatePos(x + 8, z + 8)
            || shouldActivatePos(x + 15, z)
            || shouldActivatePos(x, z + 15)
            || shouldActivatePos(x + 15, z + 15);
    }

    private boolean shouldActivatePos(int x, int z) {
        double noiseValue = noiseProvider.getValue(x, z);

        if (activationType == PlantopiaThresholdType.BELOW) {
            return noiseValue < noiseLevel;
        } else {
            return noiseValue >= noiseLevel;
        }
    }

    @Override
    public @NotNull PlacementModifierType<?> type() {
        return PlantopiaPlacementModifierTypes.NOISE_COUNT.get();
    }
}
