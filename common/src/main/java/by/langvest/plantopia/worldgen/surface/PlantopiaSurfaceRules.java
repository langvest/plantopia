package by.langvest.plantopia.worldgen.surface;

import by.langvest.plantopia.block.PlantopiaBlocks;
import by.langvest.plantopia.event.PlantopiaTerraBlenderEvent;
import by.langvest.plantopia.worldgen.biome.catalog.PlantopiaBiomes;
import by.langvest.plantopia.worldgen.noise.PlantopiaNoises;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import terrablender.api.SurfaceRuleManager;

import static net.minecraft.world.level.levelgen.SurfaceRules.*;

/**
 * @see net.minecraft.data.worldgen.SurfaceRuleData
 */
public class PlantopiaSurfaceRules {
    private static final ConditionSource IS_ABOVE_62 = yBlockCheck(VerticalAnchor.absolute(62), 0);
    private static final ConditionSource IS_ABOVE_63 = yBlockCheck(VerticalAnchor.absolute(63), 0);
    private static final ConditionSource IS_AT_OR_ABOVE_WATER_LEVEL = waterBlockCheck(-1, 0);
    private static final ConditionSource IS_STEEP = steep();

    @Contract(value = "_ -> new", pure = true)
    private static @NotNull ConditionSource gravelNoiseAbove(double value) {
        return noiseCondition(PlantopiaNoises.GRAVEL, value / 8.25F, Double.MAX_VALUE);
    }

    private static @NotNull RuleSource placeDeep(RuleSource topMaterial, RuleSource bottomMaterial) {
        return sequence(
            ifTrue(ON_FLOOR, topMaterial),
            ifTrue(UNDER_FLOOR, topMaterial),
            ifTrue(DEEP_UNDER_FLOOR, bottomMaterial)
        );
    }

    private static @NotNull RuleSource placeDeep(RuleSource material) {
        return placeDeep(material, material);
    }

    @Contract(value = "_ -> new", pure = true)
    private static SurfaceRules.@NotNull ConditionSource surfaceNoiseAbove(double value) {
        return SurfaceRules.noiseCondition(Noises.SURFACE, value / 8.25D, Double.MAX_VALUE);
    }

