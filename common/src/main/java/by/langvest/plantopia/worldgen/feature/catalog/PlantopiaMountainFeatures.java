package by.langvest.plantopia.worldgen.feature.catalog;

import by.langvest.plantopia.worldgen.biome.catalog.PlantopiaBiomes;
import by.langvest.plantopia.worldgen.feature.PlantopiaFeatureDeclaration;
import by.langvest.plantopia.worldgen.feature.config.PlantopiaVegetationRadialPatchConfiguration;
import by.langvest.toolkit.collection.catalog.Catalog;
import net.minecraft.core.BlockPos;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import org.jetbrains.annotations.NotNull;

import static by.langvest.plantopia.util.PlantopiaDictionary.PATCH;
import static by.langvest.plantopia.util.PlantopiaDictionary.VEGETATION;
import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.compileNameFrom;
import static by.langvest.plantopia.worldgen.feature.PlantopiaFeatureUtils.*;
import static by.langvest.plantopia.worldgen.util.PlantopiaProviderUtils.weightedProvider;

public interface PlantopiaMountainFeatures {
    Catalog<ResourceKey<ConfiguredFeature<?, ?>>, PlantopiaFeatureDeclaration> DECLARATION = Catalog.newCatalog();

    static @NotNull ResourceKey<ConfiguredFeature<?, ?>> declareFeature(String name, PlantopiaFeatureDeclaration.@NotNull Builder builder) {
        return DECLARATION.add(createKey(name), builder.build()).getKey();
    }

    ResourceKey<ConfiguredFeature<?, ?>> MOSSY_CRAG_VEGETATION = declareFeature(
        compileNameFrom(PlantopiaBiomes.MOSSY_CRAG, "moss", VEGETATION),
        PlantopiaFeatureDeclaration.builder()
            .feature(naturalBlock(context ->
                weightedConfig(states -> states
                    .add(Blocks.MOSS_CARPET.defaultBlockState(), 8)
                    .add(Blocks.GRASS.defaultBlockState(), 5)
                    .add(Blocks.TALL_GRASS.defaultBlockState(), 1)
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> MOSSY_CRAG_MOSS_PATCH = declareFeature(
        compileNameFrom(PlantopiaBiomes.MOSSY_CRAG, "moss", PATCH),
        PlantopiaFeatureDeclaration.builder()
            .feature(vegetationRadialPatch(context ->
                new PlantopiaVegetationRadialPatchConfiguration(
                    BlockPredicate.anyOf(
                        BlockPredicate.matchesTag(BlockTags.BASE_STONE_OVERWORLD),
                        BlockPredicate.matchesBlocks(Blocks.COBBLESTONE, Blocks.GRAVEL)
                    ),
                    weightedProvider(states -> states
                        .add(Blocks.MOSS_BLOCK.defaultBlockState(), 3)
                        .add(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 2)
                    ),
                    0.8F, // vegetationChance
                    BlockPredicate.ONLY_IN_AIR_PREDICATE,
                    PlacementUtils.inlinePlaced(
                        lookupFeatures(context).getOrThrow(MOSSY_CRAG_VEGETATION)
                    ),
                    CaveSurface.FLOOR,
                    ConstantInt.of(1), // depth
                    ClampedInt.of(UniformInt.of(-5, 1), 0, 1), // bonusDepth
                    UniformInt.of(3, 6), // xzSpread
                    ConstantInt.of(3), // ySpread
                    ConstantFloat.of(0.2F) // fading
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> MOSSY_CRAG_COBBLESTONE_SPLATTER = declareFeature(
        compileNameFrom(PlantopiaBiomes.MOSSY_CRAG, Blocks.COBBLESTONE, "splatter"),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(48, 6, 3, PlacementUtils.filtered(
                    Feature.SIMPLE_BLOCK,
                    simpleConfig(Blocks.COBBLESTONE),
                    BlockPredicate.allOf(
                        BlockPredicate.matchesBlocks(Blocks.STONE),
                        BlockPredicate.anyOf(
                            BlockPredicate.not(BlockPredicate.solid(BlockPos.ZERO.north())),
                            BlockPredicate.not(BlockPredicate.solid(BlockPos.ZERO.south())),
                            BlockPredicate.not(BlockPredicate.solid(BlockPos.ZERO.east())),
                            BlockPredicate.not(BlockPredicate.solid(BlockPos.ZERO.west())),
                            BlockPredicate.not(BlockPredicate.solid(BlockPos.ZERO.above())),
                            BlockPredicate.not(BlockPredicate.solid(BlockPos.ZERO.below()))
                        )
                    )
                ))
            ))
    );
}
