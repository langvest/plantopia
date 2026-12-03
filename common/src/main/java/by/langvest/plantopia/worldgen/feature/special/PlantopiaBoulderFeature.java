package by.langvest.plantopia.worldgen.feature.special;

import by.langvest.plantopia.worldgen.feature.config.PlantopiaBoulderConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.function.Consumer;

@ParametersAreNonnullByDefault
public class PlantopiaBoulderFeature extends Feature<PlantopiaBoulderConfiguration> {

    public PlantopiaBoulderFeature(Codec<PlantopiaBoulderConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<PlantopiaBoulderConfiguration> context) {
        var level = context.level();
        var random = context.random();
        var origin = context.origin();
        var config = context.config();

        int offset = config.offset().sample(random);
        int maxBoxes = config.limit().sample(random);

        Queue<BoxInfo> queue = new ArrayDeque<>();
        Set<BlockPos> topBlocks = new HashSet<>();

        int rootWidth = config.width().sample(random);
        int rootHeight = config.height().sample(random);
        var rootPos = getBoxPos(random, origin.above(offset), rootWidth);
        queue.add(new BoxInfo(rootPos, rootWidth, rootHeight));

        int placedBoxes = 0;

        // 5. Основной цикл
        while (!queue.isEmpty() && placedBoxes < maxBoxes) {
            var box = queue.poll();

            if (!isValidBoxSize(box.width, box.height)) {
                continue;
            }

            if (!checkSpace(level, box, config)) {
                continue;
            }

            placeBox(level, random, box, config, topBlocks::add, queue::add);
            placedBoxes++;
        }

        applyCoverage(level, random, topBlocks, config);

        return placedBoxes > 0;
    }

    private boolean checkSpace(WorldGenLevel level, BoxInfo box, PlantopiaBoulderConfiguration config) {
        var mutablePos = new BlockPos.MutableBlockPos();

        for (int dx = 0; dx < box.width(); dx++) {
            for (int dz = 0; dz < box.width(); dz++) {
                int x = box.pos.getX() + dx;
                int z = box.pos.getZ() + dz;

                for (int dy = 0; dy < box.height(); dy++) {
                    int y = box.pos.getY() - dy;
                    mutablePos.set(x, y, z);

                    if (!config.allowedPlacement().test(level, mutablePos)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private boolean isValidBoxSize(int width, int height) {
        return width > 1 && height > 0;
    }

    private void placeBox(WorldGenLevel level, RandomSource random, BoxInfo box, PlantopiaBoulderConfiguration config, Consumer<BlockPos> addTopPos, Consumer<BoxInfo> scheduleChild) {
        var mutablePos = new BlockPos.MutableBlockPos();

        for (int dx = 0; dx < box.width(); dx++) {
            for (int dz = 0; dz < box.width(); dz++) {
                int x = box.pos.getX() + dx;
                int z = box.pos.getZ() + dz;
                boolean isBorder = (dx == 0 || dx == box.width() - 1 || dz == 0 || dz == box.width() - 1);

                if (isBorder && random.nextFloat() < config.childChance()) {
                    boolean falloff = random.nextFloat() < config.falloffChance();

                    int childTopY = box.pos.getY();
                    int childHeight = box.height();
                    int childWidth = config.width().sample(random);

                    if (falloff) {
                        int step = config.falloffStep().sample(random);
                        childTopY -= step;
                        childHeight -= 2 * step;
                    }

                    if (isValidBoxSize(childWidth, childHeight)) {
                        scheduleChild.accept(new BoxInfo(getBoxPos(random, new BlockPos(x, childTopY, z), childWidth), childWidth, childHeight));
                    }
                }

                for (int dy = 0; dy < box.height(); dy++) {
                    int y = box.pos.getY() - dy;
                    mutablePos.set(x, y, z);

                    var state = config.materialProvider().getState(random, mutablePos);
                    level.setBlock(mutablePos, state, Block.UPDATE_CLIENTS);

                    if (dy == 0) {
                        markAboveForPostProcessing(level, mutablePos);
                        addTopPos.accept(mutablePos.immutable());
                    }
                }
            }
        }
    }

    private void applyCoverage(WorldGenLevel level, RandomSource random, Set<BlockPos> topBlocks, PlantopiaBoulderConfiguration config) {
        var coverageProvider = config.coverageProvider().orElse(null);
        if (coverageProvider == null) return;

        var coverageCondition = config.coverageCondition().orElse(BlockPredicate.alwaysTrue());

        for (BlockPos pos : topBlocks) {
            if (!coverageCondition.test(level, pos)) {
                continue;
            }

            var state = coverageProvider.getState(random, pos);
            level.setBlock(pos, state, Block.UPDATE_CLIENTS);
        }
    }

    @Contract("_, _, _ -> new")
    private @NotNull BlockPos getBoxPos(RandomSource random, BlockPos center, int width) {
        int x = center.getX() - width / 2;
        int y = center.getY();
        int z = center.getZ() - width / 2;

        if (width % 2 == 0) {
            return new BlockPos(x + Mth.randomBetweenInclusive(random, 0, 1), y, z + Mth.randomBetweenInclusive(random, 0, 1));
        }
        return new BlockPos(x, y, z);
    }

    private record BoxInfo(BlockPos pos, int width, int height) {}
}