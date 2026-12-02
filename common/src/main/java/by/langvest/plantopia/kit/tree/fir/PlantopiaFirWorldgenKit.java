package by.langvest.plantopia.kit.tree.fir;

import by.langvest.plantopia.kit.special.PlantopiaKit;
import net.minecraft.world.level.block.Block;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.function.Supplier;

@ParametersAreNonnullByDefault
public class PlantopiaFirWorldgenKit extends PlantopiaKit {
    public final PlantopiaFirFeatureKit feature;
    public final PlantopiaFirPlacementKit placement;

    public PlantopiaFirWorldgenKit(
        String baseName,
        Supplier<Block> log,
        Supplier<Block> leaves,
        Supplier<Block> sapling,
        Supplier<Block> balk,
        Supplier<Block> stub
    ) {
        this.feature = new PlantopiaFirFeatureKit(
            baseName,
            log,
            leaves,
            balk,
            stub
        );

        this.placement = new PlantopiaFirPlacementKit(
            baseName,
            feature,
            sapling
        );
    }
}
