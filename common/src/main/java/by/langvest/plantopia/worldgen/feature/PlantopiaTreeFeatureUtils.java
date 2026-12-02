package by.langvest.plantopia.worldgen.feature;

import by.langvest.plantopia.block.PlantopiaBlocks;
import by.langvest.plantopia.block.special.PlantopiaBalkBlock;
import by.langvest.plantopia.block.special.PlantopiaPineconeBlock;
import by.langvest.plantopia.kit.PlantopiaKits;
import by.langvest.plantopia.worldgen.feature.foliageplacer.PlantopiaCypressFoliagePlacer;
import by.langvest.plantopia.worldgen.feature.foliageplacer.PlantopiaLushFoliagePlacer;
import by.langvest.plantopia.worldgen.feature.foliageplacer.PlantopiaMapleFoliagePlacer;
import by.langvest.plantopia.worldgen.feature.foliageplacer.PlantopiaStragglyFoliagePlacer;
import by.langvest.plantopia.worldgen.feature.treedecorator.PlantopiaAlterBaseLogDecorator;
import by.langvest.plantopia.worldgen.feature.treedecorator.PlantopiaBranchDecorator;
import by.langvest.plantopia.worldgen.feature.treedecorator.PlantopiaFruitDecorator;
import by.langvest.plantopia.worldgen.feature.trunkplacer.PlantopiaStraightTrunkPlacer;
import by.langvest.plantopia.worldgen.util.intproportion.PlantopiaIntProportion;
import by.langvest.plantopia.worldgen.util.intproportion.PlantopiaRelativeIntProportion;
import net.minecraft.core.Direction;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BushFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.CherryFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.BeehiveDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.CherryTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.OptionalInt;
import java.util.function.Supplier;

import static by.langvest.plantopia.worldgen.feature.PlantopiaFeatureUtils.*;
import static by.langvest.plantopia.worldgen.util.PlantopiaProviderUtils.*;

/**
 * @see net.minecraft.data.worldgen.features.TreeFeatures
 */
public final class PlantopiaTreeFeatureUtils {
    public static final TreeDecorator BEEHIVE_DECORATOR_002 = new BeehiveDecorator(CHANCE_002);
    public static final TreeDecorator BEEHIVE_DECORATOR_005 = new BeehiveDecorator(CHANCE_005);
    public static final TreeDecorator BEEHIVE_DECORATOR_0002 = new BeehiveDecorator(CHANCE_0002);

    public static final Supplier<TreeDecorator> BIRCH_BASE_LOG_DECORATOR = () -> new PlantopiaAlterBaseLogDecorator(simpleProvider(PlantopiaKits.BIRCH.baseLog.get()));
    public static final Supplier<TreeDecorator> BIRCH_BASE_BALK_DECORATOR = () -> new PlantopiaAlterBaseLogDecorator(simpleProvider(PlantopiaKits.BIRCH.baseBalk.get().defaultBlockState().setValue(BlockStateProperties.PERSISTENT, true)));
    public static final Supplier<TreeDecorator> BIRCH_CATKIN_DECORATOR_055 = () -> new PlantopiaFruitDecorator(CHANCE_055, CHANCE_025, simpleProvider(PlantopiaBlocks.BIRCH_CATKIN.get()), Direction.DOWN);
    public static final Supplier<TreeDecorator> PINE_CONE_DECORATOR_00077 = () -> new PlantopiaFruitDecorator(1.0F, CHANCE_00077, simpleProvider(PlantopiaPineconeBlock.getStateForDirection(Direction.DOWN)), Direction.DOWN);
    public static final Supplier<TreeDecorator> UPWARD_PINE_CONE_DECORATOR_00033 = () -> new PlantopiaFruitDecorator(1.0F, CHANCE_00033, simpleProvider(PlantopiaPineconeBlock.getStateForDirection(Direction.UP)), Direction.UP);
    public static final Supplier<TreeDecorator> UPWARD_PINE_CONE_DECORATOR_00055 = () -> new PlantopiaFruitDecorator(1.0F, CHANCE_00055, simpleProvider(PlantopiaPineconeBlock.getStateForDirection(Direction.UP)), Direction.UP);

    public static final Supplier<TreeDecorator> ASPEN_BRANCH_DECORATOR_008 = () -> PlantopiaBranchDecorator.builder(CHANCE_008, 1)
        .add(PlantopiaIntProportion.fixed(5), weightedProvider(states -> states
            .add(PlantopiaKits.ASPEN.plant.balk.get().defaultBlockState(), 3)
            .add(PlantopiaKits.ASPEN.plant.stub.get().defaultBlockState(), 2)
        ))
        .add(PlantopiaIntProportion.fixed(4), simpleProvider(PlantopiaKits.ASPEN.plant.stub.get()))
        .build();

