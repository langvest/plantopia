package by.langvest.plantopia.worldgen.feature.foliageplacer;

import by.langvest.plantopia.worldgen.feature.PlantopiaFoliagePlacerTypes;
import by.langvest.plantopia.worldgen.util.PlantopiaLayer;
import by.langvest.plantopia.worldgen.util.PlantopiaLayerCreator;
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
public class PlantopiaMapleFoliagePlacer extends PlantopiaLayeredFoliagePlacer {
    public static final Codec<PlantopiaMapleFoliagePlacer> CODEC = RecordCodecBuilder.create(instance -> foliagePlacerParts(instance).apply(instance, PlantopiaMapleFoliagePlacer::new));

    public PlantopiaMapleFoliagePlacer(IntProvider radius, IntProvider offset) {
        super(radius, offset);
    }

    @Override
    protected @NotNull FoliagePlacerType<?> type() {
        return PlantopiaFoliagePlacerTypes.MAPLE_FOLIAGE_PLACER.get();
    }

    @Override
    protected PlantopiaLayer.LayerProvider getLayerProvider(PlaceContext context, PlantopiaLayerCreator creator) {
        int radius = context.radius();
        boolean doubleAxis = context.hasDoubleTrunk();
        int foliageHeight = context.height();

        return row -> {
            if (row == 0) return creator.layer(1, doubleAxis, cross());
            if (row == 1) return creator.layer(radius, doubleAxis, withRangeFactor(0.75F, anyOf(cross(), withRangeOffset(-1, square()), allOf(withChance(0.15F), cross(1)))));
            if (row == foliageHeight - 1) return creator.layer(radius, doubleAxis, withRangeFactor(0.75F, anyOf(cross(), withRangeOffset(-1, square()))));
            return creator.layer(radius, doubleAxis, anyOf(circle(), allOf(withChance(0.35F), cross(1))));
        };
    }

    @Override
    public int foliageHeight(RandomSource random, int trunkHeight, TreeConfiguration config) {
        return 4;
    }
}
