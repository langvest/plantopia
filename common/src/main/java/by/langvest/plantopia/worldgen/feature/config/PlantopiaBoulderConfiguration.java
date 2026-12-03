package by.langvest.plantopia.worldgen.feature.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

import java.util.Optional;

public record PlantopiaBoulderConfiguration(
    IntProvider offset,
    IntProvider height,
    IntProvider width,
    IntProvider limit,
    float childChance,
    float falloffChance,
    IntProvider falloffStep,
    BlockStateProvider materialProvider,
    BlockPredicate allowedPlacement,
    Optional<BlockStateProvider> coverageProvider,
    Optional<BlockPredicate> coverageCondition
) implements FeatureConfiguration {
    public static final Codec<PlantopiaBoulderConfiguration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        IntProvider.CODEC.fieldOf("offset").forGetter(PlantopiaBoulderConfiguration::offset),
        IntProvider.POSITIVE_CODEC.fieldOf("height").forGetter(PlantopiaBoulderConfiguration::height),
        IntProvider.POSITIVE_CODEC.fieldOf("width").forGetter(PlantopiaBoulderConfiguration::width),
        IntProvider.POSITIVE_CODEC.fieldOf("limit").forGetter(PlantopiaBoulderConfiguration::limit),
        ExtraCodecs.POSITIVE_FLOAT.fieldOf("child_chance").forGetter(PlantopiaBoulderConfiguration::childChance),
        ExtraCodecs.POSITIVE_FLOAT.fieldOf("falloff_chance").forGetter(PlantopiaBoulderConfiguration::falloffChance),
        IntProvider.POSITIVE_CODEC.fieldOf("falloff_step").forGetter(PlantopiaBoulderConfiguration::falloffStep),
        BlockStateProvider.CODEC.fieldOf("material_provider").forGetter(PlantopiaBoulderConfiguration::materialProvider),
        BlockPredicate.CODEC.fieldOf("allowed_placement").forGetter(PlantopiaBoulderConfiguration::allowedPlacement),
        BlockStateProvider.CODEC.optionalFieldOf("coverage_provider").forGetter(PlantopiaBoulderConfiguration::coverageProvider),
        BlockPredicate.CODEC.optionalFieldOf("coverage_condition").forGetter(PlantopiaBoulderConfiguration::coverageCondition)
    ).apply(instance, PlantopiaBoulderConfiguration::new));
}
