package by.langvest.plantopia.worldgen.zone.special;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.function.Consumer;

/**
 * <code>continentalness</code> - low to generate near coasts, far to generate away from coasts.<br/>
 * <code>erosion</code> - low is hilly terrain, high is flat terrain.
 */
@ParametersAreNonnullByDefault
public class PlantopiaVanillaOverworldZone extends PlantopiaOverworldZone {
    /* VANILLA BIOMES *************************************************************************************************/

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] VANILLA_OCEANS = new ResourceKey[][]{
        { Biomes.DEEP_FROZEN_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN, Biomes.WARM_OCEAN },
        { Biomes.FROZEN_OCEAN, Biomes.COLD_OCEAN, Biomes.OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.WARM_OCEAN }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] VANILLA_MIDDLE_BIOMES = new ResourceKey[][]{
        { Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.TAIGA },
        { Biomes.PLAINS, Biomes.PLAINS, Biomes.FOREST, Biomes.TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA },
        { Biomes.FLOWER_FOREST, Biomes.PLAINS, Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST },
        { Biomes.SAVANNA, Biomes.SAVANNA, Biomes.FOREST, Biomes.JUNGLE, Biomes.JUNGLE },
        { Biomes.DESERT, Biomes.DESERT, Biomes.DESERT, Biomes.DESERT, Biomes.DESERT }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] VANILLA_MIDDLE_ALTERNATE_BIOMES = new ResourceKey[][]{
        { Biomes.ICE_SPIKES, null, Biomes.SNOWY_TAIGA, null, null },
        { null, null, null, null, Biomes.OLD_GROWTH_PINE_TAIGA },
        { Biomes.SUNFLOWER_PLAINS, null, null, Biomes.OLD_GROWTH_BIRCH_FOREST, null },
        { null, null, Biomes.PLAINS, Biomes.SPARSE_JUNGLE, Biomes.BAMBOO_JUNGLE },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] VANILLA_PLATEAU_BIOMES = new ResourceKey[][]{
        { Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.SNOWY_TAIGA },
        { Biomes.MEADOW, Biomes.MEADOW, Biomes.FOREST, Biomes.TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA },
        { Biomes.MEADOW, Biomes.MEADOW, Biomes.MEADOW, Biomes.MEADOW, Biomes.DARK_FOREST },
        { Biomes.SAVANNA_PLATEAU, Biomes.SAVANNA_PLATEAU, Biomes.FOREST, Biomes.FOREST, Biomes.JUNGLE },
        { Biomes.BADLANDS, Biomes.BADLANDS, Biomes.BADLANDS, Biomes.WOODED_BADLANDS, Biomes.WOODED_BADLANDS }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] VANILLA_PLATEAU_ALTERNATE_BIOMES = new ResourceKey[][]{
        { Biomes.ICE_SPIKES, null, null, null, null },
        { null, null, Biomes.MEADOW, Biomes.MEADOW, Biomes.OLD_GROWTH_PINE_TAIGA },
        { null, null, Biomes.FOREST, Biomes.BIRCH_FOREST, null },
        { null, null, null, null, null },
        { Biomes.ERODED_BADLANDS, Biomes.ERODED_BADLANDS, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] VANILLA_SHATTERED_BIOMES = new ResourceKey[][]{
        { Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST },
        { Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST },
        { Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_FOREST },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    /* ADD BIOMES *****************************************************************************************************/

    public PlantopiaVanillaOverworldZone(ResourceLocation name, int weight) {
        super(name, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        addOffCoastBiomes(mapper);
        addInlandBiomes(mapper);
        addUndergroundBiomes(mapper);
    }

    /* OFF COAST BIOMES ***********************************************************************************************/

    protected void addOffCoastBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        for (int i = 0; i < temperatures.length; i++) {
            Climate.Parameter temperature = temperatures[i];

            addSurfaceBiome(mapper, temperature, FULL_RANGE, deepOceanContinentalness, FULL_RANGE, FULL_RANGE, 0.0F, pickDeepOceanBiome(i));
            addSurfaceBiome(mapper, temperature, FULL_RANGE, oceanContinentalness, FULL_RANGE, FULL_RANGE, 0.0F, pickOceanBiome(i));

            for (int j = 0; j < humidities.length; j++) {
                Climate.Parameter humidity = humidities[j];

                addSurfaceBiome(mapper, temperature, humidity, islandContinentalness, FULL_RANGE, FULL_RANGE, 0.0F, pickIslandBiome(i, j));
            }
        }
    }

    /* INLAND BIOMES ******************************************/

    protected void addInlandBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
		/*
		 A weirdness range (second parameter of functions below) is needed to specify a certain inland slice in
		 a repeating triangle wave fashion:

		 1                                     2
		 |        PEAKS                        |     PEAKS
		 |    HIGH     HIGH                    | HIGH     HIGH
		 | MID             MID             MID |              MID
		 |                    LOW       LOW    |
		 |                       VALLEYS       |
		 */

        /* FIRST CYCLE *************************************/

        addMidSlice(mapper, Climate.Parameter.span(-1.0F, -0.93333334F));
        addHighSlice(mapper, Climate.Parameter.span(-0.93333334F, -0.7666667F));
        addPeaks(mapper, Climate.Parameter.span(-0.7666667F, -0.56666666F));
        addHighSlice(mapper, Climate.Parameter.span(-0.56666666F, -0.4F));
        addMidSlice(mapper, Climate.Parameter.span(-0.4F, -0.26666668F));
        addLowSlice(mapper, Climate.Parameter.span(-0.26666668F, -0.05F));
        addValleys(mapper, Climate.Parameter.span(-0.05F, 0.05F));
        addLowSlice(mapper, Climate.Parameter.span(0.05F, 0.26666668F));
        addMidSlice(mapper, Climate.Parameter.span(0.26666668F, 0.4F));

        /* TRUNCATED SECOND CYCLE *************************************/

        addHighSlice(mapper, Climate.Parameter.span(0.4F, 0.56666666F));
        addPeaks(mapper, Climate.Parameter.span(0.56666666F, 0.7666667F));
        addHighSlice(mapper, Climate.Parameter.span(0.7666667F, 0.93333334F));
        addMidSlice(mapper, Climate.Parameter.span(0.93333334F, 1.0F));
    }

    /* UNDERGROUND BIOMES **********************************************************************************************/

    protected void addUndergroundBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        addUndergroundBiome(mapper, FULL_RANGE, FULL_RANGE, Climate.Parameter.span(0.8F, 1.0F), FULL_RANGE, FULL_RANGE, 0.0F, Biomes.DRIPSTONE_CAVES);
        addUndergroundBiome(mapper, FULL_RANGE, Climate.Parameter.span(0.7F, 1.0F), FULL_RANGE, FULL_RANGE, FULL_RANGE, 0.0F, Biomes.LUSH_CAVES);
    }

    /* INLAND BIOMES SLICES ********************************************************************************************/

    @SuppressWarnings("DuplicatedCode")
    protected void addPeaks(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper, Climate.Parameter weirdness) {
        for (int i = 0; i < temperatures.length; i++) {
            Climate.Parameter temperature = temperatures[i];

            for (int j = 0; j < humidities.length; j++) {
                Climate.Parameter humidity = humidities[j];

                ResourceKey<Biome> middleBiome = pickMiddleBiome(i, j, weirdness);
                ResourceKey<Biome> middleBiomeOrBadlandsIfHot = pickMiddleBiomeOrBadlandsIfHot(i, j, weirdness);
                ResourceKey<Biome> middleBiomeOrBadlandsIfHotOrSlopeIfCold = pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, weirdness);
                ResourceKey<Biome> plateauBiome = pickPlateauBiome(i, j, weirdness);
                ResourceKey<Biome> shatteredBiome = pickShatteredBiome(i, j, weirdness);
                ResourceKey<Biome> windsweptSavannaBiome = maybePickWindsweptSavannaBiome(i, j, weirdness, shatteredBiome);
                ResourceKey<Biome> peakBiome = pickPeakBiome(i, j, weirdness);

                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, farInlandContinentalness), erosions[0], weirdness, 0.0F, peakBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, nearInlandContinentalness), erosions[1], weirdness, 0.0F, middleBiomeOrBadlandsIfHotOrSlopeIfCold);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), erosions[1], weirdness, 0.0F, peakBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, nearInlandContinentalness), Climate.Parameter.span(erosions[2], erosions[3]), weirdness, 0.0F, middleBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), erosions[2], weirdness, 0.0F, plateauBiome);
                addSurfaceBiome(mapper, temperature, humidity, midInlandContinentalness, erosions[3], weirdness, 0.0F, middleBiomeOrBadlandsIfHot);
                addSurfaceBiome(mapper, temperature, humidity, farInlandContinentalness, erosions[3], weirdness, 0.0F, plateauBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, farInlandContinentalness), erosions[4], weirdness, 0.0F, middleBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, nearInlandContinentalness), erosions[5], weirdness, 0.0F, windsweptSavannaBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), erosions[5], weirdness, 0.0F, shatteredBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, farInlandContinentalness), erosions[6], weirdness, 0.0F, middleBiome);
            }
        }
    }

    @SuppressWarnings("DuplicatedCode")
    protected void addHighSlice(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper, Climate.Parameter weirdness) {
        for (int i = 0; i < temperatures.length; i++) {
            Climate.Parameter temperature = temperatures[i];

            for (int j = 0; j < humidities.length; j++) {
                Climate.Parameter humidity = humidities[j];

                ResourceKey<Biome> middleBiome = pickMiddleBiome(i, j, weirdness);
                ResourceKey<Biome> middleBiomeOrBadlandsIfHot = pickMiddleBiomeOrBadlandsIfHot(i, j, weirdness);
                ResourceKey<Biome> middleBiomeOrBadlandsIfHotOrSlopeIfCold = pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, weirdness);
                ResourceKey<Biome> plateauBiome = pickPlateauBiome(i, j, weirdness);
                ResourceKey<Biome> shatteredBiome = pickShatteredBiome(i, j, weirdness);
                ResourceKey<Biome> windsweptSavannaBiome = maybePickWindsweptSavannaBiome(i, j, weirdness, middleBiome);
                ResourceKey<Biome> slopeBiome = pickSlopeBiome(i, j, weirdness);
                ResourceKey<Biome> peakBiome = pickPeakBiome(i, j, weirdness);

                addSurfaceBiome(mapper, temperature, humidity, coastContinentalness, Climate.Parameter.span(erosions[0], erosions[1]), weirdness, 0.0F, middleBiome);
                addSurfaceBiome(mapper, temperature, humidity, nearInlandContinentalness, erosions[0], weirdness, 0.0F, slopeBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), erosions[0], weirdness, 0.0F, peakBiome);
                addSurfaceBiome(mapper, temperature, humidity, nearInlandContinentalness, erosions[1], weirdness, 0.0F, middleBiomeOrBadlandsIfHotOrSlopeIfCold);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), erosions[1], weirdness, 0.0F, slopeBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, nearInlandContinentalness), Climate.Parameter.span(erosions[2], erosions[3]), weirdness, 0.0F, middleBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), erosions[2], weirdness, 0.0F, plateauBiome);
                addSurfaceBiome(mapper, temperature, humidity, midInlandContinentalness, erosions[3], weirdness, 0.0F, middleBiomeOrBadlandsIfHot);
                addSurfaceBiome(mapper, temperature, humidity, farInlandContinentalness, erosions[3], weirdness, 0.0F, plateauBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, farInlandContinentalness), erosions[4], weirdness, 0.0F, middleBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, nearInlandContinentalness), erosions[5], weirdness, 0.0F, windsweptSavannaBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), erosions[5], weirdness, 0.0F, shatteredBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, farInlandContinentalness), erosions[6], weirdness, 0.0F, middleBiome);
            }
        }
    }

    @SuppressWarnings("DuplicatedCode")
    protected void addMidSlice(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper, Climate.Parameter weirdness) {
        addSurfaceBiome(mapper, FULL_RANGE, FULL_RANGE, coastContinentalness, Climate.Parameter.span(erosions[0], erosions[2]), weirdness, 0.0F, Biomes.STONY_SHORE);

        for (int i = 0; i < temperatures.length; i++) {
            Climate.Parameter temperature = temperatures[i];

            for (int j = 0; j < humidities.length; j++) {
                Climate.Parameter humidity = humidities[j];

                ResourceKey<Biome> middleBiome = pickMiddleBiome(i, j, weirdness);
                ResourceKey<Biome> middleBiomeOrBadlandsIfHot = pickMiddleBiomeOrBadlandsIfHot(i, j, weirdness);
                ResourceKey<Biome> middleBiomeOrBadlandsIfHotOrSlopeIfCold = pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, weirdness);
                ResourceKey<Biome> shatteredBiome = pickShatteredBiome(i, j, weirdness);
                ResourceKey<Biome> plateauBiome = pickPlateauBiome(i, j, weirdness);
                ResourceKey<Biome> beachBiome = pickBeachBiome(i, j, weirdness);
                ResourceKey<Biome> windsweptSavannaBiome = maybePickWindsweptSavannaBiome(i, j, weirdness, middleBiome);
                ResourceKey<Biome> shatteredCoastBiome = pickShatteredCoastBiome(i, j, weirdness);
                ResourceKey<Biome> slopeBiome = pickSlopeBiome(i, j, weirdness);
                ResourceKey<Biome> swampBiome = maybePickSwampBiome(i, j, weirdness, middleBiome);

                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(nearInlandContinentalness, farInlandContinentalness), erosions[0], weirdness, 0.0F, slopeBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(nearInlandContinentalness, midInlandContinentalness), erosions[1], weirdness, 0.0F, middleBiomeOrBadlandsIfHotOrSlopeIfCold);
                addSurfaceBiome(mapper, temperature, humidity, farInlandContinentalness, erosions[1], weirdness, 0.0F, i == 0 ? slopeBiome : plateauBiome);
                addSurfaceBiome(mapper, temperature, humidity, nearInlandContinentalness, erosions[2], weirdness, 0.0F, middleBiome);
                addSurfaceBiome(mapper, temperature, humidity, midInlandContinentalness, erosions[2], weirdness, 0.0F, middleBiomeOrBadlandsIfHot);
                addSurfaceBiome(mapper, temperature, humidity, farInlandContinentalness, erosions[2], weirdness, 0.0F, plateauBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, nearInlandContinentalness), erosions[3], weirdness, 0.0F, middleBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), erosions[3], weirdness, 0.0F, middleBiomeOrBadlandsIfHot);

                if (weirdness.max() < 0L) {
                    addSurfaceBiome(mapper, temperature, humidity, coastContinentalness, erosions[4], weirdness, 0.0F, beachBiome);
                    addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(nearInlandContinentalness, farInlandContinentalness), erosions[4], weirdness, 0.0F, middleBiome);
                } else {
                    addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(coastContinentalness, farInlandContinentalness), erosions[4], weirdness, 0.0F, middleBiome);
                }

                addSurfaceBiome(mapper, temperature, humidity, coastContinentalness, erosions[5], weirdness, 0.0F, shatteredCoastBiome);
                addSurfaceBiome(mapper, temperature, humidity, nearInlandContinentalness, erosions[5], weirdness, 0.0F, windsweptSavannaBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), erosions[5], weirdness, 0.0F, shatteredBiome);

                if (weirdness.max() < 0L) {
                    addSurfaceBiome(mapper, temperature, humidity, coastContinentalness, erosions[6], weirdness, 0.0F, beachBiome);
                } else {
                    addSurfaceBiome(mapper, temperature, humidity, coastContinentalness, erosions[6], weirdness, 0.0F, middleBiome);
                }

                if (i == 0) {
                    addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(nearInlandContinentalness, farInlandContinentalness), erosions[6], weirdness, 0.0F, middleBiome);
                } else {
                    addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(nearInlandContinentalness, farInlandContinentalness), erosions[6], weirdness, 0.0F, swampBiome);
                }
            }
        }
    }

    @SuppressWarnings("DuplicatedCode")
    protected void addLowSlice(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper, Climate.Parameter weirdness) {
        addSurfaceBiome(mapper, FULL_RANGE, FULL_RANGE, coastContinentalness, Climate.Parameter.span(erosions[0], erosions[2]), weirdness, 0.0F, Biomes.STONY_SHORE);

        for (int i = 0; i < temperatures.length; i++) {
            Climate.Parameter temperature = temperatures[i];

            for (int j = 0; j < humidities.length; j++) {
                Climate.Parameter humidity = humidities[j];

                ResourceKey<Biome> middleBiome = pickMiddleBiome(i, j, weirdness);
                ResourceKey<Biome> middleBiomeOrBadlandsIfHot = pickMiddleBiomeOrBadlandsIfHot(i, j, weirdness);
                ResourceKey<Biome> middleBiomeOrBadlandsIfHotOrSlopeIfCold = pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, weirdness);
                ResourceKey<Biome> beachBiome = pickBeachBiome(i, j, weirdness);
                ResourceKey<Biome> windsweptSavannaBiome = maybePickWindsweptSavannaBiome(i, j, weirdness, middleBiome);
                ResourceKey<Biome> shatteredCoastBiome = pickShatteredCoastBiome(i, j, weirdness);
                ResourceKey<Biome> swampBiome = maybePickSwampBiome(i, j, weirdness, middleBiome);

                addSurfaceBiome(mapper, temperature, humidity, nearInlandContinentalness, Climate.Parameter.span(erosions[0], erosions[1]), weirdness, 0.0F, middleBiomeOrBadlandsIfHot);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), Climate.Parameter.span(erosions[0], erosions[1]), weirdness, 0.0F, middleBiomeOrBadlandsIfHotOrSlopeIfCold);
                addSurfaceBiome(mapper, temperature, humidity, nearInlandContinentalness, Climate.Parameter.span(erosions[2], erosions[3]), weirdness, 0.0F, middleBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), Climate.Parameter.span(erosions[2], erosions[3]), weirdness, 0.0F, middleBiomeOrBadlandsIfHot);
                addSurfaceBiome(mapper, temperature, humidity, coastContinentalness, Climate.Parameter.span(erosions[3], erosions[4]), weirdness, 0.0F, beachBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(nearInlandContinentalness, farInlandContinentalness), erosions[4], weirdness, 0.0F, middleBiome);
                addSurfaceBiome(mapper, temperature, humidity, coastContinentalness, erosions[5], weirdness, 0.0F, shatteredCoastBiome);
                addSurfaceBiome(mapper, temperature, humidity, nearInlandContinentalness, erosions[5], weirdness, 0.0F, windsweptSavannaBiome);
                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), erosions[5], weirdness, 0.0F, middleBiome);
                addSurfaceBiome(mapper, temperature, humidity, coastContinentalness, erosions[6], weirdness, 0.0F, beachBiome);

                if (i == 0) {
                    addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(nearInlandContinentalness, farInlandContinentalness), erosions[6], weirdness, 0.0F, middleBiome);
                } else {
                    addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(nearInlandContinentalness, farInlandContinentalness), erosions[6], weirdness, 0.0F, swampBiome);
                }
            }
        }
    }

    protected void addValleys(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper, Climate.Parameter weirdness) {
        addRivers(mapper, weirdness);
        addOverlaps(mapper, weirdness);
    }

    /* RIVER BIOMES  *******************************/

    protected void addRivers(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper, Climate.Parameter weirdness) {
        for (int i = 0; i < temperatures.length; i++) {
            Climate.Parameter temperature = temperatures[i];
            ResourceKey<Biome> riverBiome = pickRiverBiome(i);

            addSurfaceBiome(mapper, temperature, FULL_RANGE, coastContinentalness, Climate.Parameter.span(erosions[0], erosions[1]), weirdness, 0.0F, weirdness.max() < 0L ? Biomes.STONY_SHORE : riverBiome);
            addSurfaceBiome(mapper, temperature, FULL_RANGE, nearInlandContinentalness, Climate.Parameter.span(erosions[0], erosions[1]), weirdness, 0.0F, riverBiome);
            addSurfaceBiome(mapper, temperature, FULL_RANGE, Climate.Parameter.span(coastContinentalness, farInlandContinentalness), Climate.Parameter.span(erosions[2], erosions[5]), weirdness, 0.0F, riverBiome);
            addSurfaceBiome(mapper, temperature, FULL_RANGE, coastContinentalness, erosions[6], weirdness, 0.0F, riverBiome);

            // The frozen strip has no swamps, so the river continues even on the distant land.
            if (i == 0) {
                addSurfaceBiome(mapper, temperature, FULL_RANGE, Climate.Parameter.span(inlandContinentalness, farInlandContinentalness), erosions[6], weirdness, 0.0F, riverBiome);
            }
        }
    }

    /* OVERLAPPING BIOMES (SWAMPS, ETC) *******************************/

    protected void addOverlaps(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper, Climate.Parameter weirdness) {
        for (int i = 0; i < temperatures.length; i++) {
            Climate.Parameter temperature = temperatures[i];

            for (int j = 0; j < humidities.length; j++) {
                Climate.Parameter humidity = humidities[j];

                ResourceKey<Biome> middleBiomeOrBadlandsIfHot = pickMiddleBiomeOrBadlandsIfHot(i, j, weirdness);
                ResourceKey<Biome> swampBiome = maybePickSwampBiome(i, j, weirdness, middleBiomeOrBadlandsIfHot);

                addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(midInlandContinentalness, farInlandContinentalness), Climate.Parameter.span(erosions[0], erosions[1]), weirdness, 0.0F, middleBiomeOrBadlandsIfHot);

                if (i != 0) {
                    addSurfaceBiome(mapper, temperature, humidity, Climate.Parameter.span(inlandContinentalness, farInlandContinentalness), erosions[6], weirdness, 0.0F, swampBiome);
                }
            }
        }
    }

    /* PICK OCEAN BIOME ************************************************************************************************/

    protected ResourceKey<Biome> pickDeepOceanBiome(int temperatureIndex) {
        return VANILLA_OCEANS[0][temperatureIndex];
    }

    protected ResourceKey<Biome> pickOceanBiome(int temperatureIndex) {
        return VANILLA_OCEANS[1][temperatureIndex];
    }

    /* PICK ISLAND BIOME ***********************************************************************************************/

    protected ResourceKey<Biome> pickIslandBiome(@SuppressWarnings("unused") int temperatureIndex, @SuppressWarnings("unused") int humidityIndex) {
        return Biomes.MUSHROOM_FIELDS;
    }

    /* PICK RIVER BIOME ************************************************************************************************/

    protected ResourceKey<Biome> pickRiverBiome(int temperatureIndex) {
        return temperatureIndex == 0 ? Biomes.FROZEN_RIVER : Biomes.RIVER;
    }

    /* PICK MIDDLE BIOME ***********************************************************************************************/

    protected ResourceKey<Biome> pickMiddleBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        return pickVariativeBiome(temperatureIndex, humidityIndex, weirdness, VANILLA_MIDDLE_BIOMES, VANILLA_MIDDLE_ALTERNATE_BIOMES);
    }

    /* PICK MIDDLE BIOME OR BADLANDS IF HOT ****************************************************************************/

    protected ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHot(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        return temperatureIndex == 4
            ? pickBadlandsBiome(temperatureIndex, humidityIndex, weirdness)
            : pickMiddleBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK MIDDLE BIOME OR BADLANDS IF HOT OR SLOPE IF COLD ***********************************************************/

    protected ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        return temperatureIndex == 0
            ? pickSlopeBiome(temperatureIndex, humidityIndex, weirdness)
            : pickMiddleBiomeOrBadlandsIfHot(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK BADLANDS BIOME *********************************************************************************************/

    protected ResourceKey<Biome> pickBadlandsBiome(@SuppressWarnings("unused") int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        if (humidityIndex < 2) {
            return weirdness.max() < 0L ? Biomes.ERODED_BADLANDS : Biomes.BADLANDS;
        }

        return humidityIndex < 3 ? Biomes.BADLANDS : Biomes.WOODED_BADLANDS;
    }

    /* PICK SLOPE BIOME ************************************************************************************************/

    protected ResourceKey<Biome> pickSlopeBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        if (temperatureIndex >= 3) {
            return pickPlateauBiome(temperatureIndex, humidityIndex, weirdness);
        }

        return humidityIndex <= 1 ? Biomes.SNOWY_SLOPES : Biomes.GROVE;
    }

    /* PICK PLATEAU BIOME **********************************************************************************************/

    protected ResourceKey<Biome> pickPlateauBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        return pickVariativeBiome(temperatureIndex, humidityIndex, weirdness, VANILLA_PLATEAU_BIOMES, VANILLA_PLATEAU_ALTERNATE_BIOMES);
    }

    /* PICK SHATTERED BIOME ********************************************************************************************/

    protected ResourceKey<Biome> pickShatteredBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = VANILLA_SHATTERED_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : pickMiddleBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* MAYBE PICK WINDSWEPT SAVANNA BIOME ******************************************************************************/

    protected ResourceKey<Biome> maybePickWindsweptSavannaBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness, ResourceKey<Biome> fallbackBiome) {
        return temperatureIndex > 1 && humidityIndex < 4 && weirdness.max() >= 0L ? Biomes.WINDSWEPT_SAVANNA : fallbackBiome;
    }

    /* PICK PEAK BIOME *************************************************************************************************/

    protected ResourceKey<Biome> pickPeakBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        if (temperatureIndex <= 2) {
            return weirdness.max() < 0L ? Biomes.JAGGED_PEAKS : Biomes.FROZEN_PEAKS;
        }

        return temperatureIndex == 3 ? Biomes.STONY_PEAKS : pickBadlandsBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK BEACH BIOME ************************************************************************************************/

    protected ResourceKey<Biome> pickBeachBiome(int temperatureIndex, @SuppressWarnings("unused") int humidityIndex, @SuppressWarnings("unused") Climate.Parameter weirdness) {
        if (temperatureIndex == 0) {
            return Biomes.SNOWY_BEACH;
        }

        return temperatureIndex == 4 ? Biomes.DESERT : Biomes.BEACH;
    }

    /* PICK SHATTERED COAST BIOME **************************************************************************************/

    protected ResourceKey<Biome> pickShatteredCoastBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> fallbackBiome = weirdness.max() >= 0L
            ? pickMiddleBiome(temperatureIndex, humidityIndex, weirdness)
            : pickBeachBiome(temperatureIndex, humidityIndex, weirdness);

        return maybePickWindsweptSavannaBiome(temperatureIndex, humidityIndex, weirdness, fallbackBiome);
    }

    /* MAYBE PICK SWAMP BIOME ******************************************************************************************/

    protected ResourceKey<Biome> maybePickSwampBiome(@SuppressWarnings("unused") int temperatureIndex, int humidityIndex, @SuppressWarnings("unused") Climate.Parameter weirdness, ResourceKey<Biome> fallbackBiome) {
        return humidityIndex >= 3 ? Biomes.SWAMP : fallbackBiome;
    }
}
