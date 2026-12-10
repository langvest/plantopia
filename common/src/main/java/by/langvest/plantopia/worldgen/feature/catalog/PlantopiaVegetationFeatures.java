package by.langvest.plantopia.worldgen.feature.catalog;

import by.langvest.plantopia.block.PlantopiaBlocks;
import by.langvest.plantopia.block.special.PlantopiaAzollaBlock;
import by.langvest.plantopia.block.special.PlantopiaCloverBlock;
import by.langvest.plantopia.meta.object.PlantopiaBlockMeta;
import by.langvest.plantopia.tag.PlantopiaBiomeTags;
import by.langvest.plantopia.tag.PlantopiaBlockTags;
import by.langvest.plantopia.util.PlantopiaIntegerPropertyHolder;
import by.langvest.plantopia.worldgen.biome.catalog.PlantopiaBiomes;
import by.langvest.plantopia.worldgen.feature.PlantopiaFeatureDeclaration;
import by.langvest.plantopia.worldgen.feature.PlantopiaFeatureTypes;
import by.langvest.plantopia.worldgen.feature.blockplacer.PlantopiaBlockPlacer;
import by.langvest.plantopia.worldgen.feature.blockplacer.PlantopiaGradientBlockPlacer;
import by.langvest.plantopia.worldgen.feature.blockplacer.PlantopiaSimpleBlockPlacer;
import by.langvest.plantopia.worldgen.feature.config.*;
import by.langvest.plantopia.worldgen.noise.special.PlantopiaBiomeNoise;
import by.langvest.plantopia.worldgen.noise.special.PlantopiaMultiNoise;
import by.langvest.plantopia.worldgen.util.PlantopiaThresholdType;
import by.langvest.toolkit.collection.catalog.Catalog;
import com.google.common.collect.Lists;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.InclusiveRange;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SeaPickleBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.RandomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.DualNoiseProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.NoiseThresholdProvider;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

import static by.langvest.plantopia.util.PlantopiaDictionary.*;
import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.compileNameFrom;
import static by.langvest.plantopia.worldgen.feature.PlantopiaFeatureUtils.*;
import static by.langvest.plantopia.worldgen.util.PlantopiaProviderUtils.*;

/**
 * @see net.minecraft.data.worldgen.features.VegetationFeatures
 */
public interface PlantopiaVegetationFeatures {
    Catalog<ResourceKey<ConfiguredFeature<?, ?>>, PlantopiaFeatureDeclaration> DECLARATION = Catalog.newCatalog();

