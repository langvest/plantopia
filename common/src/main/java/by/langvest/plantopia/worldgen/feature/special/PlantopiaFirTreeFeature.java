package by.langvest.plantopia.worldgen.feature.special;

import by.langvest.plantopia.block.PlantopiaDirtUtils;
import by.langvest.plantopia.util.helper.PlantopiaBlockHelper;
import by.langvest.plantopia.worldgen.feature.config.PlantopiaFirTreeConfiguration;
import by.langvest.plantopia.worldgen.util.PlantopiaLayer;
import by.langvest.plantopia.worldgen.util.PlantopiaLayerCreator;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

import static by.langvest.plantopia.worldgen.util.PlantopiaTemplate.*;

@ParametersAreNonnullByDefault
public class PlantopiaFirTreeFeature extends PlantopiaAbstractTreeFeature<PlantopiaFirTreeConfiguration> {
    public PlantopiaFirTreeFeature(Codec<PlantopiaFirTreeConfiguration> codec) {
        super(codec);
    }

    @Override
    protected List<TreeModifier> getTreePipeline(FeaturePlaceContext<PlantopiaFirTreeConfiguration> context) {
        var config = context.config();

        return List.of(
            makeFirStructure(config),
            applyDecorators(config.decorators()),
            updateLeaves()
        );
    }

    @Contract(pure = true)
    protected static @NotNull TreeModifier makeFirStructure(PlantopiaFirTreeConfiguration config) {
        return (context, pool, setter) -> {
            var level = context.level();
            var random = context.random();
            var origin = context.origin();

            int trunkHeight = config.trunkHeight().sample(random);
            int foliageHeight = config.foliageHeight().sample(random, trunkHeight);
            int foliageOffset = config.foliageOffset().sample(random);
            int maxTrunkWidth = config.trunkWidth().sample(random);
            int totalTreeHeight = trunkHeight + 1 + Math.max(foliageOffset, -1);
            int baseTrunkHeight = totalTreeHeight - foliageHeight;
            var trunkWidthProvider = createTreeTrunkWidthProvider(totalTreeHeight, maxTrunkWidth);

            if (!checkSpace(level, origin, totalTreeHeight, baseTrunkHeight, trunkWidthProvider)) {
                return false;
            }

            var foliageAttachment = placeTrunk(level, random, origin, trunkHeight, trunkWidthProvider, setter, config);
            placeFoliage(random, foliageAttachment, trunkHeight, foliageHeight, foliageOffset, trunkWidthProvider, setter, config);
            return true;
        };
    }

    protected static int calculateTrunkWidth(int deltaHeightFromBase, int totalHeight, int maxTrunkWidth) {
        int width = (maxTrunkWidth * (totalHeight - deltaHeightFromBase) / totalHeight) + 1;
        return Mth.clamp(width, 1, maxTrunkWidth);
    }

    protected record TreeTrunkWidthInfo(int width, int begin, int end) {
        @Contract("_ -> new")
        protected static @NotNull TreeTrunkWidthInfo of(int width) {
            return new TreeTrunkWidthInfo(width, Mth.ceil(0.25D - width / 2.0D), Mth.floor(0.25D + width / 2.0D));
        }
    }

    protected interface TreeTrunkWidthProvider {
        TreeTrunkWidthInfo provide(int deltaHeightFromBase);
    }

    @Contract(pure = true)
    protected static @NotNull TreeTrunkWidthProvider createTreeTrunkWidthProvider(int totalTreeHeight, int maxTrunkWidth) {
        return deltaHeightFromBase -> TreeTrunkWidthInfo.of(calculateTrunkWidth(deltaHeightFromBase, totalTreeHeight, maxTrunkWidth));
    }

