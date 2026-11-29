package by.langvest.plantopia.worldgen.noise.special;

import by.langvest.plantopia.worldgen.noise.PlantopiaNoiseProviderType;
import by.langvest.plantopia.worldgen.noise.PlantopiaNoiseProviderTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public class PlantopiaBiomeNoise extends PlantopiaSimpleNoise {
    public static final Codec<PlantopiaBiomeNoise> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        Codec.DOUBLE.fieldOf("scale").forGetter(it -> it.scale),
        Codec.INT.fieldOf("x_offset").forGetter(it -> it.xOffset),
        Codec.INT.fieldOf("z_offset").forGetter(it -> it.zOffset)
    ).apply(instance, PlantopiaBiomeNoise::new));

    private PlantopiaBiomeNoise(double scale, int xOffset, int zOffset) {
        super(scale, xOffset, zOffset);
    }

    @Contract(value = "_, _, _ -> new", pure = true)
    public static @NotNull PlantopiaBiomeNoise of(double scale, int offsetX, int offsetZ) {
        return new PlantopiaBiomeNoise(scale, offsetX, offsetZ);
    }

    @Override
    protected PlantopiaNoiseProviderType<?> type() {
        return PlantopiaNoiseProviderTypes.BIOME_NOISE.get();
    }

    @Override
    public double getValue(double x, double z) {
        double noiseX = (x / 200 / scale) + xOffset;
        double noiseZ = (z / 200 / scale) + zOffset;
        return NOISE.getValue(noiseX, noiseZ, false);
    }
}
