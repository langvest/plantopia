package by.langvest.plantopia.worldgen.placement.catalog;

import by.langvest.plantopia.worldgen.biome.catalog.PlantopiaBiomes;
import by.langvest.plantopia.worldgen.feature.catalog.PlantopiaFeatures;
import by.langvest.plantopia.worldgen.noise.special.PlantopiaBiomeNoise;
import by.langvest.plantopia.worldgen.placement.PlantopiaPlacementDeclaration;
import by.langvest.plantopia.worldgen.placement.special.PlantopiaNoiseCountPlacement;
import by.langvest.plantopia.worldgen.placement.special.PlantopiaNoiseFilter;
import by.langvest.plantopia.worldgen.placement.special.PlantopiaRarityFilter;
import by.langvest.plantopia.worldgen.placement.special.PlantopiaSwitchPlacement;
import by.langvest.toolkit.collection.catalog.Catalog;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.placement.*;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.compileNameFrom;
import static by.langvest.plantopia.worldgen.placement.PlantopiaPlacementUtils.*;
import static by.langvest.plantopia.worldgen.placement.PlantopiaPlacementUtils.treesDeclaration;

/**
 * @see net.minecraft.data.worldgen.placement.VegetationPlacements
 */
@ParametersAreNonnullByDefault
public interface PlantopiaArborealPlacements {
    Catalog<ResourceKey<PlacedFeature>, PlantopiaPlacementDeclaration> DECLARATION = Catalog.newCatalog();

    static @NotNull ResourceKey<PlacedFeature> declarePlacement(String name, PlantopiaPlacementDeclaration.@NotNull Builder builder) {
        return DECLARATION.add(createKey(name), builder.build()).getKey();
    }

    ResourceKey<PlacedFeature> SEASONAL_DARK_FOREST_VEGETATION = declarePlacement(
        compileNameFrom(PlantopiaFeatures.SEASONAL_DARK_FOREST_VEGETATION),
        treesDeclaration(PlantopiaFeatures.SEASONAL_DARK_FOREST_VEGETATION, CountPlacement.of(16))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.SEASONAL_DARK_FOREST)
            )
    );

    ResourceKey<PlacedFeature> TREES_LAVENDER_FIELDS = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_LAVENDER_FIELDS),
        treesDeclaration(PlantopiaFeatures.TREES_LAVENDER_FIELDS, PlacementUtils.countExtra(0, 0.125F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.LAVENDER_FIELDS)
            )
    );

    ResourceKey<PlacedFeature> TREES_POPPY_FIELDS = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_POPPY_FIELDS),
        treesDeclaration(PlantopiaFeatures.TREES_POPPY_FIELDS, PlacementUtils.countExtra(0, 0.125F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.POPPY_FIELDS)
            )
    );

    ResourceKey<PlacedFeature> TREES_SEASONAL_ASPEN_FOREST = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_SEASONAL_ASPEN_FOREST),
        treesDeclaration(PlantopiaFeatures.TREES_SEASONAL_ASPEN_FOREST, PlacementUtils.countExtra(12, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.SEASONAL_ASPEN_FOREST)
            )
    );

    ResourceKey<PlacedFeature> TREES_SEASONAL_ASPEN_CLEARING = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_SEASONAL_ASPEN_CLEARING),
        PlantopiaPlacementDeclaration.builder()
            .feature(PlantopiaFeatures.TREES_SEASONAL_ASPEN_CLEARING)
            .apply(PlantopiaArborealPlacements::aspenClearingModifiers)
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.SEASONAL_ASPEN_CLEARING)
            )
    );

    ResourceKey<PlacedFeature> TREES_SNOWY_ASPEN_FOREST = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_SNOWY_ASPEN_FOREST),
        treesDeclaration(PlantopiaFeatures.TREES_SNOWY_ASPEN_FOREST, PlacementUtils.countExtra(10, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.SNOWY_ASPEN_FOREST)
            )
    );

    ResourceKey<PlacedFeature> TREES_SNOWY_ASPEN_CLEARING = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_SNOWY_ASPEN_CLEARING),
        PlantopiaPlacementDeclaration.builder()
            .feature(PlantopiaFeatures.TREES_SNOWY_ASPEN_CLEARING)
            .apply(PlantopiaArborealPlacements::aspenClearingModifiers)
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.SNOWY_ASPEN_CLEARING)
            )
    );

    ResourceKey<PlacedFeature> TREES_SEASONAL_FOREST = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_SEASONAL_FOREST),
        treesDeclaration(PlantopiaFeatures.TREES_SEASONAL_FOREST, PlacementUtils.countExtra(10, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.SEASONAL_FOREST)
            )
    );

    ResourceKey<PlacedFeature> TREES_BOREAL_FOREST = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_BOREAL_FOREST),
        treesDeclaration(PlantopiaFeatures.TREES_BOREAL_FOREST, PlacementUtils.countExtra(12, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.BOREAL_FOREST)
            )
    );

    ResourceKey<PlacedFeature> TREES_RUBY_WOODS = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_RUBY_WOODS),
        treesDeclaration(PlantopiaFeatures.TREES_RUBY_WOODS, PlacementUtils.countExtra(10, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.RUBY_WOODS)
            )
    );

    ResourceKey<PlacedFeature> TREES_AMBER_THICKET = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_AMBER_THICKET),
        treesDeclaration(PlantopiaFeatures.TREES_AMBER_THICKET, PlacementUtils.countExtra(14, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.AMBER_THICKET)
            )
    );

    ResourceKey<PlacedFeature> TREES_OAK_FOREST = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_OAK_FOREST),
        treesDeclaration(PlantopiaFeatures.TREES_OAK_FOREST, PlacementUtils.countExtra(10, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.OAK_FOREST)
            )
    );

    ResourceKey<PlacedFeature> TREES_OLD_GROWTH_OAK_FOREST = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_OLD_GROWTH_OAK_FOREST),
        treesDeclaration(PlantopiaFeatures.TREES_OLD_GROWTH_OAK_FOREST, PlacementUtils.countExtra(12, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.OLD_GROWTH_OAK_FOREST)
            )
    );

    ResourceKey<PlacedFeature> TREES_TEMPERATE_GLADE = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_TEMPERATE_GLADE),
        treesDeclaration(PlantopiaFeatures.TREES_TEMPERATE_GLADE, PlacementUtils.countExtra(2, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.TEMPERATE_GLADE)
            )
    );

