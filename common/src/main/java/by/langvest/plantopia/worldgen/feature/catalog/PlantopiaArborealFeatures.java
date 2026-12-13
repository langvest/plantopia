package by.langvest.plantopia.worldgen.feature.catalog;

import by.langvest.plantopia.kit.PlantopiaKits;
import by.langvest.plantopia.worldgen.biome.catalog.PlantopiaBiomes;
import by.langvest.plantopia.worldgen.feature.PlantopiaFeatureDeclaration;
import by.langvest.plantopia.worldgen.placement.catalog.PlantopiaPlacements;
import by.langvest.plantopia.worldgen.placement.catalog.PlantopiaTreePlacements;
import by.langvest.toolkit.collection.catalog.Catalog;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.TreePlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.RandomFeatureConfiguration;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static by.langvest.plantopia.util.PlantopiaDictionary.TREES;
import static by.langvest.plantopia.util.PlantopiaDictionary.VEGETATION;
import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.compileNameFrom;
import static by.langvest.plantopia.worldgen.feature.PlantopiaFeatureUtils.*;

/**
 * @see net.minecraft.data.worldgen.features.VegetationFeatures
 */
public interface PlantopiaArborealFeatures {
    Catalog<ResourceKey<ConfiguredFeature<?, ?>>, PlantopiaFeatureDeclaration> DECLARATION = Catalog.newCatalog();

    static @NotNull ResourceKey<ConfiguredFeature<?, ?>> declareFeature(String name, PlantopiaFeatureDeclaration.@NotNull Builder builder) {
        return DECLARATION.add(createKey(name), builder.build()).getKey();
    }

