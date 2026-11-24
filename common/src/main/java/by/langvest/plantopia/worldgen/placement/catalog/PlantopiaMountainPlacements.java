package by.langvest.plantopia.worldgen.placement.catalog;

import by.langvest.plantopia.worldgen.biome.catalog.PlantopiaBiomes;
import by.langvest.plantopia.worldgen.feature.catalog.PlantopiaFeatures;
import by.langvest.plantopia.worldgen.placement.PlantopiaPlacementDeclaration;
import by.langvest.plantopia.worldgen.placement.special.PlantopiaRangeFilter;
import by.langvest.plantopia.worldgen.util.verticalanchor.PlantopiaVerticalAnchor;
import by.langvest.toolkit.collection.catalog.Catalog;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.levelgen.placement.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.compileNameFrom;
import static by.langvest.plantopia.worldgen.placement.PlantopiaPlacementUtils.*;

/**
 * @see net.minecraft.data.worldgen.placement.VegetationPlacements
 */
public interface PlantopiaMountainPlacements {
    Catalog<ResourceKey<PlacedFeature>, PlantopiaPlacementDeclaration> DECLARATION = Catalog.newCatalog();

    static @NotNull ResourceKey<PlacedFeature> declarePlacement(String name, PlantopiaPlacementDeclaration.@NotNull Builder builder) {
        return DECLARATION.add(createKey(name), builder.build()).getKey();
    }

    ResourceKey<PlacedFeature> MOSSY_CRAG_MOSS_PATCH = declarePlacement(
        compileNameFrom(PlantopiaFeatures.MOSSY_CRAG_MOSS_PATCH),
        PlantopiaPlacementDeclaration.builder()
            .feature(PlantopiaFeatures.MOSSY_CRAG_MOSS_PATCH)
            .modifiers(context -> List.of(
                CountPlacement.of(UniformInt.of(2, 3)),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP_TOP_SOLID,
                PlantopiaRangeFilter.above(PlantopiaVerticalAnchor.seaLevel()),
                BiomeFilter.biome()
            ))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.MOSSY_CRAG)
            )
    );

    ResourceKey<PlacedFeature> MOSSY_CRAG_COBBLESTONE_SPLATTER = declarePlacement(
        compileNameFrom(PlantopiaFeatures.MOSSY_CRAG_COBBLESTONE_SPLATTER),
        PlantopiaPlacementDeclaration.builder()
            .feature(PlantopiaFeatures.MOSSY_CRAG_COBBLESTONE_SPLATTER)
            .modifiers(context -> List.of(
                CountPlacement.of(UniformInt.of(1, 2)),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP_TOP_SOLID,
                BiomeFilter.biome()
            ))
            .biomes(biomes -> biomes
                .add(PlantopiaBiomes.MOSSY_CRAG)
            )
    );
}
