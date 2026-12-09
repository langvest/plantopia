package by.langvest.plantopia.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.plantopia;

public class PlantopiaBlockTags {
    public static final TagKey<Block> IGNORED_BY_BEES = createBlockTag("ignored_by_bees");
    public static final TagKey<Block> PREFERRED_BY_BEES = createBlockTag("preferred_by_bees");
    public static final TagKey<Block> BONEMEAL_SPREAD_GROWABLE = createBlockTag("bonemeal_spread_growable");
    public static final TagKey<Block> BONEMEAL_SPREAD_ON = createBlockTag("bonemeal_spread_on");
    public static final TagKey<Block> COBBLESTONE_SHARDS = createBlockTag("cobblestone_shards");
    public static final TagKey<Block> COBBLESTONE_SHARD_CAN_GENERATE_ON = createBlockTag("cobblestone_shard_can_generate_on");
    public static final TagKey<Block> TOADSTOOL_CAN_GENERATE_ON = createBlockTag("toadstool_can_generate_on");
    public static final TagKey<Block> BRANCHING_SHRUB_CAN_GENERATE_ON = createBlockTag("branching_shrub_can_generate_on");
    public static final TagKey<Block> TREES_CANNOT_GROW_ON = createBlockTag("trees_cannot_grow_on");
    public static final TagKey<Block> INFESTED_DIRT_CAN_SPREAD_TO = createBlockTag("infested_dirt_can_spread_to");
    public static final TagKey<Block> BREAKS_INTO_AIR_BY_COBBLESTONE_SHARDS = createBlockTag("breaks_into_air_by_cobblestone_shards");
    public static final TagKey<Block> BREAKS_INTO_WATER_BY_COBBLESTONE_SHARDS = createBlockTag("breaks_into_water_by_cobblestone_shards");
    public static final TagKey<Block> SEA_MOSS_REPLACEABLE = createBlockTag("sea_moss_replaceable");
    public static final TagKey<Block> BOULDER_REPLACEABLE = createBlockTag("boulder_replaceable");
    public static final TagKey<Block> GROUND_OVERWORLD = createBlockTag("ground_overworld");
    public static final TagKey<Block> ORES_OVERWORLD = createBlockTag("ores_overworld");
    public static final TagKey<Block> OVERGROWN_BLOCKS = createBlockTag("overgrown_blocks");
    public static final TagKey<Block> BALKS = createBlockTag("balks");
    public static final TagKey<Block> LEAVES_CAN_SURVIVE_ON = createBlockTag("leaves_can_survive_on");
    public static final TagKey<Block> BRANCHING_SHRUB_MAY_PLACE_ON = createBlockTag("branching_shrub_may_place_on");
    public static final TagKey<Block> DUNE_GRASS_MAY_PLACE_ON = createBlockTag("dune_grass_may_place_on");
    public static final TagKey<Block> DEAD_GRASS_MAY_PLACE_ON = createBlockTag("dead_grass_may_place_on");

    public static @NotNull TagKey<Block> createBlockTag(String name) {
        return TagKey.create(Registries.BLOCK, plantopia(name));
    }
}
