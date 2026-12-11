package by.langvest.plantopia.worldgen.zone.special;

import by.langvest.plantopia.worldgen.biome.catalog.PlantopiaBiomes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;


public class PlantopiaSeasonalOverworldZone extends PlantopiaRegularOverworldZone {
    /* SEASONAL BIOMES *************************************************************************************************/

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] SEASONAL_MIDDLE_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { Biomes.PLAINS, PlantopiaBiomes.PRAIRIE, PlantopiaBiomes.SEASONAL_FOREST, PlantopiaBiomes.BOREAL_FOREST, PlantopiaBiomes.RUBY_WOODS },
        { Biomes.PLAINS, PlantopiaBiomes.PRAIRIE, PlantopiaBiomes.SEASONAL_FOREST, PlantopiaBiomes.AMBER_THICKET, PlantopiaBiomes.SEASONAL_DARK_FOREST },
        { null, null, null, PlantopiaBiomes.OAK_FOREST, PlantopiaBiomes.OLD_GROWTH_OAK_FOREST },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] SEASONAL_MIDDLE_ALTERNATE_BIOMES = new ResourceKey[][]{
        { null, null, PlantopiaBiomes.SNOWY_ASPEN_CLEARING, PlantopiaBiomes.SNOWY_ASPEN_FOREST, PlantopiaBiomes.SNOWY_FIR_TAIGA },
        { null, null, null, PlantopiaBiomes.RUBY_WOODS, PlantopiaBiomes.FIR_TAIGA },
        { null, null, PlantopiaBiomes.SEASONAL_ASPEN_CLEARING, PlantopiaBiomes.SEASONAL_ASPEN_FOREST, PlantopiaBiomes.AMBER_THICKET },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] SEASONAL_PLATEAU_BIOMES = new ResourceKey[][]{
        { null, null, PlantopiaBiomes.SNOWY_CONIFEROUS_GLADE, PlantopiaBiomes.SNOWY_CONIFEROUS_GLADE, PlantopiaBiomes.SNOWY_FIR_TAIGA },
        { null, null, PlantopiaBiomes.CONIFEROUS_GLADE, PlantopiaBiomes.CONIFEROUS_GLADE, PlantopiaBiomes.FIR_TAIGA },
        { null, null, PlantopiaBiomes.SEASONAL_FOREST, PlantopiaBiomes.BOREAL_FOREST, PlantopiaBiomes.SEASONAL_DARK_FOREST },
        { null, null, null, PlantopiaBiomes.OAK_FOREST, PlantopiaBiomes.OLD_GROWTH_OAK_FOREST },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] SEASONAL_PLATEAU_ALTERNATE_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, PlantopiaBiomes.TEMPERATE_GLADE, PlantopiaBiomes.TEMPERATE_GLADE, null },
        { null, null, null, null, PlantopiaBiomes.PALE_GROVE },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] SEASONAL_SHATTERED_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] SEASONAL_SLOPE_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] SEASONAL_PEAK_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] SEASONAL_SWAMP_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[][] SEASONAL_ISLAND_BIOMES = new ResourceKey[][]{
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null },
        { null, null, null, null, null }
    };

    @SuppressWarnings("unchecked")
    protected final ResourceKey<Biome>[] SEASONAL_RIVER_BIOMES = new ResourceKey[]{
        null, null, null, null, null
    };

    public PlantopiaSeasonalOverworldZone(ResourceLocation name, int weight) {
        super(name, weight);
    }

    /* PICK MIDDLE BIOME ***********************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickMiddleBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = pickVariativeBiome(temperatureIndex, humidityIndex, weirdness, SEASONAL_MIDDLE_BIOMES, SEASONAL_MIDDLE_ALTERNATE_BIOMES);

        return biome != null ? biome : super.pickMiddleBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK PLATEAU BIOME **********************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickPlateauBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = pickVariativeBiome(temperatureIndex, humidityIndex, weirdness, SEASONAL_PLATEAU_BIOMES, SEASONAL_PLATEAU_ALTERNATE_BIOMES);

        return biome != null ? biome : super.pickPlateauBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK SHATTERED BIOME ********************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickShatteredBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = SEASONAL_SHATTERED_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : super.pickShatteredBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK SLOPE BIOME ************************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickSlopeBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = SEASONAL_SLOPE_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : super.pickSlopeBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* PICK PEAK BIOME *************************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickPeakBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness) {
        ResourceKey<Biome> biome = SEASONAL_PEAK_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : super.pickPeakBiome(temperatureIndex, humidityIndex, weirdness);
    }

    /* MAYBE PICK SWAMP BIOME ******************************************************************************************/

    @Override
    protected ResourceKey<Biome> maybePickSwampBiome(int temperatureIndex, int humidityIndex, Climate.Parameter weirdness, ResourceKey<Biome> fallbackBiome) {
        ResourceKey<Biome> biome = SEASONAL_SWAMP_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : super.maybePickSwampBiome(temperatureIndex, humidityIndex, weirdness, fallbackBiome);
    }

    /* PICK ISLAND BIOME ***********************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickIslandBiome(int temperatureIndex, int humidityIndex) {
        ResourceKey<Biome> biome = SEASONAL_ISLAND_BIOMES[temperatureIndex][humidityIndex];

        return biome != null ? biome : super.pickIslandBiome(temperatureIndex, humidityIndex);
    }

    /* PICK RIVER BIOME ************************************************************************************************/

    @Override
    protected ResourceKey<Biome> pickRiverBiome(int temperatureIndex) {
        ResourceKey<Biome> biome = SEASONAL_RIVER_BIOMES[temperatureIndex];

        return biome != null ? biome : super.pickRiverBiome(temperatureIndex);
    }
}