    public static final Supplier<TreeDecorator> THIN_ASPEN_BRANCH_DECORATOR_01 = () -> PlantopiaBranchDecorator.builder(CHANCE_01, 1)
        .add(PlantopiaIntProportion.fixed(5), weightedProvider(states -> states
            .add(PlantopiaKits.ASPEN.plant.stub.get().defaultBlockState(), 3)
            .add(Blocks.AIR.defaultBlockState(), 2)
        ))
        .add(PlantopiaIntProportion.fixed(4), simpleProvider(Blocks.AIR))
        .build();

//    public static final Supplier<TreeDecorator> BIRCH_BRANCH_DECORATOR_008 = () -> PlantopiaBranchDecorator.builder(CHANCE_008, 1)
//        .add(PlantopiaIntProportion.fixed(5), weightedProvider(states -> states
//            .add(PlantopiaKits.BIRCH.plant.balk.get().defaultBlockState(), 3)
//            .add(PlantopiaKits.BIRCH.plant.stub.get().defaultBlockState(), 2)
//        ))
//        .add(PlantopiaIntProportion.fixed(4), simpleProvider(PlantopiaKits.BIRCH.plant.stub.get()))
//        .build();
//
//    public static final Supplier<TreeDecorator> SUPER_BIRCH_BRANCH_DECORATOR_0075 = () -> PlantopiaBranchDecorator.builder(CHANCE_0075, 1)
//        .add(PlantopiaIntProportion.relative(0.6F, 5), weightedProvider(states -> states
//            .add(PlantopiaKits.BIRCH.plant.balk.get().defaultBlockState(), 3)
//            .add(PlantopiaKits.BIRCH.plant.stub.get().defaultBlockState(), 1)
//        ))
//        .add(PlantopiaIntProportion.relative(0.45F, 4), simpleProvider(PlantopiaKits.BIRCH.plant.stub.get()))
//        .build();
//
//    public static final Supplier<TreeDecorator> THIN_BIRCH_BRANCH_DECORATOR_01 = () -> PlantopiaBranchDecorator.builder(CHANCE_01, 1)
//        .add(PlantopiaIntProportion.fixed(5), weightedProvider(states -> states
//            .add(PlantopiaKits.BIRCH.plant.stub.get().defaultBlockState(), 3)
//            .add(Blocks.AIR.defaultBlockState(), 2)
//        ))
//        .add(PlantopiaIntProportion.fixed(4), simpleProvider(Blocks.AIR))
//        .build();

    public static final Supplier<TreeDecorator> THIN_BIRCH_BRANCH_DECORATOR_0075 = () -> PlantopiaBranchDecorator.builder(CHANCE_0075, 1)
        .add(PlantopiaIntProportion.relative(0.6F, 5), weightedProvider(states -> states
            .add(PlantopiaKits.BIRCH.plant.stub.get().defaultBlockState(), 3)
            .add(Blocks.AIR.defaultBlockState(), 1)
        ))
        .add(PlantopiaIntProportion.relative(0.45F, 4), simpleProvider(Blocks.AIR))
        .build();

