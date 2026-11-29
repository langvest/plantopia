package by.langvest.plantopia.worldgen.noise.special;

import by.langvest.plantopia.worldgen.noise.PlantopiaNoiseProviderType;
import by.langvest.plantopia.worldgen.noise.PlantopiaNoiseProviderTypes;
import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.synth.PerlinSimplexNoise;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public class PlantopiaSimpleNoise extends PlantopiaNoiseProvider {
    public static final Codec<PlantopiaSimpleNoise> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        Codec.DOUBLE.fieldOf("scale").forGetter(it -> it.scale),
        Codec.INT.fieldOf("x_offset").forGetter(it -> it.xOffset),
        Codec.INT.fieldOf("z_offset").forGetter(it -> it.zOffset)
    ).apply(instance, PlantopiaSimpleNoise::new));

    public static final PerlinSimplexNoise NOISE = new PerlinSimplexNoise(new WorldgenRandom(new LegacyRandomSource(2345L)), ImmutableList.of(0));

    protected final double scale;
    protected final int xOffset;
    protected final int zOffset;

    protected PlantopiaSimpleNoise(double scale, int xOffset, int zOffset) {
        this.scale = scale;
        this.xOffset = xOffset;
        this.zOffset = zOffset;
    }

    @Contract(value = "_, _, _ -> new", pure = true)
    public static @NotNull PlantopiaSimpleNoise of(double scale, int offsetX, int offsetZ) {
        return new PlantopiaSimpleNoise(scale, offsetX, offsetZ);
    }

    public double getScale() {
        return scale;
    }

    public int getXOffset() {
        return xOffset;
    }

    public int getZOffset() {
        return zOffset;
    }

    @Override
    protected PlantopiaNoiseProviderType<?> type() {
        return PlantopiaNoiseProviderTypes.SIMPLE_NOISE.get();
    }

    @Override
    public double getValue(double x, double z) {
        double noiseX = (x / scale) + xOffset;
        double noiseZ = (z / scale) + zOffset;
        return NOISE.getValue(noiseX, noiseZ, false);
    }
}