    public static @NotNull RuleSource overworld() {
        var water = makeStateRule(Blocks.WATER);
        var podzol = makeStateRule(Blocks.PODZOL);
        var coarseDirt = makeStateRule(Blocks.COARSE_DIRT);
        var rottedDirt = makeStateRule(Blocks.ROOTED_DIRT);
        var gravel = makeStateRule(Blocks.GRAVEL);
        var stone = makeStateRule(Blocks.STONE);
        var sand = makeStateRule(Blocks.SAND);
        var sandstone = makeStateRule(Blocks.SANDSTONE);
//        var mud = makeStateRule(Blocks.MUD);
        var peat = makeStateRule(PlantopiaBlocks.PEAT.get());
        var andesite = makeStateRule(Blocks.ANDESITE);
        var tuff = makeStateRule(Blocks.TUFF);

        RuleSource sandOrSandstone = sequence(ifTrue(ON_CEILING, sandstone), sand);
        RuleSource gravelOrStone = sequence(ifTrue(ON_CEILING, stone), gravel);

        RuleSource cragRubble = sequence(
            ifTrue(noiseCondition(PlantopiaNoises.VEIN_1, 0.3D), tuff),
            ifTrue(noiseCondition(PlantopiaNoises.VEIN_2, 0.4D), andesite),
            ifTrue(noiseCondition(PlantopiaNoises.VEIN_3, 0.4D), gravelOrStone),
            stone
        );

        return sequence(
            ifTrue(
                isBiome(PlantopiaBiomes.MOSSY_CRAG),
                placeDeep(cragRubble)
            ),
            ifTrue(
                isBiome(PlantopiaBiomes.RUBY_WOODS),
                sequence(
                    ifTrue(
                        noiseCondition(PlantopiaNoises.GRAVEL, 0.34D, 0.46D),
                        placeDeep(gravelOrStone, stone)
                    ),
                    ifTrue(
                        noiseCondition(PlantopiaNoises.GRAVEL, 0.26D, 0.34D),
                        placeDeep(stone)
                    )
                )
            ),
            ifTrue(
                isBiome(PlantopiaBiomes.FIR_TAIGA),
                sequence(
                    ifTrue(
                        noiseCondition(PlantopiaNoises.COARSE_DIRT, 0.12D, 0.36D),
                        ifTrue(ON_FLOOR, coarseDirt)
                    ),
                    ifTrue(
                        noiseCondition(PlantopiaNoises.COARSE_DIRT, -0.86D, -0.36D),
                        ifTrue(ON_FLOOR, coarseDirt)
                    )
                )
            ),
            ifTrue(isBiome(PlantopiaBiomes.GRAVELLY_RIVER), placeDeep(gravelOrStone, stone)),
            ifTrue(isBiome(PlantopiaBiomes.MUDDY_RIVER), placeDeep(peat, stone)),
            ifTrue(isBiome(PlantopiaBiomes.SANDY_RIVER), placeDeep(sandOrSandstone, sandstone)),
            ifTrue(
                ON_FLOOR,
                sequence(
                    ifTrue(
                        // Marsh water noise
                        isBiome(PlantopiaBiomes.MARSH, PlantopiaBiomes.DEAD_MARSH),
                        ifTrue(
                            IS_ABOVE_62,
                            ifTrue(
                                not(IS_ABOVE_63),
                                ifTrue(
                                    noiseCondition(PlantopiaNoises.MARSH, 0.0D),
                                    water
                                )
                            )
                        )
                    ),
                    ifTrue(
                        isBiome(PlantopiaBiomes.BOREAL_FOREST, PlantopiaBiomes.OLD_GROWTH_OAK_FOREST),
                        ifTrue(
                            noiseCondition(PlantopiaNoises.PODZOL, 0.2D),
                            podzol
                        )
                    ),
                    ifTrue(
                        isBiome(PlantopiaBiomes.SEASONAL_ASPEN_FOREST),
                        ifTrue(
                            noiseCondition(PlantopiaNoises.ROTTED_DIRT, 0.12D),
                            rottedDirt
                        )
                    )
                )
            )
        );
    }

//    public static RuleSource overworldLike(boolean aboveGround, boolean bedrockRoof, boolean bedrockFloor) {
//        // Condition sources
//        ConditionSource isAboveY97 = yBlockCheck(VerticalAnchor.absolute(97), 2);
//        ConditionSource isAboveY256 = yBlockCheck(VerticalAnchor.absolute(256), 0);
//        ConditionSource isBelowY63 = yStartCheck(VerticalAnchor.absolute(63), -1);
//        ConditionSource isAboveY74 = yStartCheck(VerticalAnchor.absolute(74), 1);
//        ConditionSource isAboveY60 = yBlockCheck(VerticalAnchor.absolute(60), 0);
//        ConditionSource isAboveY62 = yBlockCheck(VerticalAnchor.absolute(62), 0);
//        ConditionSource isAboveY63 = yBlockCheck(VerticalAnchor.absolute(63), 0);
//        ConditionSource isWaterAtOrAbove = waterBlockCheck(-1, 0);
//        ConditionSource isWater = waterBlockCheck(0, 0);
//        ConditionSource isWater6BlocksBelow = waterStartCheck(-6, -1);
//        ConditionSource isHole = hole();
//        ConditionSource isFrozenOcean = isBiome(Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN);
//        ConditionSource isSteep = steep();
//        ConditionSource isWarmOrBeach = isBiome(Biomes.WARM_OCEAN, Biomes.BEACH, Biomes.SNOWY_BEACH);
//        ConditionSource isDesert = isBiome(Biomes.DESERT);
//
//        // Surface noise conditions for badlands
//        ConditionSource surfaceNoiseLow = noiseCondition(Noises.SURFACE, -0.909, -0.5454);
//        ConditionSource surfaceNoiseMid = noiseCondition(Noises.SURFACE, -0.1818, 0.1818);
//        ConditionSource surfaceNoiseHigh = noiseCondition(Noises.SURFACE, 0.5454, 0.909);
//
//        // Rule sources
//        RuleSource grassOrDirt = sequence(ifTrue(isWater, GRASS_BLOCK), DIRT);
//        RuleSource sandAndSandstone = sequence(ifTrue(ON_CEILING, SANDSTONE), SAND);
//        RuleSource gravelAndStone = sequence(ifTrue(ON_CEILING, STONE), GRAVEL);
//
//        RuleSource mountainAndBeachMaterial = sequence(
//            ifTrue(
//                isBiome(Biomes.STONY_PEAKS),
//                sequence(
//                    ifTrue(noiseCondition(Noises.CALCITE, -0.0125, 0.0125), CALCITE),
//                    STONE
//                )
//            ),
//            ifTrue(
//                isBiome(Biomes.STONY_SHORE),
//                sequence(
//                    ifTrue(noiseCondition(Noises.GRAVEL, -0.05, 0.05), gravelAndStone),
//                    STONE
//                )
//            ),
//            ifTrue(
//                isBiome(Biomes.WINDSWEPT_HILLS),
//                ifTrue(surfaceNoiseAbove(1.0D), STONE)
//            ),
//            ifTrue(isWarmOrBeach, sandAndSandstone),
//            ifTrue(isDesert, sandAndSandstone),
//            ifTrue(isBiome(Biomes.DRIPSTONE_CAVES), STONE)
//        );
//
//        RuleSource powderSnowLayer = ifTrue(noiseCondition(Noises.POWDER_SNOW, 0.45, 0.58), ifTrue(isWater, POWDER_SNOW));
//        RuleSource thickerPowderSnowLayer = ifTrue(noiseCondition(Noises.POWDER_SNOW, 0.35, 0.6), ifTrue(isWater, POWDER_SNOW));
//
//        RuleSource erodedSurfaceMaterial = sequence(
//            ifTrue(
//                isBiome(Biomes.FROZEN_PEAKS),
//                sequence(
//                    ifTrue(isSteep, PACKED_ICE),
//                    ifTrue(noiseCondition(Noises.PACKED_ICE, -0.5F, 0.2), PACKED_ICE),
//                    ifTrue(noiseCondition(Noises.ICE, -0.0625F, 0.025), ICE),
//                    ifTrue(isWater, SNOW_BLOCK)
//                )
//            ),
//            ifTrue(
//                isBiome(Biomes.SNOWY_SLOPES),
//                sequence(
//                    ifTrue(isSteep, STONE),
//                    powderSnowLayer,
//                    ifTrue(isWater, SNOW_BLOCK)
//                )
//            ),
//            ifTrue(isBiome(Biomes.JAGGED_PEAKS), STONE),
//            ifTrue(isBiome(Biomes.GROVE), sequence(powderSnowLayer, DIRT)),
//            mountainAndBeachMaterial,
//            ifTrue(
//                isBiome(Biomes.WINDSWEPT_SAVANNA),
//                ifTrue(surfaceNoiseAbove(1.75D), STONE)
//            ),
//            ifTrue(
//                isBiome(Biomes.WINDSWEPT_GRAVELLY_HILLS),
//                sequence(
//                    ifTrue(surfaceNoiseAbove(2.0D), gravelAndStone),
//                    ifTrue(surfaceNoiseAbove(1.0D), STONE),
//                    ifTrue(surfaceNoiseAbove(-1.0D), DIRT),
//                    gravelAndStone
//                )
//            ),
//            ifTrue(isBiome(Biomes.MANGROVE_SWAMP), MUD),
//            DIRT
//        );
//
//        RuleSource surfaceMaterial = sequence(
//            ifTrue(
//                isBiome(Biomes.FROZEN_PEAKS),
//                sequence(
//                    ifTrue(isSteep, PACKED_ICE),
//                    ifTrue(noiseCondition(Noises.PACKED_ICE, 0.0F, 0.2), PACKED_ICE),
//                    ifTrue(noiseCondition(Noises.ICE, 0.0F, 0.025), ICE),
//                    ifTrue(isWater, SNOW_BLOCK)
//                )
//            ),
//            ifTrue(
//                isBiome(Biomes.SNOWY_SLOPES),
//                sequence(
//                    ifTrue(isSteep, STONE),
//                    thickerPowderSnowLayer,
//                    ifTrue(isWater, SNOW_BLOCK)
//                )
//            ),
//            ifTrue(
//                isBiome(Biomes.JAGGED_PEAKS),
//                sequence(
//                    ifTrue(isSteep, STONE),
//                    ifTrue(isWater, SNOW_BLOCK)
//                )
//            ),
//            ifTrue(
//                isBiome(Biomes.GROVE),
//                sequence(
//                    thickerPowderSnowLayer,
//                    ifTrue(isWater, SNOW_BLOCK)
//                )
//            ),
//            mountainAndBeachMaterial,
//            ifTrue(
//                isBiome(Biomes.WINDSWEPT_SAVANNA),
//                sequence(
//                    ifTrue(surfaceNoiseAbove(1.75D), STONE),
//                    ifTrue(surfaceNoiseAbove(-0.5D), COARSE_DIRT)
//                )
//            ),
//            ifTrue(
//                isBiome(Biomes.WINDSWEPT_GRAVELLY_HILLS),
//                sequence(
//                    ifTrue(surfaceNoiseAbove(2.0D), gravelAndStone),
//                    ifTrue(surfaceNoiseAbove(1.0D), STONE),
//                    ifTrue(surfaceNoiseAbove(-1.0D), grassOrDirt),
//                    gravelAndStone
//                )
//            ),
//            ifTrue(
//                isBiome(Biomes.OLD_GROWTH_PINE_TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA),
//                sequence(
//                    ifTrue(surfaceNoiseAbove(1.75D), COARSE_DIRT),
//                    ifTrue(surfaceNoiseAbove(-0.95D), PODZOL)
//                )
//            ),
//            ifTrue(isBiome(Biomes.ICE_SPIKES), ifTrue(isWater, SNOW_BLOCK)),
//            ifTrue(isBiome(Biomes.MANGROVE_SWAMP), MUD),
//            ifTrue(isBiome(Biomes.MUSHROOM_FIELDS), MYCELIUM),
//            grassOrDirt
//        );
//
//        RuleSource overworldSurfaceRules = sequence(
//            // Floor-specific rules
//            ifTrue(
//                ON_FLOOR,
//                sequence(
//                    ifTrue(
//                        isBiome(Biomes.WOODED_BADLANDS),
//                        ifTrue(
//                            isAboveY97,
//                            sequence(
//                                ifTrue(surfaceNoiseLow, COARSE_DIRT),
//                                ifTrue(surfaceNoiseMid, COARSE_DIRT),
//                                ifTrue(surfaceNoiseHigh, COARSE_DIRT),
//                                grassOrDirt
//                            )
//                        )
//                    ),
//                    ifTrue(
//                        isBiome(Biomes.SWAMP),
//                        ifTrue(
//                            isAboveY62,
//                            ifTrue(
//                                not(isAboveY63),
//                                ifTrue(noiseCondition(Noises.SWAMP, 0.0D), WATER)
//                            )
//                        )
//                    ),
//                    ifTrue(
//                        isBiome(Biomes.MANGROVE_SWAMP),
//                        ifTrue(
//                            isAboveY60,
//                            ifTrue(
//                                not(isAboveY63),
//                                ifTrue(noiseCondition(Noises.SWAMP, 0.0D), WATER)
//                            )
//                        )
//                    )
//                )
//            ),
//            // Badlands-specific rules
//            ifTrue(
//                isBiome(Biomes.BADLANDS, Biomes.ERODED_BADLANDS, Biomes.WOODED_BADLANDS),
//                sequence(
//                    ifTrue(
//                        ON_FLOOR,
//                        sequence(
//                            ifTrue(isAboveY256, ORANGE_TERRACOTTA),
//                            ifTrue(
//                                isAboveY74,
//                                sequence(
//                                    ifTrue(surfaceNoiseLow, TERRACOTTA),
//                                    ifTrue(surfaceNoiseMid, TERRACOTTA),
//                                    ifTrue(surfaceNoiseHigh, TERRACOTTA),
//                                    bandlands()
//                                )
//                            ),
//                            ifTrue(
//                                isWaterAtOrAbove,
//                                sequence(ifTrue(ON_CEILING, RED_SANDSTONE), RED_SAND)
//                            ),
//                            ifTrue(not(isHole), ORANGE_TERRACOTTA),
//                            ifTrue(isWater6BlocksBelow, WHITE_TERRACOTTA),
//                            gravelAndStone
//                        )
//                    ),
//                    ifTrue(
//                        isBelowY63,
//                        sequence(
//                            ifTrue(
//                                isAboveY63,
//                                ifTrue(not(isAboveY74), ORANGE_TERRACOTTA)
//                            ),
//                            bandlands()
//                        )
//                    ),
//                    ifTrue(
//                        UNDER_FLOOR,
//                        ifTrue(isWater6BlocksBelow, WHITE_TERRACOTTA)
//                    )
//                )
//            ),
//            // Water-related rules
//            ifTrue(
//                ON_FLOOR,
//                ifTrue(
//                    isWaterAtOrAbove,
//                    sequence(
//                        ifTrue(
//                            isFrozenOcean,
//                            ifTrue(
//                                isHole,
//                                sequence(
//                                    ifTrue(isWater, AIR),
//                                    ifTrue(temperature(), ICE),
//                                    WATER
//                                )
//                            )
//                        ),
//                        surfaceMaterial
//                    )
//                )
//            ),
//            ifTrue(
//                isWater6BlocksBelow,
//                sequence(
//                    ifTrue(
//                        ON_FLOOR,
//                        ifTrue(
//                            isFrozenOcean,
//                            ifTrue(isHole, WATER)
//                        )
//                    ),
//                    ifTrue(UNDER_FLOOR, erodedSurfaceMaterial),
//                    ifTrue(isWarmOrBeach, ifTrue(DEEP_UNDER_FLOOR, SANDSTONE)),
//                    ifTrue(isDesert, ifTrue(VERY_DEEP_UNDER_FLOOR, SANDSTONE))
//                )
//            ),
//            // Default floor rules
//            ifTrue(
//                ON_FLOOR,
//                sequence(
//                    ifTrue(isBiome(Biomes.FROZEN_PEAKS, Biomes.JAGGED_PEAKS), STONE),
//                    ifTrue(isBiome(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), sandAndSandstone),
//                    gravelAndStone
//                )
//            )
//        );
//
//        ImmutableList.Builder<RuleSource> builder = ImmutableList.builder();
//        if (bedrockRoof) {
//            builder.add(ifTrue(not(verticalGradient("bedrock_roof", VerticalAnchor.belowTop(5), VerticalAnchor.top())), BEDROCK));
//        }
//
//        if (bedrockFloor) {
//            builder.add(ifTrue(verticalGradient("bedrock_floor", VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(5)), BEDROCK));
//        }
//
//        RuleSource finalRules = ifTrue(abovePreliminarySurface(), overworldSurfaceRules);
//        builder.add(aboveGround ? finalRules : overworldSurfaceRules);
//        builder.add(ifTrue(verticalGradient("deepslate", VerticalAnchor.absolute(0), VerticalAnchor.absolute(8)), DEEPSLATE));
//
//        return sequence(builder.build().toArray(RuleSource[]::new));
//    }

    public static void setup(PlantopiaTerraBlenderEvent.@NotNull SurfaceRules event) {
        event.register(SurfaceRuleManager.RuleCategory.OVERWORLD, overworld());
    }

    @Contract("_ -> new")
    protected static @NotNull RuleSource makeStateRule(@NotNull Block block) {
        return state(block.defaultBlockState());
    }
}
