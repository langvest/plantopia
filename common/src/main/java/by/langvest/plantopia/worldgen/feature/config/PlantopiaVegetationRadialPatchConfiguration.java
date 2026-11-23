package by.langvest.plantopia.worldgen.feature.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public record PlantopiaVegetationRadialPatchConfiguration(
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
    FloatProvider fading
) implements FeatureConfiguration {
    public static final Codec<PlantopiaVegetationRadialPatchConfiguration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        BlockPredicate.CODEC.fieldOf("allowed_ground_placement").forGetter(PlantopiaVegetationRadialPatchConfiguration::allowedGroundPlacement),
        BlockStateProvider.CODEC.fieldOf("ground_provider").forGetter(PlantopiaVegetationRadialPatchConfiguration::groundProvider),
        Codec.floatRange(0.0F, 1.0F).fieldOf("vegetation_chance").forGetter(PlantopiaVegetationRadialPatchConfiguration::vegetationChance),
        BlockPredicate.CODEC.fieldOf("allowed_vegetation_placement").forGetter(PlantopiaVegetationRadialPatchConfiguration::allowedVegetationPlacement),
        PlacedFeature.CODEC.fieldOf("vegetation_feature").forGetter(PlantopiaVegetationRadialPatchConfiguration::vegetationFeature),
        CaveSurface.CODEC.fieldOf("surface").forGetter(PlantopiaVegetationRadialPatchConfiguration::surface),
        IntProvider.codec(0, 128).fieldOf("depth").forGetter(PlantopiaVegetationRadialPatchConfiguration::depth),
        IntProvider.codec(0, 128).fieldOf("bonus_depth").forGetter(PlantopiaVegetationRadialPatchConfiguration::bonusDepth),
        IntProvider.codec(0, 128).fieldOf("xz_spread").forGetter(PlantopiaVegetationRadialPatchConfiguration::xzSpread),
        IntProvider.codec(0, 128).fieldOf("y_spread").forGetter(PlantopiaVegetationRadialPatchConfiguration::ySpread),
        FloatProvider.codec(0.0F, 10.0F).fieldOf("fading").forGetter(PlantopiaVegetationRadialPatchConfiguration::fading)
    ).apply(instance, PlantopiaVegetationRadialPatchConfiguration::new));
}