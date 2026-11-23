package by.langvest.plantopia.worldgen.feature.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public record PlantopiaVegetationPatchConfiguration(
    BlockPredicate allowedGroundPlacement,
    BlockStateProvider groundProvider,
    float vegetationChance,
    BlockPredicate allowedVegetationPlacement,
    Holder<PlacedFeature> vegetationFeature,
    CaveSurface surface,
    IntProvider depth,
    IntProvider bonusDepth,
    IntProvider xzSpread,
    IntProvider ySpread,
    float extraEdgeColumnChance
) implements FeatureConfiguration {
    public static final Codec<PlantopiaVegetationPatchConfiguration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        BlockPredicate.CODEC.fieldOf("allowed_ground_placement").forGetter(PlantopiaVegetationPatchConfiguration::allowedGroundPlacement),
        BlockStateProvider.CODEC.fieldOf("ground_provider").forGetter(PlantopiaVegetationPatchConfiguration::groundProvider),
        Codec.floatRange(0.0F, 1.0F).fieldOf("vegetation_chance").forGetter(PlantopiaVegetationPatchConfiguration::vegetationChance),
        BlockPredicate.CODEC.fieldOf("allowed_vegetation_placement").forGetter(PlantopiaVegetationPatchConfiguration::allowedVegetationPlacement),
        PlacedFeature.CODEC.fieldOf("vegetation_feature").forGetter(PlantopiaVegetationPatchConfiguration::vegetationFeature),
        CaveSurface.CODEC.fieldOf("surface").forGetter(PlantopiaVegetationPatchConfiguration::surface),
        IntProvider.codec(0, 128).fieldOf("depth").forGetter(PlantopiaVegetationPatchConfiguration::depth),
        IntProvider.codec(0, 128).fieldOf("bonus_depth").forGetter(PlantopiaVegetationPatchConfiguration::bonusDepth),
        IntProvider.codec(0, 128).fieldOf("xz_spread").forGetter(PlantopiaVegetationPatchConfiguration::xzSpread),
        IntProvider.codec(0, 128).fieldOf("y_spread").forGetter(PlantopiaVegetationPatchConfiguration::ySpread),
        Codec.floatRange(0.0F, 1.0F).fieldOf("extra_edge_column_chance").forGetter(PlantopiaVegetationPatchConfiguration::extraEdgeColumnChance)
    ).apply(instance, PlantopiaVegetationPatchConfiguration::new));
}
