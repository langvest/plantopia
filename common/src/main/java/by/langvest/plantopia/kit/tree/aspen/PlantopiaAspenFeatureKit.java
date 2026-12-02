package by.langvest.plantopia.kit.tree.aspen;

import by.langvest.plantopia.kit.special.PlantopiaAbstractTreeFeatureKit;
import by.langvest.plantopia.worldgen.feature.PlantopiaFeatureDeclaration;
import by.langvest.plantopia.worldgen.feature.catalog.PlantopiaFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;
import java.util.function.Supplier;

import static by.langvest.plantopia.util.PlantopiaDictionary.*;
import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.compileNameFrom;
import static by.langvest.plantopia.worldgen.feature.PlantopiaFeatureUtils.*;
import static by.langvest.plantopia.worldgen.feature.PlantopiaTreeFeatureUtils.*;

@ParametersAreNonnullByDefault
public class PlantopiaAspenFeatureKit extends PlantopiaAbstractTreeFeatureKit {
    public final ResourceKey<ConfiguredFeature<?, ?>> tree;
    public final ResourceKey<ConfiguredFeature<?, ?>> treeBees005;
    public final ResourceKey<ConfiguredFeature<?, ?>> treeBees0002;
    public final ResourceKey<ConfiguredFeature<?, ?>> tinyTree;
    public final ResourceKey<ConfiguredFeature<?, ?>> thinTree;

    public PlantopiaAspenFeatureKit(
        String baseName,
        Supplier<Block> log,
        Supplier<Block> leaves,
        Supplier<Block> balk,
        Supplier<Block> stub
    ) {
        super();

        this.tree = PlantopiaFeatures.declareFeature(
            baseName,
            PlantopiaFeatureDeclaration.builder()
                .feature(deciduousTree(context ->
                    createSimpleAspenTree(log.get(), leaves.get())
                        .ignoreVines()
                        .decorators(List.of(ASPEN_BRANCH_DECORATOR_008.get()))
                        .build()
                ))
        );

        this.treeBees005 = PlantopiaFeatures.declareFeature(
            compileNameFrom(baseName, BEES, CHANCE_005),
            PlantopiaFeatureDeclaration.builder()
                .feature(deciduousTree(context ->
                    createSimpleAspenTree(log.get(), leaves.get())
                        .ignoreVines()
                        .decorators(List.of(BEEHIVE_DECORATOR_005, ASPEN_BRANCH_DECORATOR_008.get()))
                        .build()
                ))
        );

        this.treeBees0002 = PlantopiaFeatures.declareFeature(
            compileNameFrom(baseName, BEES, CHANCE_0002),
            PlantopiaFeatureDeclaration.builder()
                .feature(deciduousTree(context ->
                    createSimpleAspenTree(log.get(), leaves.get())
                        .ignoreVines()
                        .decorators(List.of(BEEHIVE_DECORATOR_0002, ASPEN_BRANCH_DECORATOR_008.get()))
                        .build()
                ))
        );

        this.tinyTree = PlantopiaFeatures.declareFeature(
            compileNameFrom(TINY, baseName),
            PlantopiaFeatureDeclaration.builder()
                .feature(deciduousTree(context ->
                    createTinyAspenTree(log.get(), leaves.get())
                        .ignoreVines()
                        .build()
                ))
        );

        this.thinTree = PlantopiaFeatures.declareFeature(
            compileNameFrom(THIN, baseName),
            PlantopiaFeatureDeclaration.builder()
                .feature(deciduousTree(context ->
                    createThinAspenTree(balk.get(), leaves.get())
                        .ignoreVines()
                        .decorators(List.of(THIN_ASPEN_BRANCH_DECORATOR_01.get()))
                        .build()
                ))
        );
    }
}
