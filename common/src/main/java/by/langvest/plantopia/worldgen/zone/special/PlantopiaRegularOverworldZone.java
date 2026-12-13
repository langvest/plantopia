package by.langvest.plantopia.worldgen.zone.special;


import by.langvest.plantopia.worldgen.biome.catalog.PlantopiaBiomes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class PlantopiaRegularOverworldZone extends PlantopiaVanillaOverworldZone {
    /* REGULAR BIOMES **************************************************************************************************/

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] REGULAR_MIDDLE_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { PlantopiaBiomes.TEMPERATE_GLADE, PlantopiaBiomes.TEMPERATE_GLADE, null, null, null },
        { null, null, PlantopiaBiomes.ASPEN_CLEARING, PlantopiaBiomes.ASPEN_FOREST, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] REGULAR_MIDDLE_ALTERNATE_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, null, null, null },
        { PlantopiaBiomes.LAVENDER_FIELDS, null, null, null, null },
        { PlantopiaBiomes.POPPY_FIELDS, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] REGULAR_PLATEAU_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { PlantopiaBiomes.TEMPERATE_GLADE, PlantopiaBiomes.TEMPERATE_GLADE, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] REGULAR_PLATEAU_ALTERNATE_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, PlantopiaBiomes.TEMPERATE_GLADE, PlantopiaBiomes.TEMPERATE_GLADE, null },
        { null, null, null, PlantopiaBiomes.ASPEN_FOREST, PlantopiaBiomes.PALE_GROVE },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] REGULAR_SHATTERED_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] REGULAR_SLOPE_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, PlantopiaBiomes.MOSSY_CRAG, PlantopiaBiomes.MOSSY_CRAG, PlantopiaBiomes.MOSSY_CRAG },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] REGULAR_PEAK_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, PlantopiaBiomes.MOSSY_CRAG, PlantopiaBiomes.MOSSY_CRAG, PlantopiaBiomes.MOSSY_CRAG },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] REGULAR_SWAMP_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { PlantopiaBiomes.MARSH, PlantopiaBiomes.MARSH, null, null, null },
        { PlantopiaBiomes.MARSH, PlantopiaBiomes.MARSH, null, null, null },
        { PlantopiaBiomes.DEAD_MARSH, PlantopiaBiomes.DEAD_MARSH, null, null, null },
        { PlantopiaBiomes.DEAD_MARSH, PlantopiaBiomes.DEAD_MARSH, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] REGULAR_ISLAND_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[] REGULAR_RIVER_BIOMES = new ResourceKey[]{
        null, // frozen
        PlantopiaBiomes.GRAVELLY_RIVER,
        PlantopiaBiomes.MUDDY_RIVER,
        PlantopiaBiomes.SANDY_RIVER,
        PlantopiaBiomes.SANDY_RIVER
    };

    public PlantopiaRegularOverworldZone(ResourceLocation name, int weight) {
        super(name, weight);
    }

    /* PICK MIDDLE BIOME ***********************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickMiddleBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = pickVariativeBiome(temperatureIndex, humidityIndex, weirdness, REGULAR_MIDDLE_BIOMES, REGULAR_MIDDLE_ALTERNATE_BIOMES);

        return biome != null ? biome : super.pickMiddleBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK PLATEAU BIOME **********************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickPlateauBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = pickVariativeBiome(temperatureIndex, humidityIndex, weirdness, REGULAR_PLATEAU_BIOMES, REGULAR_PLATEAU_ALTERNATE_BIOMES);

        return biome != null ? biome : super.pickPlateauBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK SHATTERED BIOME ********************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickShatteredBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = REGULAR_SHATTERED_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : super.pickShatteredBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK SLOPE BIOME ************************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickSlopeBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = REGULAR_SLOPE_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : super.pickSlopeBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK PEAK BIOME *************************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickPeakBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = REGULAR_PEAK_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : super.pickPeakBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* MAYBE PICK SWAMP BIOME ******************************************************************************************/

    @Override
    protected ResourceKey<Biome> maybePickSwampBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness, ResourceKey<Biome> fallbackBiome) {
        ResourceKey<Biome> biome = REGULAR_SWAMP_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : super.maybePickSwampBiome(temperatureIndex, humidityIndex, weirdness, fallbackBiome);
    }

    /* PICK ISLAND BIOME ***********************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickIslandBiome(int temperatureIndex, int humidityIndex) {
        ResourceKey<Biome> biome = REGULAR_ISLAND_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : super.pickIslandBiome(temperatureIndex, humidityIndex);
    }

    /* PICK RIVER BIOME ************************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickRiverBiome(int temperatureIndex) {
        ResourceKey<Biome> biome = REGULAR_RIVER_BIOMES[temperatureIndex];

        return biome != null ? biome : super.pickRiverBiome(temperatureIndex);
    }
}