    static @NotNull ResourceKey<ConfiguredFeature<?, ?>> declareFeature(String name, PlantopiaFeatureDeclaration.@NotNull Builder builder) {
        return DECLARATION.add(createKey(name), builder.build()).getKey();
    }

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_TOADSTOOL = declareFeature(
        patchNameOf(PlantopiaBlocks.TOADSTOOL),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                FeatureUtils.simpleRandomPatchConfiguration(
                    72,
                    PlacementUtils.filtered(
                        PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                        simpleConfig(PlantopiaBlocks.TOADSTOOL.get()),
                        BlockPredicate.allOf(
                            BlockPredicate.ONLY_IN_AIR_PREDICATE,
                            BlockPredicate.matchesTag(BlockPos.ZERO.below(), PlantopiaBlockTags.TOADSTOOL_CAN_GENERATE_ON)
                        )
                    )
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_PORTOBELLO = declareFeature(
        patchNameOf(PlantopiaBlocks.PORTOBELLO),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                FeatureUtils.simplePatchConfiguration(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(PlantopiaBlocks.PORTOBELLO.get())
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_CHANTERELLE = declareFeature(
        patchNameOf(PlantopiaBlocks.CHANTERELLE),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                FeatureUtils.simplePatchConfiguration(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(PlantopiaBlocks.CHANTERELLE.get())
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> SINGLE_HOGWEED = declareFeature(
        singleNameOf(PlantopiaBlocks.HOGWEED),
        PlantopiaFeatureDeclaration.builder()
            .feature(naturalBlock(context ->
                simpleConfig(PlantopiaBlocks.HOGWEED.get())
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> HOGWEED_COLONY = declareFeature(
        compileNameFrom(PlantopiaBlocks.HOGWEED, COLONY),
        PlantopiaFeatureDeclaration.builder()
            .feature(configuredFeature(PlantopiaFeatureTypes.HOGWEED_COLONY))
    );

    ResourceKey<ConfiguredFeature<?, ?>> SEA_MOSS_VEGETATION = declareFeature(
        compileNameFrom(PlantopiaBlockMeta.MetaType.SEA_MOSS, VEGETATION),
        PlantopiaFeatureDeclaration.builder()
            .feature(naturalBlock(context ->
                weightedConfig(states -> {
                    states.add(PlantopiaBlocks.SEA_MOSS_CARPET.get().defaultBlockState(), 25);
                    states.add(Blocks.SEAGRASS.defaultBlockState(), 50);
                    states.add(Blocks.TALL_SEAGRASS.defaultBlockState(), 10);

                    SeaPickleBlock.PICKLES.getPossibleValues().forEach(pickles ->
                        states.add(Blocks.SEA_PICKLE.defaultBlockState().setValue(SeaPickleBlock.PICKLES, pickles), 1)
                    );

                    return states;
                })
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> SEA_MOSS_PATCH_BONEMEAL = declareFeature(
        compileNameFrom(PlantopiaBlockMeta.MetaType.SEA_MOSS, PATCH, BONEMEAL),
        PlantopiaFeatureDeclaration.builder()
            .feature(vegetationPatch(context ->
                new PlantopiaVegetationPatchConfiguration(
                    BlockPredicate.matchesTag(PlantopiaBlockTags.SEA_MOSS_REPLACEABLE),
                    simpleProvider(PlantopiaBlocks.SEA_MOSS_BLOCK.get()),
                    0.6F, // vegetationChance
                    BlockPredicate.anyOf(
                        BlockPredicate.matchesFluids(Fluids.WATER),
                        BlockPredicate.matchesBlocks(Blocks.WATER)
                    ),
                    PlacementUtils.inlinePlaced(
                        lookupFeatures(context).getOrThrow(SEA_MOSS_VEGETATION)
                    ),
                    CaveSurface.FLOOR,
                    ConstantInt.of(1), // depth
                    ConstantInt.of(0), // bonusDepth
                    UniformInt.of(2, 3), // xzSpread
                    ConstantInt.of(5), // ySpread
                    0.75F
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_TINY_CACTUS_ON_SAND = declareFeature(
        compileNameFrom(PATCH, PlantopiaBlocks.TINY_CACTUS, ON_SAND),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(8, 6, 2, PlacementUtils.filtered(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    weightedConfig(states -> states
                        .add(PlantopiaBlocks.TINY_CACTUS.get().defaultBlockState(), 5)
                        .add(PlantopiaBlocks.FLOWERING_TINY_CACTUS.get().defaultBlockState(), 2)
                    ),
                    ON_SAND_PREDICATE
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_CHICORY = declareFeature(
        patchNameOf(PlantopiaBlocks.CHICORY),
        PlantopiaFeatureDeclaration.builder()
            .feature(limitedRandomPatch(context ->
                new PlantopiaLimitedRandomPatchConfiguration(
                    ConstantInt.of(8),
                    ClampedInt.of(UniformInt.of(2, 4), 3, 4),
                    ConstantInt.of(3),
                    ConstantInt.of(2),
                    PlacementUtils.filtered(
                        PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                        simpleConfig(PlantopiaBlocks.CHICORY.get()),
                        GRASS_PLANT_PREDICATE
                    )
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_FLUFFY_GRASS = declareFeature(
        patchNameOf(PlantopiaBlocks.FLUFFY_GRASS),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(
                    116,
                    5,
                    3,
                    PlacementUtils.filtered(
                        PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                        weightedConfig(states -> states
                            .add(PlantopiaBlocks.FLUFFY_GRASS.get().defaultBlockState(), 1)
                            .add(PlantopiaBlocks.TALL_FLUFFY_GRASS.get().defaultBlockState(), 1)
                        ),
                        GRASS_PLANT_PREDICATE
                    )
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_SPIKY_GRASS = declareFeature(
        patchNameOf(PlantopiaBlocks.SPIKY_GRASS),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(
                    116,
                    5,
                    3,
                    PlacementUtils.filtered(
                        PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                        weightedConfig(states -> states
                            .add(PlantopiaBlocks.SPIKY_GRASS.get().defaultBlockState(), 1)
                            .add(PlantopiaBlocks.TALL_SPIKY_GRASS.get().defaultBlockState(), 1)
                        ),
                        GRASS_PLANT_PREDICATE
                    )
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_TANSY = declareFeature(
        patchNameOf(PlantopiaBlocks.TANSY),
        PlantopiaFeatureDeclaration.builder()
            .feature(limitedRandomPatch(context ->
                new PlantopiaLimitedRandomPatchConfiguration(
                    UniformInt.of(10, 14),
                    ConstantInt.of(6),
                    ConstantInt.of(2),
                    ConstantInt.of(1),
                    PlacementUtils.filtered(
                        PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                        simpleConfig(PlantopiaBlocks.TANSY.get()),
                        GRASS_PLANT_PREDICATE
                    )
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_CARROTWEED = declareFeature(
        patchNameOf(PlantopiaBlocks.CARROTWEED),
        PlantopiaFeatureDeclaration.builder()
            .feature(limitedRandomPatch(context ->
                new PlantopiaLimitedRandomPatchConfiguration(
                    UniformInt.of(10, 14),
                    ConstantInt.of(6),
                    ConstantInt.of(2),
                    ConstantInt.of(1),
                    PlacementUtils.filtered(
                        PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                        simpleConfig(PlantopiaBlocks.CARROTWEED.get()),
                        GRASS_PLANT_PREDICATE
                    )
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_CARROTWEED_MOUNTAIN = declareFeature(
        compileNameFrom(patchNameOf(PlantopiaBlocks.CARROTWEED), MOUNTAIN),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(54, 5, 3, PlacementUtils.filtered(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    weightedConfig(states -> states
                        .add(PlantopiaBlocks.CARROTWEED.get().defaultBlockState(), 10)
                        .add(Blocks.TALL_GRASS.defaultBlockState(), 2)
                        .add(Blocks.GRASS.defaultBlockState(), 1)
                    ),
                    BlockPredicate.allOf(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        BlockPredicate.solid(BlockPos.ZERO.below())
                    )
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_FIREWEED_MOUNTAIN = declareFeature(
        compileNameFrom(PATCH, PlantopiaBlocks.FIREWEED, MOUNTAIN),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(60, 5, 3, PlacementUtils.filtered(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    weightedConfig(states -> states
                        .add(PlantopiaBlocks.FIREWEED.get().defaultBlockState(), 10)
                        .add(Blocks.TALL_GRASS.defaultBlockState(), 2)
                        .add(Blocks.GRASS.defaultBlockState(), 1)
                    ),
                    GRASS_PLANT_PREDICATE
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_FERN = declareFeature(
        patchNameOf(Blocks.FERN),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(32, 6, 2, PlacementUtils.filtered(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(Blocks.FERN),
                    GRASS_PLANT_PREDICATE
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_GIANT_GRASS = declareFeature(
        patchNameOf(PlantopiaBlocks.GIANT_GRASS),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                FeatureUtils.simplePatchConfiguration(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    weightedConfig(states -> states
                        .add(PlantopiaBlocks.GIANT_GRASS.get().defaultBlockState(), 2)
                        .add(Blocks.TALL_GRASS.defaultBlockState(), 5)
                    )
                )))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_AZURE_BLUET = declareFeature(
        patchNameOf(Blocks.AZURE_BLUET),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                FeatureUtils.simpleRandomPatchConfiguration(
                    46,
                    PlacementUtils.onlyWhenEmpty(
                        PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                        simpleConfig(Blocks.AZURE_BLUET)
                    )
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_REED = declareFeature(
        patchNameOf(PlantopiaBlocks.REED),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(24, 3, 1, PlacementUtils.filtered(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(PlantopiaBlocks.REED.get()),
                    WATER_PlANT_PREDICATE
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_CATTAIL = declareFeature(
        patchNameOf(PlantopiaBlocks.CATTAIL),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(84, 5, 1, PlacementUtils.filtered(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    weightedConfig(states -> states
                        .add(PlantopiaBlocks.CATTAIL.get().defaultBlockState(), 4)
                        .add(PlantopiaBlocks.SWEET_FLAG.get().defaultBlockState(), 1)
                    ),
                    WATER_PlANT_PREDICATE
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_SEDGE = declareFeature(
        patchNameOf(PlantopiaBlocks.SEDGE),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(112, 6, 1, PlacementUtils.filtered(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    weightedConfig(states -> states
                        .add(PlantopiaBlocks.SEDGE.get().defaultBlockState(), 4)
                        .add(PlantopiaBlocks.SWEET_FLAG.get().defaultBlockState(), 1)
                    ),
                    WATER_PlANT_PREDICATE
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_SWEET_FLAG = declareFeature(
        patchNameOf(PlantopiaBlocks.SWEET_FLAG),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(84, 5, 1, PlacementUtils.filtered(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(PlantopiaBlocks.SWEET_FLAG.get()),
                    WATER_PlANT_PREDICATE
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_DUNE_GRASS = declareFeature(
        patchNameOf(PlantopiaBlocks.DUNE_GRASS),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(64, 3, 2, PlacementUtils.filtered(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    weightedConfig(states -> states
                        .add(PlantopiaBlocks.DUNE_GRASS.get().defaultBlockState(), 5)
                        .add(PlantopiaBlocks.TALL_DUNE_GRASS.get().defaultBlockState(), 2)
                    ),
                    ON_SAND_PREDICATE
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_SNOWDROP = declareFeature(
        patchNameOf(PlantopiaBlocks.SNOWDROP),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(86, 7, 3, PlacementUtils.filtered(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(PlantopiaBlocks.SNOWDROP.get()),
                    BlockPredicate.matchesBlocks(Blocks.AIR, Blocks.GRASS)
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_ORANGE_WILDFLOWERS = declareFeature(
        patchNameOf(PlantopiaBlocks.ORANGE_WILDFLOWERS),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(48, 6, 2, PlacementUtils.onlyWhenEmpty(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(PlantopiaBlocks.ORANGE_WILDFLOWERS.get())
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_WHITE_WILDFLOWERS = declareFeature(
        patchNameOf(PlantopiaBlocks.WHITE_WILDFLOWERS),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(32, 6, 2, PlacementUtils.onlyWhenEmpty(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(PlantopiaBlocks.WHITE_WILDFLOWERS.get())
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_VIOLET = declareFeature(
        patchNameOf(PlantopiaBlocks.VIOLET),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(22, 4, 2, PlacementUtils.onlyWhenEmpty(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(PlantopiaBlocks.VIOLET.get())
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> FLOWER_LAVENDER_FIELDS = declareFeature(
        compileNameFrom(FLOWER, PlantopiaBiomes.LAVENDER_FIELDS),
        PlantopiaFeatureDeclaration.builder()
            .feature(flower(context ->
                new RandomPatchConfiguration(42, 3, 2, PlacementUtils.onlyWhenEmpty(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(PlantopiaBlocks.LAVENDER.get())
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> FLOWER_POPPY_FIELDS = declareFeature(
        compileNameFrom(FLOWER, PlantopiaBiomes.POPPY_FIELDS),
        PlantopiaFeatureDeclaration.builder()
            .feature(flower(context ->
                new RandomPatchConfiguration(42, 3, 2, PlacementUtils.onlyWhenEmpty(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    weightedConfig(states -> states
                        .add(Blocks.POPPY.defaultBlockState(), 6)
                        .add(PlantopiaBlocks.RED_WILDFLOWERS.get().defaultBlockState(), 4)
                    )
                ))
            ))
    );

//    ResourceKey<ConfiguredFeature<?, ?>> FLOWER_PALE_GROVE = declareFeature(
//        compileNameFrom(FLOWER, PlantopiaBiomes.PALE_GROVE),
//        PlantopiaFeatureDeclaration.builder()
//            .feature(flower(context ->
//                new RandomPatchConfiguration(72, 7, 3, PlacementUtils.onlyWhenEmpty(
//                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
//                    weightedConfig(states -> states
//                        .add(Blocks.POPPY.defaultBlockState(), 6)
//                        .add(PlantopiaBlocks.RED_WILDFLOWERS.get().defaultBlockState(), 4)
//                    )
//                ))
//            ))
//    );

    ResourceKey<ConfiguredFeature<?, ?>> FLOWER_TEMPERATE_GLADE = declareFeature(
        compileNameFrom(FLOWER, PlantopiaBiomes.TEMPERATE_GLADE),
        PlantopiaFeatureDeclaration.builder()
            .feature(flower(context ->
                new RandomPatchConfiguration(72, 6, 2, PlacementUtils.onlyWhenEmpty(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    new SimpleBlockConfiguration(
                        new DualNoiseProvider(
                            new InclusiveRange(1, 3),
                            new NormalNoise.NoiseParameters(-10, 1.0F),
                            1.0F,
                            2345L,
                            new NormalNoise.NoiseParameters(-3, 1.0F),
                            1.0F,
                            List.of(
                                Blocks.BLUE_ORCHID.defaultBlockState(),
                                Blocks.AZURE_BLUET.defaultBlockState(),
                                Blocks.GRASS.defaultBlockState()
                            )
                        )
                    )
                ))
            ))
    );

//    ResourceKey<ConfiguredFeature<?, ?>> FLOWER_TEMPERATE_GLADE = declareFeature(
//        compileNameFrom(FLOWER, PlantopiaBiomes.TEMPERATE_GLADE),
//        PlantopiaFeatureDeclaration.builder()
//            .feature(flower(context ->
//                new RandomPatchConfiguration(72, 6, 2, PlacementUtils.onlyWhenEmpty(
//                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
//                    new SimpleBlockConfiguration(
//                        new DualNoiseProvider(
//                            new InclusiveRange(1, 3),
//                            new NormalNoise.NoiseParameters(-10, 1.0F),
//                            1.0F,
//                            2345L,
//                            new NormalNoise.NoiseParameters(-3, 1.0F),
//                            1.0F,
//                            List.of(
//                                Blocks.ALLIUM.defaultBlockState(),
//                                PlantopiaBlocks.WHITE_WILDFLOWERS.get().defaultBlockState(),
//                                Blocks.GRASS.defaultBlockState()
//                            )
//                        )
//                    )
//                ))
//            ))
//    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_LUPINE_OLD_GROWTH_BIRCH_FOREST = declareFeature(
        compileNameFrom(PATCH, LUPINE, Biomes.OLD_GROWTH_BIRCH_FOREST),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(42, 6, 3, PlacementUtils.onlyWhenEmpty(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    new SimpleBlockConfiguration(
                        weightedProvider(states -> states
                            .add(PlantopiaBlocks.PURPLE_LUPINE.get().defaultBlockState(), 2)
                            .add(PlantopiaBlocks.PINK_LUPINE.get().defaultBlockState(), 1)
                        )
                    )
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_ALLIUM = declareFeature(
        patchNameOf(Blocks.ALLIUM),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(96, 7, 3, PlacementUtils.onlyWhenEmpty(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(Blocks.ALLIUM)
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_LUCKY_DAISY = declareFeature(
        patchNameOf("lucky_daisy"),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(20, 7, 3, PlacementUtils.onlyWhenEmpty(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    new SimpleBlockConfiguration(
                        weightedProvider(states -> states
                            .add(PlantopiaBlocks.WHITE_LUCKY_DAISY.get().defaultBlockState(), 1)
                            .add(PlantopiaBlocks.PINK_LUCKY_DAISY.get().defaultBlockState(), 1)
                        )
                    )
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> QUAGMIRE_WATER_LEVEL = declareFeature(
        compileNameFrom("quagmire_water_level"),
        PlantopiaFeatureDeclaration.builder()
            .feature(configuredFeature(PlantopiaFeatureTypes.QUAGMIRE_WATER_LEVEL, context ->
                new PlantopiaQuagmireConfiguration(
                    PlantopiaMultiNoise.builder(PlantopiaMultiNoise.Operation.ADD)
                        .add(PlantopiaBiomeNoise.of(0.362D, 719, 112), 1)
                        .add(PlantopiaBiomeNoise.of(0.158D, 32, 775), 0.42)
                        .add(PlantopiaBiomeNoise.of(0.074D, 78, 21), 0.24)
                        .build(),
                    PlantopiaThresholdType.BELOW,
                    -0.012F,
                    0.64F,
                    3,
                    BlockPredicate.allOf(
                        BlockPredicate.matchesBlocks(Blocks.AIR, Blocks.GRASS, Blocks.VINE),
                        BlockPredicate.anyOf(
                            BlockPredicate.matchesFluids(BlockPos.ZERO.below(), Fluids.WATER),
                            BlockPredicate.hasSturdyFace(BlockPos.ZERO.below(), Direction.UP)
                        )
                    ),
                    lookupBiomes(context).getOrThrow(PlantopiaBiomeTags.ALLOWS_QUAGMIRE)
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_FLOWERING_LILY_PAD = declareFeature(
        patchNameOf("flowering_lily_pad"),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(getFloweringWaterlilyConfig(() -> List.of(
                PlantopiaBlocks.WHITE_FLOWERING_LILY_PAD.get().defaultBlockState(),
                PlantopiaBlocks.RED_FLOWERING_LILY_PAD.get().defaultBlockState(),
                PlantopiaBlocks.YELLOW_FLOWERING_LILY_PAD.get().defaultBlockState(),
                PlantopiaBlocks.PINK_FLOWERING_LILY_PAD.get().defaultBlockState()
            ))))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_FLOWERING_LILY_PAD_MARSH = declareFeature(
        compileNameFrom(patchNameOf("flowering_lily_pad"), PlantopiaBiomes.MARSH),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(getFloweringWaterlilyConfig(() -> List.of(
                PlantopiaBlocks.WHITE_FLOWERING_LILY_PAD.get().defaultBlockState(),
                PlantopiaBlocks.PINK_FLOWERING_LILY_PAD.get().defaultBlockState()
            ))))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_FLOWERING_LILY_PAD_DEAD_MARSH = declareFeature(
        compileNameFrom(patchNameOf("flowering_lily_pad"), PlantopiaBiomes.DEAD_MARSH),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(getFloweringWaterlilyConfig(() -> List.of(
                PlantopiaBlocks.RED_FLOWERING_LILY_PAD.get().defaultBlockState(),
                PlantopiaBlocks.YELLOW_FLOWERING_LILY_PAD.get().defaultBlockState()
            ))))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_FLOWERING_SMALL_PLATTERLEAF = declareFeature(
        patchNameOf("flowering_small_platterleaf"),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(getFloweringWaterlilyConfig(() -> List.of(
                PlantopiaBlocks.WHITE_FLOWERING_SMALL_PLATTERLEAF.get().defaultBlockState(),
                PlantopiaBlocks.RED_FLOWERING_SMALL_PLATTERLEAF.get().defaultBlockState(),
                PlantopiaBlocks.YELLOW_FLOWERING_SMALL_PLATTERLEAF.get().defaultBlockState(),
                PlantopiaBlocks.PINK_FLOWERING_SMALL_PLATTERLEAF.get().defaultBlockState()
            ))))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_SMALL_PLATTERLEAF = declareFeature(
        patchNameOf(PlantopiaBlocks.SMALL_PLATTERLEAF),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(6, 7, 3, PlacementUtils.onlyWhenEmpty(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(PlantopiaBlocks.SMALL_PLATTERLEAF.get())
                ))
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_ROSE_BUSH = declareFeature(
        patchNameOf(Blocks.ROSE_BUSH),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                FeatureUtils.simplePatchConfiguration(
                    PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
                    simpleConfig(Blocks.ROSE_BUSH)
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_BRANCHING_SHRUB = declareFeature(
        patchNameOf(PlantopiaBlocks.BRANCHING_SHRUB),
        PlantopiaFeatureDeclaration.builder()
            .feature(configuredFeature(PlantopiaFeatureTypes.BRANCHING_SHRUB_PATCH, context ->
                new PlantopiaBranchingShrubPatchConfiguration(
                    weightedListInt(values -> values
                        .add(ConstantInt.of(1), 1)
                        .add(ConstantInt.of(2), 2)
                        .add(ConstantInt.of(3), 3)
                        .add(ConstantInt.of(4), 1)
                    ), // xzSpread
                    ConstantInt.of(1), // ySpread
                    UniformInt.of(22, 32), // tries
                    weightedListInt(values -> values
                        .add(ConstantInt.of(1), 2)
                        .add(ConstantInt.of(2), 4)
                        .add(ConstantInt.of(3), 3)
                    ), // height
                    UniformFloat.of(0.58F, 0.78F), // heightFalloff
                    ConstantFloat.of(0.364F), // heightErosion
                    ConstantFloat.of(-0.548F), // shapeSigma
                    ConstantFloat.of(0.332F), // shapeErosion
                    ConstantInt.of(6), // ySpread
                    BlockPredicate.allOf(
                        BlockPredicate.matchesTag(PlantopiaBlockTags.BRANCHING_SHRUB_CAN_GENERATE_ON),
                        BlockPredicate.not(BlockPredicate.matchesBlocks(PlantopiaBlocks.SEA_MOSS_BLOCK.get()))
                    ),
                    BRANCHING_SHRUB_VERTICAL_PREDICATE.get(),
                    BRANCHING_SHRUB_HORIZONTAL_PREDICATE.get(),
                    List.of(Direction.UP)
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_BRANCHING_SHRUB_CAVE = declareFeature(
        compileNameFrom(patchNameOf(PlantopiaBlocks.BRANCHING_SHRUB), CAVE),
        PlantopiaFeatureDeclaration.builder()
            .feature(configuredFeature(PlantopiaFeatureTypes.BRANCHING_SHRUB_PATCH, context ->
                new PlantopiaBranchingShrubPatchConfiguration(
                    weightedListInt(values -> values
                        .add(ConstantInt.of(2), 1)
                        .add(ConstantInt.of(3), 2)
                        .add(ConstantInt.of(4), 3)
                        .add(ConstantInt.of(5), 1)
                    ), // xzSpread
                    ConstantInt.of(1), // ySpread
                    UniformInt.of(32, 42), // tries
                    weightedListInt(values -> values
                        .add(ConstantInt.of(5), 1)
                        .add(ConstantInt.of(2), 3)
                        .add(ConstantInt.of(3), 4)
                        .add(ConstantInt.of(4), 5)
                    ), // height
                    UniformFloat.of(0.48F, 0.58F), // heightFalloff
                    ConstantFloat.of(0.364F), // heightErosion
                    ConstantFloat.of(-0.548F), // shapeSigma
                    ConstantFloat.of(0.332F), // shapeErosion
                    ConstantInt.of(12), // ySpread
                    BlockPredicate.allOf(
                        BlockPredicate.matchesTag(PlantopiaBlockTags.BRANCHING_SHRUB_CAN_GENERATE_ON),
                        BlockPredicate.not(BlockPredicate.matchesBlocks(PlantopiaBlocks.SEA_MOSS_BLOCK.get()))
                    ),
                    BRANCHING_SHRUB_VERTICAL_PREDICATE.get(),
                    BRANCHING_SHRUB_HORIZONTAL_PREDICATE.get(),
                    List.of(Direction.DOWN, Direction.UP, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST)
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_CLOVER = declareFeature(
        patchNameOf(PlantopiaBlocks.CLOVER),
        PlantopiaFeatureDeclaration.builder()
            .feature(radialPatch(getCloverConfig(null)))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_WHITE_CLOVER_BLOSSOM = declareFeature(
        patchNameOf(PlantopiaBlocks.WHITE_CLOVER_BLOSSOM),
        PlantopiaFeatureDeclaration.builder()
            .feature(radialPatch(getCloverConfig(PlantopiaBlocks.WHITE_CLOVER_BLOSSOM)))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_PINK_CLOVER_BLOSSOM = declareFeature(
        patchNameOf(PlantopiaBlocks.PINK_CLOVER_BLOSSOM),
        PlantopiaFeatureDeclaration.builder()
            .feature(radialPatch(getCloverConfig(PlantopiaBlocks.PINK_CLOVER_BLOSSOM)))
    );

    ResourceKey<ConfiguredFeature<?, ?>> PATCH_AZOLLA = declareFeature(
        patchNameOf(PlantopiaBlocks.AZOLLA),
        PlantopiaFeatureDeclaration.builder()
            .feature(radialPatch(context -> {
                List<PlantopiaBlockPlacer> blocks = Lists.newArrayList();

                blocks.add(new PlantopiaGradientBlockPlacer(
                    weightedProvider(states -> {
                        for (var direction : Direction.Plane.HORIZONTAL) {
                            var state = PlantopiaBlocks.AZOLLA.get().defaultBlockState()
                                .setValue(PlantopiaAzollaBlock.FACING, direction);

                            states.add(state, 1);
                        }

                        return states;
                    }),
                    PlantopiaIntegerPropertyHolder.of(PlantopiaAzollaBlock.AMOUNT),
                    0.68D,
                    1
                ));

                return new PlantopiaRadialPatchConfiguration(
                    ConstantInt.of(96), // tries
                    UniformInt.of(5, 9), // xzSpread
                    ConstantInt.of(0), // ySpread
                    -0.172D, // sigma
                    0.242D, // erosion
                    blocks,
                    Optional.of(BlockPredicate.ONLY_IN_AIR_PREDICATE),
                    Optional.empty()
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> GRASS_PRAIRIE = declareFeature(
        compileNameFrom("grass", PlantopiaBiomes.PRAIRIE),
        PlantopiaFeatureDeclaration.builder()
            .feature(configuredFeature(PlantopiaFeatureTypes.PRAIRIE_GRASS, context ->
                new PlantopiaPrairieGrassConfiguration(
                    PlantopiaMultiNoise.builder(PlantopiaMultiNoise.Operation.SUBTRACT)
                        .add(PlantopiaBiomeNoise.of(0.182D, 227, 75), 1)
                        .add(PlantopiaBiomeNoise.of(0.102D, 614, 881), 0.5)
                        .build(),
                    0.52F,
                    -0.62F,
                    0.48F,
                    GRASS_PLANT_PREDICATE,
                    weightedProvider(states -> states
                        .add(PlantopiaBlocks.TALL_FLUFFY_GRASS.get().defaultBlockState(), 3)
                        .add(PlantopiaBlocks.FLUFFY_GRASS.get().defaultBlockState(), 1)
                    ),
                    weightedProvider(states -> states
                        .add(PlantopiaBlocks.TALL_SPIKY_GRASS.get().defaultBlockState(), 3)
                        .add(PlantopiaBlocks.SPIKY_GRASS.get().defaultBlockState(), 1)
                    ),
                    lookupBiomes(context).getOrThrow(PlantopiaBiomeTags.ALLOWS_PRAIRIE_GRASS)
                )
            ))
    );

    ResourceKey<ConfiguredFeature<?, ?>> FLOWER_PRAIRIE = declareFeature(
        compileNameFrom("flower", PlantopiaBiomes.PRAIRIE),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomPatch(context ->
                new RandomPatchConfiguration(
                    64,
                    6,
                    2,
                    PlacementUtils.onlyWhenEmpty(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(
                            new NoiseThresholdProvider(
                                2345L,
                                new NormalNoise.NoiseParameters(0, 1.0F),
                                0.005F,
                                -0.8F,
                                0.33333334F,
                                PlantopiaBlocks.FLUFFY_DANDELION.get().defaultBlockState(),
                                List.of(
                                    Blocks.ORANGE_TULIP.defaultBlockState(),
                                    Blocks.RED_TULIP.defaultBlockState(),
                                    Blocks.PINK_TULIP.defaultBlockState(),
                                    Blocks.WHITE_TULIP.defaultBlockState(),
                                    PlantopiaBlocks.PINK_WILDFLOWERS.get().defaultBlockState(),
                                    PlantopiaBlocks.RED_WILDFLOWERS.get().defaultBlockState()
                                ),
                                List.of(
                                    Blocks.POPPY.defaultBlockState(),
                                    Blocks.AZURE_BLUET.defaultBlockState(),
                                    Blocks.OXEYE_DAISY.defaultBlockState(),
                                    Blocks.CORNFLOWER.defaultBlockState(),
                                    Blocks.DANDELION.defaultBlockState(),
                                    PlantopiaBlocks.WHITE_WILDFLOWERS.get().defaultBlockState(),
                                    PlantopiaBlocks.RED_WILDFLOWERS.get().defaultBlockState(),
                                    PlantopiaBlocks.YELLOW_WILDFLOWERS.get().defaultBlockState()
                                )
                            )
                        )
                    )
                ))
            )
    );

    /* HELPER METHODS *************************************************************************/

    @Contract(pure = true)
    static @NotNull Function<BootstapContext<ConfiguredFeature<?, ?>>, PlantopiaRadialPatchConfiguration> getCloverConfig(@Nullable Supplier<Block> flowerBlock) {
        return context -> {
            List<PlantopiaBlockPlacer> blocks = Lists.newArrayList();

            blocks.add(new PlantopiaGradientBlockPlacer(
                weightedProvider(states -> {
                    for (var direction : Direction.Plane.HORIZONTAL) {
                        var state = PlantopiaBlocks.CLOVER.get().defaultBlockState()
                            .setValue(PlantopiaCloverBlock.FACING, direction);

                        states.add(state, 1);
                    }

                    return states;
                }),
                PlantopiaIntegerPropertyHolder.of(PlantopiaCloverBlock.AMOUNT),
                0.68D,
                49
            ));

            if (flowerBlock != null) {
                blocks.add(new PlantopiaSimpleBlockPlacer(
                    simpleProvider(flowerBlock.get()),
                    2
                ));
            }

            return new PlantopiaRadialPatchConfiguration(
                ConstantInt.of(96), // tries
                UniformInt.of(5, 9), // xzSpread
                ConstantInt.of(3), // ySpread
                -0.232D, // sigma
                0.242D, // erosion
                blocks,
                Optional.of(GRASS_PLANT_PREDICATE),
                Optional.of(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES)
            );
        };
    }

    @Contract(pure = true)
    static @NotNull Function<BootstapContext<ConfiguredFeature<?, ?>>, RandomPatchConfiguration> getFloweringWaterlilyConfig(Supplier<List<BlockState>> flowerBlocks) {
        return context -> new RandomPatchConfiguration(6, 7, 1, PlacementUtils.onlyWhenEmpty(
            PlantopiaFeatureTypes.NATURAL_BLOCK.get(),
            new SimpleBlockConfiguration(
                new DualNoiseProvider(
                    new InclusiveRange<>(1, 3),
                    new NormalNoise.NoiseParameters(-10, 1.0D),
                    1.0F,
                    2345L,
                    new NormalNoise.NoiseParameters(-3, 1.0D),
                    1.0F,
                    flowerBlocks.get()
                )
            )
        ));
    }
}
