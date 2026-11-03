package by.langvest.plantopia.worldgen.util;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class PlantopiaLayerCreator {
    protected PlantopiaLayerUtils.LayerBlockProvider blockProvider;
    protected PlantopiaLayerUtils.LayerBlockSetter blockSetter;

    public PlantopiaLayerCreator(
        PlantopiaLayerUtils.LayerBlockProvider blockProvider,
        PlantopiaLayerUtils.LayerBlockSetter blockSetter
    ) {
        this.blockProvider = blockProvider;
        this.blockSetter = blockSetter;
    }

    @Contract("_, _, _, _ -> new")
    public @NotNull PlantopiaLayer layer(int range, boolean doubleAxis, PlantopiaTemplate template, PlantopiaLayerUtils.LayerModifier... modifiers) {
        return new PlantopiaLayer(
            range,
            doubleAxis,
            PlantopiaLayerUtils.templateFilter(template),
            PlantopiaLayerUtils.pipelinePlacer(blockProvider, blockSetter, List.of(modifiers))
        );
    }

    @Contract(" -> new")
    public @NotNull PlantopiaLayer empty() {
        return new PlantopiaLayer(
            -1,
            false,
            PlantopiaLayerUtils::never,
            PlantopiaLayerUtils::never
        );
    }
}
