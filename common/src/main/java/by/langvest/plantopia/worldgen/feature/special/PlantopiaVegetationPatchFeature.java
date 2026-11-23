package by.langvest.plantopia.worldgen.feature.special;

import by.langvest.plantopia.worldgen.feature.config.PlantopiaVegetationPatchConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.HashSet;
import java.util.Set;
import java.util.function.ToIntFunction;

/**
 * Feature that generates a patch of blocks on a surface and then populates it with vegetation.
 * This is a refactored version for better readability and maintainability.
 * Now supports underwater generation and placing through non-solid blocks like flowers or grass.
 */
@ParametersAreNonnullByDefault
public class PlantopiaVegetationPatchFeature extends Feature<PlantopiaVegetationPatchConfiguration> {
    public PlantopiaVegetationPatchFeature(Codec<PlantopiaVegetationPatchConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<PlantopiaVegetationPatchConfiguration> context) {
        var level = context.level();
        var config = context.config();
        var random = context.random();
        var origin = context.origin();

        var placementConfig = new PlacementConfig(
            config.xzSpread().sample(random),
            config.ySpread().sample(random),
            config.surface(),
            r -> config.depth().sample(r) + config.bonusDepth().sample(r),
            config.allowedGroundPlacement(),
            config.groundProvider(),
            config.allowedVegetationPlacement(),
            config.vegetationFeature()
        );

        var groundPositions = placeGroundPatch(level, random, origin, config.extraEdgeColumnChance(), placementConfig);
        if (groundPositions.isEmpty()) {
            return false;
        }

        if (config.vegetationChance() > 0.0F) {
            distributeVegetation(level, random, context.chunkGenerator(), config.vegetationChance(), groundPositions, placementConfig);
        }

        return true;
    }

    protected Set<BlockPos> placeGroundPatch(WorldGenLevel level, RandomSource random, BlockPos origin, float extraEdgeColumnChance, PlacementConfig config) {
        var placedPositions = new HashSet<BlockPos>();

        for (int dx = -config.xzSpread; dx <= config.xzSpread; ++dx) {
            for (int dz = -config.xzSpread; dz <= config.xzSpread; ++dz) {
                var isXEdge = dx == -config.xzSpread || dx == config.xzSpread;
                var isZEdge = dz == -config.xzSpread || dz == config.xzSpread;
                var isCorner = isXEdge && isZEdge;

                if (isCorner) continue;

                var isEdge = isXEdge || isZEdge;
                if (isEdge && random.nextFloat() >= extraEdgeColumnChance) {
                    continue;
                }

                var columnTopPos = tryPlaceColumn(level, random, origin, dx, dz, config);
                if (columnTopPos != null) {
                    placedPositions.add(columnTopPos);
                }
            }
        }

        return placedPositions;
    }

    @Nullable
    protected static BlockPos tryPlaceColumn(WorldGenLevel level, RandomSource random, BlockPos origin, int dx, int dz, PlacementConfig config) {
        var columnPos = new BlockPos.MutableBlockPos().setWithOffset(origin, dx, 0, dz);
        var direction = config.surface.getDirection();

        moveToSuitableSurface(level, columnPos, config.ySpread, direction);

        // The predicate checks the environment (air, water, flower) at the found surface.
        if (!config.allowedVegetationPlacement.test(level, columnPos)) {
            return null;
        }

        // Safety check: Even if the predicate allows it, we should never place inside a solid block.
        if (level.getBlockState(columnPos).isCollisionShapeFullBlock(level, columnPos)) {
            return null;
        }

        // The position for the ground block is one block towards the surface direction from the passable block.
        var groundPos = columnPos.move(direction);

        // Check if the ground below is sturdy.
        if (!level.getBlockState(groundPos).isFaceSturdy(level, groundPos, direction.getOpposite())) {
            return null;
        }

        var depth = config.depthProvider.applyAsInt(random);
        var columnTopPos = groundPos.immutable();

        if (placeGroundColumn(level, random, groundPos, depth, config)) {
            return columnTopPos;
        }

        return null;
    }

    public static void moveToSuitableSurface(WorldGenLevel level, BlockPos.MutableBlockPos mutablePos, int searchDistance, Direction surfaceDirection) {
        var oppositeDirection = surfaceDirection.getOpposite();

        // Scan down through passable blocks (air, water, flowers) until we hit solid ground.
        for (int i = 0; i < searchDistance && isPassable(level.getBlockState(mutablePos)); ++i) {
            mutablePos.move(surfaceDirection);
        }

        // Scan back up until we are in a passable block again. This finds the first passable block above the solid ground.
        for (int i = 0; i < searchDistance && !isPassable(level.getBlockState(mutablePos)); ++i) {
            mutablePos.move(oppositeDirection);
        }
    }

    protected static void distributeVegetation(WorldGenLevel level, RandomSource random, ChunkGenerator chunkGenerator, float vegetationChance, Set<BlockPos> groundPositions, PlacementConfig config) {
        for (var groundPos : groundPositions) {
            if (random.nextFloat() < vegetationChance) {
                placeSingleVegetation(level, random, chunkGenerator, groundPos, config);
            }
        }
    }

    protected static void placeSingleVegetation(WorldGenLevel level, RandomSource random, ChunkGenerator chunkGenerator, BlockPos groundPos, PlacementConfig config) {
        var vegetationPos = groundPos.relative(config.surface().getDirection().getOpposite());

        if (config.allowedVegetationPlacement.test(level, vegetationPos)) {
            config.vegetationFeature.value().place(level, chunkGenerator, random, vegetationPos);
        }
    }

    protected static boolean placeGroundColumn(WorldGenLevel level, RandomSource random, BlockPos.MutableBlockPos mutablePos, int depth, PlacementConfig config) {
        for (int i = 0; i < depth; ++i) {
            var existingState = level.getBlockState(mutablePos);

            if (!config.allowedGroundPlacement.test(level, mutablePos) && !isPassable(existingState)) {
                return i > 0;
            }

            var stateToPlace = config.groundProvider.getState(random, mutablePos);

            if (!stateToPlace.is(existingState.getBlock())) {
                level.setBlock(mutablePos, stateToPlace, Block.UPDATE_CLIENTS);
            }

            mutablePos.move(config.surface.getDirection());
        }
        return true;
    }

    /**
     * Checks if a block is "passable", meaning the feature can generate through it.
     * This includes air, liquids, and other non-solid blocks.
     *
     * @return true if the block is considered passable.
     */
    public static boolean isPassable(BlockState state) {
        return !state.canOcclude();
    }

    public record PlacementConfig(
        int xzSpread,
        int ySpread,
        CaveSurface surface,
        ToIntFunction<RandomSource> depthProvider,
        BlockPredicate allowedGroundPlacement,
        BlockStateProvider groundProvider,
        BlockPredicate allowedVegetationPlacement,
        Holder<PlacedFeature> vegetationFeature
    ) {}
}