    ResourceKey<ConfiguredFeature<?, ?>> SEASONAL_DARK_FOREST_VEGETATION = declareFeature(
        compileNameFrom(PlantopiaBiomes.SEASONAL_DARK_FOREST, VEGETATION),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var features = lookupFeatures(context);
                var placements = lookupPlacements(context);

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(features.getOrThrow(TreeFeatures.HUGE_BROWN_MUSHROOM)), 0.025F),
                        new WeightedPlacedFeature(PlacementUtils.inlinePlaced(features.getOrThrow(TreeFeatures.HUGE_RED_MUSHROOM)), 0.05F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.SEASONAL_DARK_OAK_LITTER_055), 0.6666667F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.BIRCH_BEES_0002_PLACED), 0.2F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.FANCY_OAK_CHECKED), 0.1F)
                    ),
                    placements.getOrThrow(TreePlacements.OAK_CHECKED)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_BOREAL_FOREST = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.BOREAL_FOREST),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var yellowMaple = PlantopiaKits.MAPLE.yellowWorldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(yellowMaple.treeBees0002litter055), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(yellowMaple.lushTreeBees0002litter055), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.FANCY_OAK_BEES_0002), 0.1F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.PINE_CHECKED), 0.1333334F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.SPRUCE_CHECKED), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_OAK_BEES_0002), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_SPRUCE_CHECKED), 0.1333334F)
                    ),
                    placements.getOrThrow(TreePlacements.OAK_BEES_0002)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_RUBY_WOODS = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.RUBY_WOODS),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var redMaple = PlantopiaKits.MAPLE.redWorldgen.placement;
                var fir = PlantopiaKits.FIR.worldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.PINE_CHECKED), 0.2333334F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_SPRUCE_CHECKED), 0.2F),
                        new WeightedPlacedFeature(placements.getOrThrow(redMaple.treeBees0002litter055), 0.3333334F),
                        new WeightedPlacedFeature(placements.getOrThrow(redMaple.lushTreeBees0002litter055), 0.3333334F)
                    ),
                    placements.getOrThrow(TreePlacements.SPRUCE_CHECKED)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_AMBER_THICKET = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.AMBER_THICKET),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var orangeMaple = PlantopiaKits.MAPLE.orangeWorldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.SPRUCE_CHECKED), 0.1F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.PINE_CHECKED), 0.2F),
                        new WeightedPlacedFeature(placements.getOrThrow(orangeMaple.treeBees0002litter055), 0.25F),
                        new WeightedPlacedFeature(placements.getOrThrow(orangeMaple.lushTreeBees0002litter055), 0.3F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.BIRCH_BEES_0002_PLACED), 0.2333334F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_SPRUCE_CHECKED), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_OAK_BEES_0002), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.FANCY_OAK_BEES_0002), 0.1F)
                    ),
                    placements.getOrThrow(TreePlacements.OAK_BEES_0002)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_SEASONAL_FOREST = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.SEASONAL_FOREST),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var yellowMaple = PlantopiaKits.MAPLE.yellowWorldgen.placement;
                var orangeMaple = PlantopiaKits.MAPLE.orangeWorldgen.placement;
                var redMaple = PlantopiaKits.MAPLE.redWorldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.BIRCH_BEES_0002_PLACED), 0.03F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.OAK_BEES_0002), 0.05F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.FANCY_OAK_BEES_0002), 0.01F),
                        new WeightedPlacedFeature(placements.getOrThrow(yellowMaple.treeBees0002litter055), 0.25F),
                        new WeightedPlacedFeature(placements.getOrThrow(yellowMaple.fancyTreeBees0002litter055), 0.1F),
                        new WeightedPlacedFeature(placements.getOrThrow(redMaple.treeBees0002litter055), 0.25F),
                        new WeightedPlacedFeature(placements.getOrThrow(redMaple.fancyTreeBees0002litter055), 0.1F),
                        new WeightedPlacedFeature(placements.getOrThrow(orangeMaple.fancyTreeBees0002litter055), 0.1F)
                    ),
                    placements.getOrThrow(orangeMaple.treeBees0002litter055)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_ASPEN_FOREST = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.ASPEN_FOREST),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var aspen = PlantopiaKits.ASPEN.worldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(aspen.tinyTree), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.OAK_BEES_0002), 0.2F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.FANCY_OAK_BEES_0002), 0.1F)
                    ),
                    placements.getOrThrow(aspen.treeBees0002)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_ASPEN_CLEARING = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.ASPEN_CLEARING),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var aspen = PlantopiaKits.ASPEN.worldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(aspen.thinTree), 0.4F),
                        new WeightedPlacedFeature(placements.getOrThrow(aspen.tinyTree), 0.3F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.OAK_BEES_0002), 0.2F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.FANCY_OAK_BEES_0002), 0.1F)
                    ),
                    placements.getOrThrow(aspen.treeBees0002)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_SEASONAL_ASPEN_FOREST = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.SEASONAL_ASPEN_FOREST),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var yellowMaple = PlantopiaKits.MAPLE.yellowWorldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TINY_YELLOW_ASPEN_CHECKED), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(yellowMaple.fancyTreeBees0002litter055), 0.1F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.SPRUCE_CHECKED), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.PINE_CHECKED), 0.1333334F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_SPRUCE_CHECKED), 0.1F)
                    ),
                    placements.getOrThrow(PlantopiaPlacements.YELLOW_ASPEN_BEES_0002_LITTER_055)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_SEASONAL_ASPEN_CLEARING = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.SEASONAL_ASPEN_CLEARING),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var yellowMaple = PlantopiaKits.MAPLE.yellowWorldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.THIN_YELLOW_ASPEN_LITTER_055), 0.4F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TINY_YELLOW_ASPEN_CHECKED), 0.3F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.SPRUCE_CHECKED), 0.2F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.PINE_CHECKED), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(yellowMaple.fancyTreeBees0002litter055), 0.1F)
                    ),
                    placements.getOrThrow(PlantopiaPlacements.YELLOW_ASPEN_BEES_0002_LITTER_055)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_SNOWY_ASPEN_FOREST = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.SNOWY_ASPEN_FOREST),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var redMaple = PlantopiaKits.MAPLE.redWorldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.SPRUCE_CHECKED), 0.35F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.PINE_CHECKED), 0.2F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_SPRUCE_CHECKED), 0.1333334F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TINY_RED_ASPEN_CHECKED), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(redMaple.fancyTreeBees0002), 0.1F)
                    ),
                    placements.getOrThrow(PlantopiaPlacements.RED_ASPEN_CHECKED)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_SNOWY_ASPEN_CLEARING = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.SNOWY_ASPEN_CLEARING),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var redMaple = PlantopiaKits.MAPLE.redWorldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.THIN_RED_ASPEN_CHECKED), 0.3F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.SPRUCE_CHECKED), 0.2533334F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.RED_ASPEN_CHECKED), 0.2F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.PINE_CHECKED), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(redMaple.fancyTreeBees0002), 0.1F)
                    ),
                    placements.getOrThrow(PlantopiaPlacements.TINY_RED_ASPEN_CHECKED)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_LAVENDER_FIELDS = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.LAVENDER_FIELDS),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var jacaranda = PlantopiaKits.JACARANDA.worldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(jacaranda.treeBees0002), 0.7F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.FANCY_OAK_BEES_0002), 0.1F)
                    ),
                    placements.getOrThrow(TreePlacements.OAK_BEES_0002)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_POPPY_FIELDS = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.POPPY_FIELDS),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.OAK_BEES_0002), 0.1333334F)
                    ),
                    placements.getOrThrow(PlantopiaPlacements.ACACIA_CYPRESS_CHECKED)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_OAK_FOREST = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.OAK_FOREST),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.FANCY_OAK_BEES_0002), 0.1F)
                    ),
                    placements.getOrThrow(TreePlacements.OAK_BEES_0002)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_OLD_GROWTH_OAK_FOREST = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.OLD_GROWTH_OAK_FOREST),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_OAK_BEES_0002), 0.3F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.OAK_BUSH), 0.2F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.OAK_BEES_0002), 0.2F)
                    ),
                    placements.getOrThrow(TreePlacements.FANCY_OAK_BEES_0002)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_TEMPERATE_GLADE = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.TEMPERATE_GLADE),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.OAK_BEES_0002), 0.3F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_OAK_BEES_0002), 0.1F)
                    ),
                    placements.getOrThrow(TreePlacements.SPRUCE_CHECKED)
                );
            }))
    );

    //    ResourceKey<ConfiguredFeature<?, ?>> TREES_TEMPERATE_GLADE = declareFeature(
    //        compileNameFrom(TREES, PlantopiaBiomes.TEMPERATE_GLADE),
    //        PlantopiaFeatureDeclaration.builder()
    //            .feature(randomSelector(context -> {
    //                var placements = lookupPlacements(context);
    //
    //                return new RandomFeatureConfiguration(
    //                    List.of(
    //                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.OAK_BUSH), 0.4F),
    //                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.BIRCH_CYPRESS_CHECKED), 0.45F),
    //                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.SPRUCE_CYPRESS_CHECKED), 0.5F),
    //                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.BIRCH_BEES_002), 0.1333334F),
    //                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.PINE_CHECKED), 0.1333334F),
    //                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_OAK_BEES_0002), 0.1F)
    //                    ),
    //                    placements.getOrThrow(TreePlacements.OAK_BEES_0002)
    //                );
    //            }))
    //    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_FEN = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.FEN),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var palm = PlantopiaKits.PALM.worldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(palm.tree), 0.2F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.DEADWOOD_SPIRE), 0.4F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.SPRUCE_CHECKED), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.PINE_CHECKED), 0.15F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_OAK_BEES_0002), 0.1F)
                    ),
                    placements.getOrThrow(TreePlacements.OAK_BEES_0002)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_PALE_GROVE = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.PALE_GROVE),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.THIN_BIRCH_CHECKED), 0.4F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.BIRCH_CHECKED), 0.2F)
                    ),
                    placements.getOrThrow(TreePlacements.SUPER_BIRCH_BEES_0002)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_CONIFEROUS_GLADE = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.CONIFEROUS_GLADE),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var fir = PlantopiaKits.FIR.worldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(fir.tree), 0.3F),
                        new WeightedPlacedFeature(placements.getOrThrow(fir.tallTree), 0.25F),
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.OAK_BEES_0002), 0.25F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaPlacements.TALL_OAK_BEES_0002), 0.1F)
                    ),
                    placements.getOrThrow(fir.tinyTree)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_FIR_TAIGA = declareFeature(
        compileNameFrom(TREES, PlantopiaBiomes.FIR_TAIGA),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var fir = PlantopiaKits.FIR.worldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(fir.megaTree), 0.5F),
                        new WeightedPlacedFeature(placements.getOrThrow(fir.tallTree), 0.5F)
                    ),
                    placements.getOrThrow(fir.tree)
                );
            }))
    );

    ResourceKey<ConfiguredFeature<?, ?>> TREES_PRAIRIE = declareFeature(
        compileNameFrom("trees", PlantopiaBiomes.PRAIRIE),
        PlantopiaFeatureDeclaration.builder()
            .feature(randomSelector(context -> {
                var placements = lookupPlacements(context);
                var yellowMaple = PlantopiaKits.MAPLE.yellowWorldgen.placement;

                return new RandomFeatureConfiguration(
                    List.of(
                        new WeightedPlacedFeature(placements.getOrThrow(TreePlacements.SPRUCE_CHECKED), 0.3F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaTreePlacements.YELLOW_ASPEN_BEES_0002_LITTER_055), 0.3F),
                        new WeightedPlacedFeature(placements.getOrThrow(yellowMaple.fancyTreeBees0002litter055), 0.3F),
                        new WeightedPlacedFeature(placements.getOrThrow(PlantopiaTreePlacements.THIN_YELLOW_ASPEN_LITTER_055), 0.15F)
                    ),
                    placements.getOrThrow(yellowMaple.treeBees0002litter055)
                );
            }))
    );
}
