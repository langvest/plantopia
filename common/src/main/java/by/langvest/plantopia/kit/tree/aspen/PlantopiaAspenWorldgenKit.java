package by.langvest.plantopia.kit.tree.aspen;

import by.langvest.plantopia.kit.special.PlantopiaKit;
import net.minecraft.world.level.block.Block;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.function.Supplier;

@ParametersAreNonnullByDefault
public class PlantopiaAspenWorldgenKit extends PlantopiaKit {
    public final PlantopiaAspenFeatureKit feature;
    public final PlantopiaAspenPlacementKit placement;

    public PlantopiaAspenWorldgenKit(
        String baseName,
        Supplier<Block> log,
        Supplier<Block> leaves,
        Supplier<Block> sapling,
        Supplier<Block> balk,
        Supplier<Block> stub
    ) {
        this.feature = new PlantopiaAspenFeatureKit(
            baseName,
            log,
            leaves,
            balk,
            stub
        );

        this.placement = new PlantopiaAspenPlacementKit(
            baseName,
            feature,
            sapling
        );
    }
}
