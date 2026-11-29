package by.langvest.plantopia.worldgen.feature.config;

import by.langvest.plantopia.worldgen.noise.special.PlantopiaNoiseProvider;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record PlantopiaPrairieGrassConfiguration(
    PlantopiaNoiseProvider noiseProvider,
    float aboveNoiseLevel,
    float belowNoiseLevel,
    float chance,
    BlockPredicate allowedPlacement,
    BlockStateProvider aboveProvider,
    BlockStateProvider belowProvider,
    HolderSet<Biome> allowedBiomes
) implements FeatureConfiguration {
    public static final Codec<PlantopiaPrairieGrassConfiguration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        PlantopiaNoiseProvider.CODEC.fieldOf("noise_provider").forGetter(PlantopiaPrairieGrassConfiguration::noiseProvider),
        Codec.FLOAT.fieldOf("above_noise_level").forGetter(PlantopiaPrairieGrassConfiguration::aboveNoiseLevel),
        Codec.FLOAT.fieldOf("below_noise_level").forGetter(PlantopiaPrairieGrassConfiguration::belowNoiseLevel),
        Codec.floatRange(0.0F, 1.0F).fieldOf("chance").forGetter(PlantopiaPrairieGrassConfiguration::chance),
        BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(PlantopiaPrairieGrassConfiguration::allowedPlacement),
        BlockStateProvider.CODEC.fieldOf("above_provider").forGetter(PlantopiaPrairieGrassConfiguration::aboveProvider),
        BlockStateProvider.CODEC.fieldOf("below_provider").forGetter(PlantopiaPrairieGrassConfiguration::belowProvider),
        Biome.LIST_CODEC.fieldOf("allowed_biomes").forGetter(PlantopiaPrairieGrassConfiguration::allowedBiomes)
    ).apply(instance, PlantopiaPrairieGrassConfiguration::new));
}
