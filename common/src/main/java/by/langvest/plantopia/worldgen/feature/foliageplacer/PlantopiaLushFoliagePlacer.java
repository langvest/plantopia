package by.langvest.plantopia.worldgen.feature.foliageplacer;

import by.langvest.plantopia.worldgen.feature.PlantopiaFoliagePlacerTypes;
import by.langvest.plantopia.worldgen.util.PlantopiaLayer;
import by.langvest.plantopia.worldgen.util.PlantopiaLayerCreator;
import by.langvest.plantopia.worldgen.util.intproportion.PlantopiaRelativeIntProportion;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;

import static by.langvest.plantopia.worldgen.util.PlantopiaTemplate.*;

@ParametersAreNonnullByDefault
public class PlantopiaLushFoliagePlacer extends PlantopiaLayeredFoliagePlacer {
    public static final Codec<PlantopiaLushFoliagePlacer> CODEC = RecordCodecBuilder.create(instance -> foliagePlacerParts(instance).and(
        PlantopiaRelativeIntProportion.CODEC.fieldOf("height").forGetter(it -> it.height)
    ).apply(instance, PlantopiaLushFoliagePlacer::new));

    private final PlantopiaRelativeIntProportion height;

    public PlantopiaLushFoliagePlacer(IntProvider radius, IntProvider offset, PlantopiaRelativeIntProportion height) {
        super(radius, offset);
        this.height = height;
    }

    @Override
    protected @NotNull FoliagePlacerType<?> type() {
        return PlantopiaFoliagePlacerTypes.LUSH_FOLIAGE_PLACER.get();
    }

    @Override
    protected PlantopiaLayer.LayerProvider getLayerProvider(PlaceContext context, PlantopiaLayerCreator creator) {
        int radius = context.radius();
        boolean doubleAxis = context.hasDoubleTrunk();

        return row -> {
            if (row == 0 || row == 1) return creator.layer(0, doubleAxis, square());
            if (row == 2) return creator.layer(1, doubleAxis, square());
            int pattern = row - 3;
            boolean isCross = pattern % 2 == 0;
            if (isCross) return creator.layer(radius / 2, doubleAxis, noCorner());
            return creator.layer(radius, doubleAxis, noCorner());
        };
    }

    @Override
    public int foliageHeight(RandomSource random, int trunkHeight, TreeConfiguration config) {
        return height.sample(random, trunkHeight, h -> {
            int rounded = Math.round(h);
            return rounded % 2 == 0 ? rounded : rounded - 1;
        });
    }
}