    public static final Supplier<TreeDecorator> DARK_OAK_BRANCH_DECORATOR_008 = () -> PlantopiaBranchDecorator.builder(CHANCE_008, 2)
        .add(PlantopiaIntProportion.fixed(5), weightedProvider(states -> states
            .add(PlantopiaKits.DARK_OAK.plant.balk.get().defaultBlockState(), 3)
            .add(PlantopiaKits.DARK_OAK.plant.stub.get().defaultBlockState(), 2)
        ))
        .add(PlantopiaIntProportion.fixed(4), simpleProvider(PlantopiaKits.DARK_OAK.plant.stub.get()))
        .build();

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createCherryTree(Block logBlock, Block leavesBlock) {
        var weightedRandomList = weightedListInt(values -> values
            .add(ConstantInt.of(1), 1)
            .add(ConstantInt.of(2), 1)
            .add(ConstantInt.of(3), 1)
        );
        return new TreeConfiguration.TreeConfigurationBuilder(
            BlockStateProvider.simple(logBlock),
            new CherryTrunkPlacer(7, 1, 0, weightedRandomList, UniformInt.of(2, 4), UniformInt.of(-4, -3), UniformInt.of(-1, 0)),
            BlockStateProvider.simple(leavesBlock),
            new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(5), 0.25F, 0.5F, 0.16666667F, 0.33333334F),
            new TwoLayersFeatureSize(1, 0, 2)
        );
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createSimpleMapleTree(Block logBlock, Block leavesBlock) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            simpleProvider(logBlock), // logBlock
            new PlantopiaStraightTrunkPlacer(
                weightedListInt(values -> values
                    .add(ConstantInt.of(4), 5)
                    .add(ConstantInt.of(5), 2)
                ), // baseHeight
                UniformInt.of(0, 2) // bonusHeight
            ),
            simpleProvider(leavesBlock), // leavesBlock
            new PlantopiaMapleFoliagePlacer(
                ConstantInt.of(3), // foliageRadius
                ConstantInt.of(0) // foliageOffset
            ),
            new TwoLayersFeatureSize(
                4, // startHeight
                0, // lowerRadius
                2 // upperRadius
            )
        );
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createSimpleTree(Block logBlock, Block leavesBlock) {
        return createStraightBlobTree(logBlock, leavesBlock, 4, 2, 0, ConstantInt.of(2));
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createSimpleLushTree(Block logBlock, Block leavesBlock) {
        return createLushTree(
            logBlock, // logBlock
            leavesBlock, // leavesBlock
            weightedListInt(values -> values
                .add(ConstantInt.of(8), 3)
                .add(ConstantInt.of(10), 2)
            ), // baseHeight
            UniformInt.of(0, 2), // bonusHeight
            ConstantInt.of(2), // foliageRadius
            PlantopiaIntProportion.relative(
                ConstantFloat.of(0.925F),
                ConstantInt.of(8),
                ConstantInt.of(10)
            ) // foliageHeight
        );
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createSimpleAspenTree(Block logBlock, Block leavesBlock) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            simpleProvider(logBlock), // logBlock
            new PlantopiaStraightTrunkPlacer(
                weightedListInt(values -> values
                    .add(UniformInt.of(9, 10), 3)
                    .add(UniformInt.of(12, 13), 2)
                ), // baseHeight
                UniformInt.of(0, 2) // bonusHeight
            ),
            simpleProvider(leavesBlock), // leavesBlock
            new PlantopiaCypressFoliagePlacer(
                ConstantInt.of(2), // foliageRadius
                ConstantInt.of(2), // foliageOffset
                PlantopiaIntProportion.relative(
                    UniformFloat.of(0.78F, 0.84F),
                    ConstantInt.of(8)
                ), // foliageHeight
                ConstantInt.of(2) // foliageTipStep
            ),
            new TwoLayersFeatureSize(
                4, // startHeight
                0, // lowerRadius
                2 // upperRadius
            )
        );
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createTinyAspenTree(Block logBlock, Block leavesBlock) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            simpleProvider(logBlock), // logBlock
            new PlantopiaStraightTrunkPlacer(
                ConstantInt.of(4), // baseHeight
                UniformInt.of(0, 2) // bonusHeight
            ),
            simpleProvider(leavesBlock), // leavesBlock
            new PlantopiaCypressFoliagePlacer(
                ConstantInt.of(1), // foliageRadius
                ConstantInt.of(2), // foliageOffset
                PlantopiaIntProportion.relative(
                    weightedListFloat(values -> values
                        .add(ConstantFloat.of(1.0F), 1)
                        .add(ConstantFloat.of(1.2F), 1)
                    ),
                    ConstantInt.of(6)
                ), // foliageHeight
                ConstantInt.of(2) // foliageTipStep
            ),
            new TwoLayersFeatureSize(
                2, // startHeight
                0, // lowerRadius
                1 // upperRadius
            )
        );
    }

    @Contract("_, _ -> new")
    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createThinAspenTree(@NotNull Block balkBlock, Block leavesBlock) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            simpleProvider(PlantopiaBalkBlock.getDirectedStraightState(
                balkBlock.defaultBlockState().setValue(BlockStateProperties.PERSISTENT, true),
                Direction.UP
            )), // logBlock
            new PlantopiaStraightTrunkPlacer(
                weightedListInt(values -> values
                    .add(UniformInt.of(7, 8), 3)
                    .add(UniformInt.of(9, 10), 2)
                ), // baseHeight
                UniformInt.of(0, 2), // bonusHeight
                false // convertDirt
            ),
            simpleProvider(leavesBlock), // leavesBlock
            new PlantopiaCypressFoliagePlacer(
                ConstantInt.of(1), // foliageRadius
                ConstantInt.of(2), // foliageOffset
                PlantopiaIntProportion.relative(
                    ConstantFloat.of(0.8F),
                    ConstantInt.of(6),
                    ConstantInt.of(8)
                ), // foliageHeight
                ConstantInt.of(2) // foliageTipStep
            ),
            new TwoLayersFeatureSize(
                4, // startHeight
                0, // lowerRadius
                1 // upperRadius
            )
        );
    }

    @Contract("_, _ -> new")
    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createThinBirchTree(@NotNull Block balkBlock, Block leavesBlock) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            simpleProvider(PlantopiaBalkBlock.getDirectedStraightState(
                balkBlock.defaultBlockState().setValue(BlockStateProperties.PERSISTENT, true),
                Direction.UP
            )), // logBlock
            new PlantopiaStraightTrunkPlacer(
                weightedListInt(values -> values
                    .add(UniformInt.of(7, 8), 3)
                    .add(UniformInt.of(9, 10), 2)
                ), // baseHeight
                UniformInt.of(0, 2), // bonusHeight
                false // convertDirt
            ),
            simpleProvider(leavesBlock), // leavesBlock
            new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
            new TwoLayersFeatureSize(
                4, // startHeight
                0, // lowerRadius
                1 // upperRadius
            )
        );
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createCypressTree(Block logBlock, Block leavesBlock) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            simpleProvider(logBlock), // logBlock
            new PlantopiaStraightTrunkPlacer(
                UniformInt.of(7, 8), // baseHeight
                UniformInt.of(0, 2) // bonusHeight
            ),
            simpleProvider(leavesBlock), // leavesBlock
            new PlantopiaCypressFoliagePlacer(
                ConstantInt.of(1), // foliageRadius
                ConstantInt.of(3), // foliageOffset
                PlantopiaIntProportion.relative(
                    ConstantFloat.of(1.233334F),
                    ConstantInt.of(8)
                ), // foliageHeight
                ConstantInt.of(3) // foliageTipStep
            ),
            new TwoLayersFeatureSize(
                2, // startHeight
                0, // lowerRadius
                1 // upperRadius
            )
        );
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createBushTree(Block logBlock, Block leavesBlock) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            simpleProvider(logBlock), // logBlock
            new StraightTrunkPlacer(1, 0, 0),
            simpleProvider(leavesBlock), // leavesBlock
            new BushFoliagePlacer(
                ConstantInt.of(2), // foliageRadius
                ConstantInt.of(1), // foliageOffset
                2 // foliageHeight
            ),
            new TwoLayersFeatureSize(0, 0, 0)
        );
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createSpireTree(Block logBlock, Block leavesBlock) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            simpleProvider(logBlock), // logBlock
            new PlantopiaStraightTrunkPlacer(
                UniformInt.of(6, 8), // baseHeight
                UniformInt.of(0, 2) // bonusHeight
            ),
            simpleProvider(leavesBlock), // leavesBlock
            new PlantopiaStragglyFoliagePlacer(
                ConstantInt.of(1), // foliageRadius
                ConstantInt.of(0), // foliageOffset
                PlantopiaIntProportion.relative(
                    UniformFloat.of(0.5F, 0.7F),
                    ConstantInt.of(4)
                ) // foliageHeight
            ),
            new TwoLayersFeatureSize(
                3, // startHeight
                0, // lowerRadius
                1 // upperRadius
            )
        );
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createSimpleFancyTree(Block logBlock, Block leavesBlock) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            BlockStateProvider.simple(logBlock),
            new FancyTrunkPlacer(3, 11, 0),
            BlockStateProvider.simple(leavesBlock),
            new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
            new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
        );
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createBirchTree(Block logBlock, Block leavesBlock) {
        return createStraightBlobTree(logBlock, leavesBlock, 5, 2, 0, ConstantInt.of(2));
    }

    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createSuperBirchTree(Block logBlock, Block leavesBlock) {
        return createStraightBlobTree(logBlock, leavesBlock, 6, 2, 5, ConstantInt.of(2));
    }

    @Contract("_, _, _, _, _, _ -> new")
    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createStraightBlobTree(Block logBlock, Block leavesBlock, int baseHeight, int heightRandA, int heightRandB, IntProvider foliageRadius) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            BlockStateProvider.simple(logBlock),
            new StraightTrunkPlacer(baseHeight, heightRandA, heightRandB),
            BlockStateProvider.simple(leavesBlock),
            new BlobFoliagePlacer(foliageRadius, ConstantInt.of(0), 3),
            new TwoLayersFeatureSize(1, 0, 1)
        );
    }

    @Contract("_, _, _, _, _, _ -> new")
    public static TreeConfiguration.@NotNull TreeConfigurationBuilder createLushTree(Block logBlock, Block leavesBlock, IntProvider baseHeight, IntProvider heightRand, IntProvider foliageRadius, PlantopiaRelativeIntProportion foliageHeight) {
        return new TreeConfiguration.TreeConfigurationBuilder(
            BlockStateProvider.simple(logBlock),
            new PlantopiaStraightTrunkPlacer(baseHeight, heightRand),
            BlockStateProvider.simple(leavesBlock),
            new PlantopiaLushFoliagePlacer(foliageRadius, ConstantInt.of(2), foliageHeight),
            new TwoLayersFeatureSize(4, 0, 2)
        );
    }
}
