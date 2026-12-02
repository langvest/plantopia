package by.langvest.plantopia.kit.tree.aspen;

import by.langvest.plantopia.kit.special.PlantopiaAbstractTreePlacementKit;
import by.langvest.plantopia.worldgen.placement.catalog.PlantopiaPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.function.Supplier;

import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.compileNameFrom;
import static by.langvest.plantopia.worldgen.placement.PlantopiaPlacementUtils.checkedTreeDeclaration;

@ParametersAreNonnullByDefault
public class PlantopiaAspenPlacementKit extends PlantopiaAbstractTreePlacementKit {
    public final ResourceKey<PlacedFeature> treeBees0002;
    public final ResourceKey<PlacedFeature> tinyTree;
    public final ResourceKey<PlacedFeature> thinTree;

    public PlantopiaAspenPlacementKit(
        String baseName,
        PlantopiaAspenFeatureKit feature,
        Supplier<Block> sapling
    ) {
        super();

        this.treeBees0002 = PlantopiaPlacements.declarePlacement(
            compileNameFrom(feature.treeBees0002),
            checkedTreeDeclaration(feature.treeBees0002, sapling)
        );

        this.tinyTree = PlantopiaPlacements.declarePlacement(
            compileNameFrom(feature.tinyTree),
            checkedTreeDeclaration(feature.tinyTree, sapling)
        );

        this.thinTree = PlantopiaPlacements.declarePlacement(
            compileNameFrom(feature.thinTree),
            checkedTreeDeclaration(feature.thinTree, sapling)
        );
    }
}
