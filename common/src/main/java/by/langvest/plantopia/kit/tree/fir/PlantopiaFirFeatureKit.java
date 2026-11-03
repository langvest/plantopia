package by.langvest.plantopia.kit.tree.fir;

import by.langvest.plantopia.kit.special.PlantopiaKit;
import by.langvest.plantopia.worldgen.feature.PlantopiaFeatureDeclaration;
import by.langvest.plantopia.worldgen.feature.PlantopiaFeatureTypes;
import by.langvest.plantopia.worldgen.feature.catalog.PlantopiaFeatures;
import by.langvest.plantopia.worldgen.feature.config.PlantopiaFirTreeConfiguration;
import by.langvest.plantopia.worldgen.feature.treedecorator.PlantopiaBranchDecorator;
import by.langvest.plantopia.worldgen.util.intproportion.PlantopiaIntProportion;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformFloat;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;
import java.util.function.Supplier;

import static by.langvest.plantopia.util.PlantopiaDictionary.MEGA;
import static by.langvest.plantopia.util.PlantopiaDictionary.TALL;
import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.compileNameFrom;
import static by.langvest.plantopia.worldgen.feature.PlantopiaFeatureUtils.*;
import static by.langvest.plantopia.worldgen.feature.PlantopiaTreeFeatureUtils.UPWARD_PINE_CONE_DECORATOR_001;
import static by.langvest.plantopia.worldgen.util.PlantopiaProviderUtils.simpleProvider;
import static by.langvest.plantopia.worldgen.util.PlantopiaProviderUtils.weightedProvider;

@ParametersAreNonnullByDefault
public class PlantopiaFirFeatureKit extends PlantopiaKit {
    public final ResourceKey<ConfiguredFeature<?, ?>> tree;
    public final ResourceKey<ConfiguredFeature<?, ?>> tallTree;
    public final ResourceKey<ConfiguredFeature<?, ?>> megaTree;

    public PlantopiaFirFeatureKit(
        String baseName,
        Supplier<Block> log,
        Supplier<Block> leaves,
        Supplier<Block> balk,
        Supplier<Block> stub
    ) {
        Supplier<TreeDecorator> tallBranchDecorator = () -> PlantopiaBranchDecorator.builder(CHANCE_01, 1)
            .add(PlantopiaIntProportion.fixed(5), weightedProvider(states -> states
                .add(balk.get().defaultBlockState(), 3)
                .add(stub.get().defaultBlockState(), 2)
            ))
            .add(PlantopiaIntProportion.fixed(4), simpleProvider(stub.get()))
            .build();

        Supplier<TreeDecorator> megaBranchDecorator = () -> PlantopiaBranchDecorator.builder(CHANCE_004, 2)
            .add(PlantopiaIntProportion.relative(0.15F, 6), weightedProvider(states -> states
                .add(balk.get().defaultBlockState(), 3)
                .add(stub.get().defaultBlockState(), 1)
            ))
            .add(PlantopiaIntProportion.relative(0.1F, 4), simpleProvider(stub.get()))
            .build();

        this.tree = PlantopiaFeatures.declareFeature(
            baseName,
            PlantopiaFeatureDeclaration.builder()
                .feature(configuredFeature(PlantopiaFeatureTypes.FIR_TREE, context ->
                    new PlantopiaFirTreeConfiguration(
                        simpleProvider(log.get()),
                        UniformInt.of(9, 11),
                        ConstantInt.of(1),
                        simpleProvider(leaves.get()),
                        PlantopiaIntProportion.relative(
                            UniformFloat.of(0.82F, 0.92F),
                            ConstantInt.of(8),
                            ConstantInt.of(10)
                        ),
                        ConstantInt.of(1),
                        List.of(UPWARD_PINE_CONE_DECORATOR_001.get())
                    )
                ))
        );

        this.tallTree = PlantopiaFeatures.declareFeature(
            compileNameFrom(TALL, baseName),
            PlantopiaFeatureDeclaration.builder()
                .feature(configuredFeature(PlantopiaFeatureTypes.FIR_TREE, context ->
                    new PlantopiaFirTreeConfiguration(
                        simpleProvider(log.get()),
                        UniformInt.of(14, 20),
                        ConstantInt.of(1),
                        simpleProvider(leaves.get()),
                        PlantopiaIntProportion.relative(
                            UniformFloat.of(0.82F, 0.92F),
                            ConstantInt.of(8)
                        ),
                        ConstantInt.of(1),
                        List.of(UPWARD_PINE_CONE_DECORATOR_001.get(), tallBranchDecorator.get())
                    )
                ))
        );

        this.megaTree = PlantopiaFeatures.declareFeature(
            compileNameFrom(MEGA, baseName),
            PlantopiaFeatureDeclaration.builder()
                .feature(configuredFeature(PlantopiaFeatureTypes.FIR_TREE, context ->
                    new PlantopiaFirTreeConfiguration(
                        simpleProvider(log.get()),
                        UniformInt.of(25, 35),
                        ConstantInt.of(2),
                        simpleProvider(leaves.get()),
                        PlantopiaIntProportion.relative(
                            UniformFloat.of(0.76F, 0.84F)
                        ),
                        ConstantInt.of(1),
                        List.of(UPWARD_PINE_CONE_DECORATOR_001.get(), megaBranchDecorator.get())
                    )
                ))
        );
    }
}
