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
public class PlantopiaCypressFoliagePlacer extends PlantopiaLayeredFoliagePlacer {
    public static final Codec<PlantopiaCypressFoliagePlacer> CODEC = RecordCodecBuilder.create(instance -> foliagePlacerParts(instance)
        .and(PlantopiaRelativeIntProportion.CODEC.fieldOf("height").forGetter(it -> it.height))
        .and(IntProvider.CODEC.fieldOf("tip_step").forGetter(it -> it.tipStep))
        .apply(instance, PlantopiaCypressFoliagePlacer::new)
    );

    private final PlantopiaRelativeIntProportion height;
    private final IntProvider tipStep;

    public PlantopiaCypressFoliagePlacer(IntProvider radius, IntProvider offset, PlantopiaRelativeIntProportion height, IntProvider tipStep) {
        super(radius, offset);
        this.height = height;
        this.tipStep = tipStep;
    }

    @Override
    protected @NotNull FoliagePlacerType<?> type() {
        return PlantopiaFoliagePlacerTypes.CYPRESS_FOLIAGE_PLACER.get();
    }

    @Override
    protected PlantopiaLayer.LayerProvider getLayerProvider(PlaceContext context, PlantopiaLayerCreator creator) {
        int radius = context.radius();
        int height = context.height();
        boolean doubleAxis = context.hasDoubleTrunk();
        var random = context.random();
        boolean isThin = radius == 1;
        int tipStep = this.tipStep.sample(random);
        int tipHeight = tipStep * 2;

        return row -> {
            if (row < tipStep) return creator.layer(0, doubleAxis, square());
            if (row < tipHeight) return creator.layer(1, doubleAxis, row == tipHeight - 1 ? anyOf(noCorner(), withChance(isThin ? 0.25333334F : 0.4F)) : cross());
            if (row == height - 1) return creator.layer(1, doubleAxis, cross());
            if (row == tipHeight || isThin) return creator.layer(1, doubleAxis, square());
            if (row == tipHeight + 1 || row == height - 2) return creator.layer(radius, doubleAxis, anyOf(cross(), square(0.5F)));
            return creator.layer(radius, doubleAxis, allOf(noCorner(), anyOf(noOutline(), withChance(0.75F))));
        };
    }

    @Override
    public int foliageHeight(RandomSource random, int trunkHeight, TreeConfiguration config) {
        return height.sample(random, trunkHeight);
    }
}