//    ResourceKey<PlacedFeature> TREES_TEMPERATE_GLADE = declarePlacement(
//        compileNameFrom(PlantopiaFeatures.TREES_TEMPERATE_GLADE),
//        PlantopiaPlacementDeclaration.builder()
//            .feature(PlantopiaFeatures.TREES_TEMPERATE_GLADE)
//            .modifiers(context -> {
//                var noiseConfig = PlantopiaNoiseConfig.of(0.432D, 67, 788);
//                float noiseLevel = 0.0F;
//
//                var count = weightedListInt(values -> values
//                    .add(ConstantInt.of(4), 4)
//                    .add(ConstantInt.of(5), 1)
//                );
//
//                return List.of(
//                    PlantopiaSwitchPlacement.switched(
//                        List.of(
//                            PlantopiaNoiseCountPlacement.below(noiseConfig, noiseLevel, count),
//                            InSquarePlacement.spread(),
//                            PlantopiaNoiseFilter.below(noiseConfig, noiseLevel, 0.1F)
//                        ),
//                        List.of(
//                            PlantopiaRarityFilter.onAverageOnceEvery(6),
//                            InSquarePlacement.spread()
//                        )
//                    ),
//                    TREE_THRESHOLD,
//                    PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
//                    BiomeFilter.biome()
//                );
//            })
//            .biomes(biomes -> biomes
//                .add(PlantopiaBiomes.TEMPERATE_GLADE)
//            )
//    );

    ResourceKey<PlacedFeature> TREES_FEN = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_FEN),
        PlantopiaPlacementDeclaration.builder()
            .feature(PlantopiaFeatures.TREES_FEN)
            .modifiers(context -> List.of(
                PlacementUtils.countExtra(6, 0.1F, 1),
                InSquarePlacement.spread(),
                SurfaceWaterDepthFilter.forMaxDepth(2),
                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                BiomeFilter.biome()
            ))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.FEN)
            )
    );

    ResourceKey<PlacedFeature> TREES_PALE_GROVE = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_PALE_GROVE),
        treesDeclaration(PlantopiaFeatures.TREES_PALE_GROVE, PlacementUtils.countExtra(14, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.PALE_GROVE)
            )
    );

    ResourceKey<PlacedFeature> TREES_CONIFEROUS_GLADE = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_CONIFEROUS_GLADE),
        treesDeclaration(PlantopiaFeatures.TREES_CONIFEROUS_GLADE, PlacementUtils.countExtra(2, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.CONIFEROUS_GLADE, PlantopiaBiomes.SNOWY_CONIFEROUS_GLADE)
            )
    );

    ResourceKey<PlacedFeature> TREES_FIR_TAIGA = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_FIR_TAIGA),
        treesDeclaration(PlantopiaFeatures.TREES_FIR_TAIGA, PlacementUtils.countExtra(8, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.FIR_TAIGA, PlantopiaBiomes.SNOWY_FIR_TAIGA)
            )
    );

    ResourceKey<PlacedFeature> TREES_PRAIRIE = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_PRAIRIE),
        treesDeclaration(PlantopiaFeatures.TREES_PRAIRIE, PlacementUtils.countExtra(0, 0.125F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.PRAIRIE)
            )
    );

    ResourceKey<PlacedFeature> TREES_ASPEN_FOREST = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_ASPEN_FOREST),
        treesDeclaration(PlantopiaFeatures.TREES_ASPEN_FOREST, PlacementUtils.countExtra(12, 0.1F, 1))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.ASPEN_FOREST)
            )
    );

    ResourceKey<PlacedFeature> TREES_ASPEN_CLEARING = declarePlacement(
        compileNameFrom(PlantopiaFeatures.TREES_ASPEN_CLEARING),
        PlantopiaPlacementDeclaration.builder()
            .feature(PlantopiaFeatures.TREES_ASPEN_CLEARING)
            .apply(PlantopiaArborealPlacements::aspenClearingModifiers)
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.ASPEN_CLEARING)
            )
    );

    private static void aspenClearingModifiers(PlantopiaPlacementDeclaration.Builder builder) {
        builder.modifiers(context -> {
            var noise = PlantopiaBiomeNoise.of(0.364D, 67, 788);
            float noiseLevel = 0.18F;

            return List.of(
                PlantopiaSwitchPlacement.switched(
                    List.of(
                        PlantopiaNoiseCountPlacement.below(noise, noiseLevel, 10),
                        InSquarePlacement.spread(),
                        PlantopiaNoiseFilter.below(noise, noiseLevel, 0.1F)
                    ),
                    List.of(
                        PlantopiaRarityFilter.onAverageOnceEvery(2),
                        InSquarePlacement.spread()
                    )
                ),
                TREE_THRESHOLD,
                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                BiomeFilter.biome()
            );
        });
    }
}
