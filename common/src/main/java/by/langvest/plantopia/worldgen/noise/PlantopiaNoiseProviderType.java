package by.langvest.plantopia.worldgen.noise;

import by.langvest.plantopia.worldgen.noise.special.PlantopiaNoiseProvider;
import com.mojang.serialization.Codec;

public record PlantopiaNoiseProviderType<P extends PlantopiaNoiseProvider>(Codec<P> codec) {}
