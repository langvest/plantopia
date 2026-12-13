package by.langvest.plantopia.worldgen.biome.catalog;

import by.langvest.plantopia.tag.PlantopiaBiomeTags;
import by.langvest.plantopia.worldgen.biome.PlantopiaBiomeDeclaration;
import by.langvest.toolkit.collection.catalog.Catalog;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.AmbientMoodSettings;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;

import static by.langvest.plantopia.client.color.PlantopiaColors.PALE_FOLIAGE_COLOR;
import static by.langvest.plantopia.worldgen.biome.PlantopiaBiomeUtils.createKey;

/**
 * @see net.minecraft.data.worldgen.biome.OverworldBiomes
 */
@ParametersAreNonnullByDefault
public interface PlantopiaForestBiomes {
    Catalog<ResourceKey<Biome>, PlantopiaBiomeDeclaration> DECLARATION = Catalog.newCatalog();

    static @NotNull ResourceKey<Biome> declareBiome(String name, PlantopiaBiomeDeclaration.@NotNull Builder builder) {
        return DECLARATION.add(createKey(name), builder.build(name)).getKey();
    }

    ResourceKey<Biome> BOREAL_FOREST = declareBiome(
        "boreal_forest",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .addSpawn(MobCategory.CREATURE, EntityType.WOLF, 8, 4, 4)
            .addSpawn(MobCategory.CREATURE, EntityType.RABBIT, 4, 2, 3)
            .addSpawn(MobCategory.CREATURE, EntityType.FOX, 8, 2, 4)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addFerns)
            .applyGeneration(BiomeDefaultFeatures::addForestFlowers)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_DEAD_BUSH)
            .applyGeneration(BiomeDefaultFeatures::addTaigaGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .applyGeneration(BiomeDefaultFeatures::addCommonBerryBushes)
            .hasPrecipitation(true)
            .temperature(0.5F)
            .downfall(0.8F)
            .grassColorOverride("#83ac4d")
            .foliageColorOverride("#80a434")
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST)
            .addTags(PlantopiaBiomeTags.IS_SEASONAL, BiomeTags.IS_FOREST)
            .addTags(BiomeTags.HAS_PILLAGER_OUTPOST, BiomeTags.HAS_TRAIL_RUINS, BiomeTags.HAS_VILLAGE_TAIGA)
    );

    ResourceKey<Biome> RUBY_WOODS = declareBiome(
        "ruby_woods",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .addSpawn(MobCategory.CREATURE, EntityType.WOLF, 8, 4, 4)
            .addSpawn(MobCategory.CREATURE, EntityType.RABBIT, 4, 2, 3)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addFerns)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addTaigaGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .applyGeneration(BiomeDefaultFeatures::addCommonBerryBushes)
            .hasPrecipitation(true)
            .temperature(0.25F)
            .downfall(0.8F)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST)
            .addTags(PlantopiaBiomeTags.ALLOWS_STONY_CLIFF, BiomeTags.IS_TAIGA)
            .addTags(BiomeTags.HAS_PILLAGER_OUTPOST, BiomeTags.HAS_TRAIL_RUINS, BiomeTags.HAS_VILLAGE_TAIGA)
    );

    ResourceKey<Biome> AMBER_THICKET = declareBiome(
        "amber_thicket",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .addSpawn(MobCategory.CREATURE, EntityType.WOLF, 8, 4, 4)
            .addSpawn(MobCategory.CREATURE, EntityType.RABBIT, 4, 2, 3)
            .addSpawn(MobCategory.CREATURE, EntityType.FOX, 8, 2, 4)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addFerns)
            .applyGeneration(BiomeDefaultFeatures::addForestFlowers)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_DEAD_BUSH)
            .applyGeneration(BiomeDefaultFeatures::addTaigaGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .applyGeneration(BiomeDefaultFeatures::addCommonBerryBushes)
            .hasPrecipitation(true)
            .temperature(0.5F)
            .downfall(0.8F)
            .grassColorOverride("#9eb44c")
            .foliageColorOverride("#889f32")
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST)
            .addTags(PlantopiaBiomeTags.IS_SEASONAL, BiomeTags.IS_TAIGA)
            .addTags(BiomeTags.HAS_PILLAGER_OUTPOST, BiomeTags.HAS_TRAIL_RUINS, BiomeTags.HAS_VILLAGE_TAIGA)
    );

    ResourceKey<Biome> SEASONAL_FOREST = declareBiome(
        "seasonal_forest",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .addSpawn(MobCategory.CREATURE, EntityType.FOX, 5, 4, 4)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addForestFlowers)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addForestGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(0.7F)
            .downfall(0.6F)
            .grassColorOverride("#c79942")
            .foliageColorOverride("#adac3b")
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST)
            .addTags(PlantopiaBiomeTags.IS_SEASONAL, BiomeTags.IS_FOREST)
            .addTags(BiomeTags.HAS_PILLAGER_OUTPOST)
    );

    ResourceKey<Biome> SEASONAL_DARK_FOREST = declareBiome(
        "seasonal_dark_forest",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addForestFlowers)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addForestGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(0.5F)
            .downfall(0.8F)
            .grassColorOverride("#6a7a32")
            .foliageColorOverride("#74aa2e")
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST)
            .addTags(PlantopiaBiomeTags.IS_SEASONAL, BiomeTags.IS_FOREST)
            .addTags(BiomeTags.HAS_WOODLAND_MANSION)
    );

    ResourceKey<Biome> ASPEN_FOREST = declareBiome(
        "aspen_forest",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addForestFlowers)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addForestGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(0.5F)
            .downfall(0.8F)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST)
            .addTags(BiomeTags.IS_FOREST)
            .addTags(BiomeTags.HAS_PILLAGER_OUTPOST)
    );

    ResourceKey<Biome> ASPEN_CLEARING = declareBiome(
        "aspen_clearing",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addForestGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(0.5F)
            .downfall(0.8F)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .addTags(BiomeTags.IS_FOREST)
            .addTags(BiomeTags.HAS_PILLAGER_OUTPOST, BiomeTags.HAS_VILLAGE_PLAINS)
    );

    ResourceKey<Biome> SEASONAL_ASPEN_FOREST = declareBiome(
        "seasonal_aspen_forest",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .addSpawn(MobCategory.CREATURE, EntityType.RABBIT, 4, 2, 3)
            .addSpawn(MobCategory.CREATURE, EntityType.FOX, 8, 2, 4)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addFerns)
            .applyGeneration(BiomeDefaultFeatures::addForestFlowers)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addTaigaGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(0.5F)
            .downfall(0.8F)
            .apply(PlantopiaForestBiomes::seasonalAspenForestColors)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST)
            .addTags(PlantopiaBiomeTags.IS_SEASONAL, BiomeTags.IS_FOREST)
            .addTags(BiomeTags.HAS_PILLAGER_OUTPOST)
    );

    ResourceKey<Biome> SEASONAL_ASPEN_CLEARING = declareBiome(
        "seasonal_aspen_clearing",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::plainsSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addFerns)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addTaigaGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(0.5F)
            .downfall(0.8F)
            .apply(PlantopiaForestBiomes::seasonalAspenForestColors)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .addTags(PlantopiaBiomeTags.IS_SEASONAL, BiomeTags.IS_FOREST)
            .addTags(PlantopiaBiomeTags.ALLOWS_STONY_CLIFF)
            .addTags(BiomeTags.HAS_PILLAGER_OUTPOST, BiomeTags.HAS_VILLAGE_PLAINS)
    );

    ResourceKey<Biome> SNOWY_ASPEN_FOREST = declareBiome(
        "snowy_aspen_forest",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .addSpawn(MobCategory.CREATURE, EntityType.WOLF, 8, 4, 4)
            .addSpawn(MobCategory.CREATURE, EntityType.RABBIT, 4, 2, 3)
            .addSpawn(MobCategory.CREATURE, EntityType.FOX, 8, 2, 4)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .creatureGenerationProbability(0.07F)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addFerns)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addTaigaGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(-0.5F)
            .downfall(0.4F)
            .apply(PlantopiaForestBiomes::snowyAspenForestColors)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST)
            .addTags(PlantopiaBiomeTags.IS_SNOWY, BiomeTags.IS_FOREST)
            .addTags(BiomeTags.HAS_PILLAGER_OUTPOST)
    );

    ResourceKey<Biome> SNOWY_ASPEN_CLEARING = declareBiome(
        "snowy_aspen_clearing",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::plainsSpawns)
            .creatureGenerationProbability(0.07F)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addDefaultGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(-0.5F)
            .downfall(0.4F)
            .apply(PlantopiaForestBiomes::snowyAspenForestColors)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .addTags(PlantopiaBiomeTags.IS_SNOWY, BiomeTags.IS_FOREST)
            .addTags(BiomeTags.HAS_PILLAGER_OUTPOST, BiomeTags.HAS_VILLAGE_SNOWY)
    );

    ResourceKey<Biome> OAK_FOREST = declareBiome(
        "oak_forest",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addForestFlowers)
            .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.FLOWER_PLAINS)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addForestGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(0.8F)
            .downfall(0.8F)
            .apply(PlantopiaForestBiomes::oakForestColors)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST)
            .addTags(BiomeTags.IS_FOREST)
    );

    ResourceKey<Biome> OLD_GROWTH_OAK_FOREST = declareBiome(
        "old_growth_oak_forest",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addFerns)
            .applyGeneration(BiomeDefaultFeatures::addForestFlowers)
            .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.FLOWER_PLAINS)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addForestGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(0.8F)
            .downfall(0.8F)
            .apply(PlantopiaForestBiomes::oakForestColors)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST)
            .addTags(BiomeTags.IS_FOREST)
            .addTags(BiomeTags.HAS_TRAIL_RUINS)
    );

    ResourceKey<Biome> TEMPERATE_GLADE = declareBiome(
        "temperate_glade",
        PlantopiaBiomeDeclaration.builder()
            .addSpawn(MobCategory.CREATURE, EntityType.DONKEY, 1, 1, 2)
            .addSpawn(MobCategory.CREATURE, EntityType.RABBIT, 2, 2, 6)
            .addSpawn(MobCategory.CREATURE, EntityType.SHEEP, 2, 2, 4)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addTaigaGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .hasPrecipitation(true)
            .temperature(0.5F)
            .downfall(0.8F)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .addTags(BiomeTags.IS_MOUNTAIN)
            .addTags(PlantopiaBiomeTags.ALLOWS_STONY_CLIFF)
            .addTags(BiomeTags.HAS_VILLAGE_PLAINS)
    );