    protected static boolean checkSpace(LevelAccessor level, BlockPos trunkOrigin, int totalTreeHeight, int baseTrunkHeight, TreeTrunkWidthProvider trunkWidthProvider) {
        if (trunkOrigin.getY() + totalTreeHeight >= level.getMaxBuildHeight()) {
            return false;
        }

        var mutablePos = new BlockPos.MutableBlockPos();

        for (int dy = 0; dy <= totalTreeHeight; dy++) {
            var trunkInfo = trunkWidthProvider.provide(dy);
            int scanBegin = (dy <= baseTrunkHeight ? trunkInfo.begin : trunkInfo.begin - 1);
            int scanEnd = (dy <= baseTrunkHeight ? trunkInfo.end : trunkInfo.end + 1);

            for (int dx = scanBegin; dx <= scanEnd; dx++) {
                for (int dz = scanBegin; dz <= scanEnd; dz++) {
                    mutablePos.setWithOffset(trunkOrigin, dx, dy, dz);

                    if (!TreeFeature.validTreePos(level, mutablePos)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    protected static FoliagePlacer.@NotNull FoliageAttachment placeTrunk(
        WorldGenLevel level,
        RandomSource random,
        BlockPos origin,
        int trunkHeight,
        TreeTrunkWidthProvider trunkWidthProvider,
        TreeBlockSetter setter,
        PlantopiaFirTreeConfiguration config
    ) {
        var mutablePos = new BlockPos.MutableBlockPos();
        int foliageCoverHeight = Mth.randomBetweenInclusive(random, 0, 2);

        for (int dy = 0; dy < trunkHeight; dy++) {
            var trunkInfo = trunkWidthProvider.provide(dy);

            for (int dx = trunkInfo.begin; dx <= trunkInfo.end; dx++) {
                for (int dz = trunkInfo.begin; dz <= trunkInfo.end; dz++) {
                    if (dy == 0) {
                        mutablePos.setWithOffset(origin, dx, -1, dz);
                        var stateBelow = level.getBlockState(mutablePos);
                        if (PlantopiaBlockHelper.isAirOrFluid(stateBelow) || stateBelow.is(BlockTags.REPLACEABLE_BY_TREES) || PlantopiaDirtUtils.canConvertToDirt(stateBelow) || !stateBelow.isSolidRender(level, mutablePos)) {
                            setter.root().accept(mutablePos, PlantopiaDirtUtils.getCorrespondingState(stateBelow, Blocks.DIRT.defaultBlockState()));
                        }
                    }

                    mutablePos.setWithOffset(origin, dx, dy, dz);

                    if (dy > trunkHeight - 1 - foliageCoverHeight) {
                        setter.foliage().setSafely(mutablePos, config.foliageProvider().getState(random, mutablePos));
                    } else {
                        setter.trunk().accept(mutablePos, config.trunkProvider().getState(random, mutablePos));
                    }
                }
            }
        }

        return new FoliagePlacer.FoliageAttachment(mutablePos.set(origin.getX(), mutablePos.getY() + 1, origin.getZ()), 0, false);
    }

    protected static void placeFoliage(
        RandomSource random,
        FoliagePlacer.FoliageAttachment attachment,
        int trunkHeight,
        int foliageHeight,
        int foliageOffset,
        TreeTrunkWidthProvider trunkWidthProvider,
        TreeBlockSetter setter,
        PlantopiaFirTreeConfiguration config
    ) {
        // Phase A: compute radii + detect big tree in one pass
        int[] radii = new int[foliageHeight];
        boolean hasBigBranches = false;

        for (int row = 0; row < foliageHeight; row++) {
            int pattern = row % 3;
            int grow = Math.min((row + 3) / 3, 6);
            int shrink = 3 + foliageHeight - row;
            int radius = Math.min(grow, Math.min(shrink, 6));
            if (pattern != 0 && radius >= 4) hasBigBranches = true;
            radii[row] = radius;
        }

        int effectiveHeight = foliageHeight;

        // Phase B: normalize sections of 3, starting from the first section containing a big branch
        if (hasBigBranches) {
            // Drop incomplete tail
            effectiveHeight = foliageHeight - (foliageHeight % 3);

            // Find first section (of 3) containing a radius >= 4
            int startSection = -1;
            for (int row = 0; row < effectiveHeight; row += 3) {
                if (radii[row] >= 4 || radii[row + 1] >= 4 || radii[row + 2] >= 4) {
                    startSection = row;
                    break;
                }
            }

            if (startSection != -1) {
                // Normalize sections from startSection to the end
                for (int row = startSection; row < effectiveHeight; row += 3) {
                    int sum = radii[row] + radii[row + 1] + radii[row + 2];
                    int avg = Math.round(sum / 3.0F);
                    int normalized = Math.max(avg, 4);
                    radii[row] = normalized;
                    radii[row + 1] = normalized;
                    radii[row + 2] = normalized;
                }
            }
        }

        var foliageApexPos = attachment.pos().offset(0, foliageOffset, 0);
        var mutablePos = new BlockPos.MutableBlockPos();
        var layerCreator = new PlantopiaLayerCreator(config.foliageProvider()::getState, setter.foliage()::setSafely);

        // Phase C: place
        for (int row = 0; row < effectiveHeight; row++) {
            mutablePos.setWithOffset(foliageApexPos, 0, -row, 0);
            var trunkInfo = trunkWidthProvider.provide(trunkHeight + foliageOffset - row);
            placeFoliageRow(random, mutablePos, row, radii[row], foliageHeight, trunkInfo, setter, layerCreator, config);
        }
    }

    protected static void placeFoliageRow(
        RandomSource random,
        BlockPos center,
        int row,
        int radius,
        int foliageHeight,
        TreeTrunkWidthInfo trunkInfo,
        TreeBlockSetter setter,
        PlantopiaLayerCreator layerCreator,
        PlantopiaFirTreeConfiguration config
    ) {
        int pattern = row % 3;

        if (radius >= 4 && pattern >= 1) {
            if (pattern == 2) {
                placeBranchRow(random, center.offset(trunkInfo.begin, 0, trunkInfo.begin), radius, Direction.NORTH, setter, config);
                placeBranchRow(random, center.offset(trunkInfo.end, 0, trunkInfo.begin), radius, Direction.EAST, setter, config);
                placeBranchRow(random, center.offset(trunkInfo.end, 0, trunkInfo.end), radius, Direction.SOUTH, setter, config);
                placeBranchRow(random, center.offset(trunkInfo.begin, 0, trunkInfo.end), radius, Direction.WEST, setter, config);
            } else { // pattern == 1
                // Fill the "body" of the crown on this layer (the square of the trunk) so that there is no void.
                for (int dx = trunkInfo.begin; dx <= trunkInfo.end + 1; dx++) {
                    for (int dz = trunkInfo.begin; dz <= trunkInfo.end + 1; dz++) {
                        var pos = center.offset(dx, 0, dz);
                        setter.foliage().setSafely(pos, config.foliageProvider().getState(random, pos));
                    }
                }
            }
            return;
        }

        PlantopiaLayer.printRow(random, center, getFoliageLayer(row, radius, foliageHeight, trunkInfo.width % 2 == 0, layerCreator));
    }

    protected static @NotNull PlantopiaLayer getFoliageLayer(int row, int radius, int foliageHeight, boolean doubleAxis, PlantopiaLayerCreator creator) {
        int pattern = row % 3;

        int layerRadius = switch (pattern) {
            case 0 -> (int) (radius * 0.4F);
            case 1 -> (int) (radius * 0.75F);
            default -> radius;
        };

        int crossRadius = 0;

        if (pattern == 2) {
            crossRadius = (int) Mth.clamp(row * 0.25F, 0, 1);
        } else if (pattern == 1 && row == foliageHeight - 1) {
            crossRadius = 1;
        }

        return creator.layer(layerRadius, doubleAxis, anyOf(cross(crossRadius), withRangeOffset(-1, square())));
    }

    protected static void placeBranchRow(
        RandomSource random,
        BlockPos branchOrigin,
        int distance,
        Direction direction,
        TreeBlockSetter setter,
        PlantopiaFirTreeConfiguration config
    ) {
        var mutablePos = new BlockPos.MutableBlockPos();
        var sideways = direction.getCounterClockWise();

        for (int i = 1; i <= distance; i++) {
            var branchPos = branchOrigin.relative(direction, i);

            if (distance - i >= 3) {
                int leafRange = distance - i >= 5 ? 2 : 1;
                for (int j = -leafRange; j <= leafRange; j++) {
                    mutablePos.setWithOffset(branchPos, 0, 1, 0).move(sideways, j);
                    setter.foliage().setSafely(mutablePos, config.foliageProvider().getState(random, mutablePos));
                }

                var logState = config.trunkProvider().getState(random, branchPos);

                if (logState.hasProperty(BlockStateProperties.AXIS)) {
                    logState = logState.setValue(BlockStateProperties.AXIS, direction.getAxis());
                }

                setter.trunk().setSafely(branchPos, logState);
            }

            if (distance - i > 1) {
                mutablePos.setWithOffset(branchPos, 0, 1, 0);
                setter.foliage().setSafely(mutablePos, config.foliageProvider().getState(random, mutablePos));
            }

            int leafRange = i == distance ? 1 : distance - i >= 3 ? 3 : 2;
            for (int j = -leafRange; j <= leafRange; j++) {
                if (i < distance || random.nextFloat() < 0.25F) {
                    mutablePos.set(branchPos).move(sideways, j);
                    setter.foliage().setSafely(mutablePos, config.foliageProvider().getState(random, mutablePos));
                }
            }
        }
    }
}
