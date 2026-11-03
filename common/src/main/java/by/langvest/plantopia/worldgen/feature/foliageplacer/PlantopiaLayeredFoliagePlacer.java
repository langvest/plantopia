package by.langvest.plantopia.worldgen.feature.foliageplacer;

import by.langvest.plantopia.worldgen.util.PlantopiaLayer;
import by.langvest.plantopia.worldgen.util.PlantopiaLayerCreator;
import net.minecraft.util.valueproviders.IntProvider;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public abstract class PlantopiaLayeredFoliagePlacer extends PlantopiaFoliagePlacer {
    public PlantopiaLayeredFoliagePlacer(IntProvider radius, IntProvider offset) {
        super(radius, offset);
    }

    @Override
    protected void createFoliage(PlaceContext context) {
        var layerHelper = getLayerHelper(context);
        var layerProvider = getLayerProvider(context, layerHelper);
        PlantopiaLayer.printBox(context.random(), context.ceiling(), context.height(), layerProvider);
    }

    protected abstract PlantopiaLayer.LayerProvider getLayerProvider(PlaceContext context, PlantopiaLayerCreator helper);

    protected PlantopiaLayerCreator getLayerHelper(PlaceContext context) {
        return new PlantopiaLayerCreator(context::getFoliageState, context::tryPlaceLeaf);
    }
}