//    ResourceKey<Biome> TEMPERATE_GLADE = declareBiome(
//        "temperate_glade",
//        PlantopiaBiomeDeclaration.builder()
//            .applySpawn(BiomeDefaultFeatures::farmAnimals)
//            .addSpawn(MobCategory.CREATURE, EntityType.HORSE, 1, 2, 6)
//            .addSpawn(MobCategory.CREATURE, EntityType.DONKEY, 1, 1, 1)
//            .applySpawn(BiomeDefaultFeatures::commonSpawns)
//            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
//            .applyGeneration(BiomeDefaultFeatures::addPlainGrass)
//            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
//            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
//            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
//            .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_GRASS_PLAIN)
//            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
//            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
//            .applyGeneration(BiomeDefaultFeatures::addCommonBerryBushes)
//            .hasPrecipitation(true)
//            .temperature(0.5F)
//            .downfall(0.8F)
//            .grassColorOverride("#6d9e64")
//            .foliageColorOverride("#5a9340")
//            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
//    );

    ResourceKey<Biome> PALE_GROVE = declareBiome(
        "pale_grove",
        PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyGeneration(BiomeDefaultFeatures::addPlainGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_GRASS_FOREST)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, VegetationPlacements.PATCH_SUGAR_CANE)
            .hasPrecipitation(true)
            .temperature(0.5F)
            .downfall(0.8F)
            .skyColor("#B9B9B9")
            .fogColor("#817770")
            .grassColorOverride("#7a8675")
            .foliageColorOverride(PALE_FOLIAGE_COLOR)
            .waterColor("#76889D")
            .waterFogColor("#556980")
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .addTags(PlantopiaBiomeTags.IS_PALE)
    );

    ResourceKey<Biome> CONIFEROUS_GLADE = declareBiome(
        "coniferous_glade",
        firTaigaDeclaration(true)
            .addTags(BiomeTags.IS_MOUNTAIN)
            .addTags(BiomeTags.HAS_VILLAGE_TAIGA)
    );

    ResourceKey<Biome> SNOWY_CONIFEROUS_GLADE = declareBiome(
        "snowy_coniferous_glade",
        snowyFirTaigaDeclaration(true)
            .addTags(BiomeTags.IS_MOUNTAIN)
            .addTags(BiomeTags.HAS_VILLAGE_SNOWY)
    );

    ResourceKey<Biome> FIR_TAIGA = declareBiome(
        "fir_taiga",
        firTaigaDeclaration(false)
            .addTags(BiomeTags.IS_TAIGA)
            .addTags(BiomeTags.HAS_TRAIL_RUINS, BiomeTags.HAS_VILLAGE_TAIGA)
    );

    ResourceKey<Biome> SNOWY_FIR_TAIGA = declareBiome(
        "snowy_fir_taiga",
        snowyFirTaigaDeclaration(false)
            .addTags(BiomeTags.IS_TAIGA)
            .addTags(BiomeTags.HAS_TRAIL_RUINS)
    );

    /* HELPER METHODS *******************************************************/

    static void seasonalAspenForestColors(PlantopiaBiomeDeclaration.Builder builder) {
        builder.grassColorOverride("#cbb94a").foliageColorOverride("#adac3b");
    }

    static void snowyAspenForestColors(PlantopiaBiomeDeclaration.Builder builder) {
        builder.grassColorOverride("#c06459").foliageColorOverride("#b3795a");
    }

    static void oakForestColors(PlantopiaBiomeDeclaration.Builder builder) {
        builder.grassColorOverride("#92bd42").foliageColorOverride("#7cb312");
    }

    static PlantopiaBiomeDeclaration.Builder firTaigaDeclaration(boolean isGlade) {
        return PlantopiaBiomeDeclaration.builder()
            .applySpawn(BiomeDefaultFeatures::farmAnimals)
            .applyIf(isGlade, builder -> builder.creatureGenerationProbability(0.07F))
            .applyIf(!isGlade, builder -> builder.addSpawn(MobCategory.CREATURE, EntityType.WOLF, 8, 4, 4))
            .addSpawn(MobCategory.CREATURE, EntityType.RABBIT, 4, 2, 3)
            .applySpawn(BiomeDefaultFeatures::commonSpawns)
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyIf(!isGlade, builder -> builder.applyGeneration(BiomeDefaultFeatures::addFerns))
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyGeneration(BiomeDefaultFeatures::addTaigaGrass)
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .applyIf(isGlade, builder -> builder.applyGeneration(BiomeDefaultFeatures::addRareBerryBushes))
            .applyIf(!isGlade, builder -> builder.applyGeneration(BiomeDefaultFeatures::addCommonBerryBushes))
            .hasPrecipitation(true)
            .temperature(0.25F)
            .downfall(0.8F)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .applyIf(!isGlade, builder -> builder.backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST))
            .addTags(PlantopiaBiomeTags.ALLOWS_STONY_CLIFF);
    }

    static PlantopiaBiomeDeclaration.Builder snowyFirTaigaDeclaration(boolean isGlade) {
        return PlantopiaBiomeDeclaration.builder()
            .applyIf(isGlade, builder -> builder
                .applySpawn(BiomeDefaultFeatures::snowySpawns)
                .creatureGenerationProbability(0.07F)
            )
            .applyIf(!isGlade, builder -> builder
                .applySpawn(BiomeDefaultFeatures::farmAnimals)
                .addSpawn(MobCategory.CREATURE, EntityType.WOLF, 8, 4, 4)
                .addSpawn(MobCategory.CREATURE, EntityType.FOX, 4, 2, 3)
                .addSpawn(MobCategory.CREATURE, EntityType.RABBIT, 4, 2, 3)
                .applySpawn(BiomeDefaultFeatures::commonSpawns)
            )
            .applyGeneration(PlantopiaOverworldBiomes::globalOverworldGeneration)
            .applyIf(!isGlade, builder -> builder.applyGeneration(BiomeDefaultFeatures::addFerns))
            .applyGeneration(BiomeDefaultFeatures::addDefaultOres)
            .applyGeneration(BiomeDefaultFeatures::addDefaultSoftDisks)
            .applyGeneration(BiomeDefaultFeatures::addDefaultFlowers)
            .applyIf(isGlade, builder -> builder.applyGeneration(BiomeDefaultFeatures::addDefaultGrass))
            .applyIf(!isGlade, builder -> builder.applyGeneration(BiomeDefaultFeatures::addTaigaGrass))
            .applyGeneration(BiomeDefaultFeatures::addDefaultMushrooms)
            .applyGeneration(BiomeDefaultFeatures::addDefaultExtraVegetation)
            .applyIf(!isGlade, builder -> builder.applyGeneration(BiomeDefaultFeatures::addRareBerryBushes))
            .hasPrecipitation(true)
            .temperature(-0.3F)
            .downfall(0.6F)
            .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
            .applyIf(!isGlade, builder -> builder.backgroundMusic(SoundEvents.MUSIC_BIOME_FOREST))
            .addTags(PlantopiaBiomeTags.IS_SNOWY);
    }
}
