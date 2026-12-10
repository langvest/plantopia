package by.langvest.plantopia.neoforge.datagen.tag;

import by.langvest.plantopia.Plantopia;
import by.langvest.plantopia.tag.PlantopiaBiomeTags;
import by.langvest.plantopia.util.PlantopiaTagSet;
import by.langvest.plantopia.worldgen.biome.catalog.PlantopiaBiomes;
import by.langvest.plantopia.worldgen.biome.catalog.PlantopiaOverworldBiomes;
import by.langvest.plantopia.worldgen.placement.catalog.PlantopiaPlacements;
import com.google.common.collect.Maps;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.nameOf;

public class PlantopiaBiomeTagProvider extends BiomeTagsProvider implements PlantopiaTagProvider<Biome> {
    private static final Map<TagKey<Biome>, PlantopiaTagSet<Biome>> byTagKeys = Maps.newHashMap();

    public static final PlantopiaTagSet<Biome> IS_OVERWORLD = getOrCreateTagSet(BiomeTags.IS_OVERWORLD);
    public static final PlantopiaTagSet<Biome> SPAWNS_SNOW_FOXES = getOrCreateTagSet(BiomeTags.SPAWNS_SNOW_FOXES);
    public static final PlantopiaTagSet<Biome> SPAWNS_WHITE_RABBITS = getOrCreateTagSet(BiomeTags.SPAWNS_WHITE_RABBITS);
    public static final PlantopiaTagSet<Biome> SPAWNS_COLD_VARIANT_FROGS = getOrCreateTagSet(BiomeTags.SPAWNS_COLD_VARIANT_FROGS);
    public static final PlantopiaTagSet<Biome> ALLOWS_QUAGMIRE = getOrCreateTagSet(PlantopiaBiomeTags.ALLOWS_QUAGMIRE);
    public static final PlantopiaTagSet<Biome> ALLOWS_FRAZIL = getOrCreateTagSet(PlantopiaBiomeTags.ALLOWS_FRAZIL);
    public static final PlantopiaTagSet<Biome> ALLOWS_STONY_CLIFF = getOrCreateTagSet(PlantopiaBiomeTags.ALLOWS_STONY_CLIFF);
    public static final PlantopiaTagSet<Biome> ALLOWS_PRAIRIE_GRASS = getOrCreateTagSet(PlantopiaBiomeTags.ALLOWS_PRAIRIE_GRASS);
    public static final PlantopiaTagSet<Biome> IS_MARSH = getOrCreateTagSet(PlantopiaBiomeTags.IS_MARSH);
    public static final PlantopiaTagSet<Biome> IS_SNOWY = getOrCreateTagSet(PlantopiaBiomeTags.IS_SNOWY);
    public static final PlantopiaTagSet<Biome> IS_PALE = getOrCreateTagSet(PlantopiaBiomeTags.IS_PALE);
    public static final PlantopiaTagSet<Biome> IS_SEASONAL = getOrCreateTagSet(PlantopiaBiomeTags.IS_SEASONAL);
    public static final PlantopiaTagSet<Biome> IS_QUICKSAND_PRECIPITABLE = getOrCreateTagSet(PlantopiaBiomeTags.IS_QUICKSAND_PRECIPITABLE);

    public PlantopiaBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup, ExistingFileHelper existingFileHelper) {
        super(output, registryLookup, Plantopia.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider registryLookup) {
        generateAll();

        ALLOWS_QUAGMIRE.add(Biomes.SWAMP, Biomes.MANGROVE_SWAMP, PlantopiaBiomes.FEN);
        ALLOWS_FRAZIL.add(Biomes.FROZEN_OCEAN);
        ALLOWS_PRAIRIE_GRASS.add(PlantopiaBiomes.PRAIRIE);
        ALLOWS_STONY_CLIFF
            .add(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.MEADOW)
            .add(Biomes.SNOWY_PLAINS, Biomes.ICE_SPIKES)
            .add(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA)
            .add(Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_FOREST)
            .add(PlantopiaBiomes.LAVENDER_FIELDS, PlantopiaBiomes.POPPY_FIELDS)
            .add(PlantopiaBiomes.SEASONAL_ASPEN_CLEARING, PlantopiaBiomes.SNOWY_ASPEN_CLEARING)
            .add(PlantopiaBiomes.RUBY_WOODS)
            .add(PlantopiaBiomes.TEMPERATE_GLADE, PlantopiaBiomes.TEMPERATE_GLADE)
            .add(PlantopiaBiomes.CONIFEROUS_GLADE, PlantopiaBiomes.FIR_TAIGA)
            .add(PlantopiaBiomes.PRAIRIE);
        IS_MARSH.add(PlantopiaBiomes.MARSH, PlantopiaBiomes.DEAD_MARSH);
        IS_PALE.add(PlantopiaBiomes.PALE_GROVE);
        IS_QUICKSAND_PRECIPITABLE.add(Biomes.DESERT);
        SPAWNS_SNOW_FOXES.addTag(PlantopiaBiomeTags.IS_SNOWY);
        SPAWNS_WHITE_RABBITS.addTag(PlantopiaBiomeTags.IS_SNOWY);
        SPAWNS_COLD_VARIANT_FROGS.addTag(PlantopiaBiomeTags.IS_SNOWY);
        IS_SNOWY
            .add(PlantopiaBiomes.SNOWY_ASPEN_FOREST, PlantopiaBiomes.SNOWY_ASPEN_CLEARING)
            .add(PlantopiaBiomes.SNOWY_CONIFEROUS_GLADE, PlantopiaBiomes.SNOWY_FIR_TAIGA);

        IS_SEASONAL
            .add(PlantopiaBiomes.SEASONAL_FOREST, PlantopiaBiomes.SEASONAL_DARK_FOREST)
            .add(PlantopiaBiomes.BOREAL_FOREST, PlantopiaBiomes.AMBER_THICKET)
            .add(PlantopiaBiomes.SEASONAL_ASPEN_FOREST, PlantopiaBiomes.SEASONAL_ASPEN_CLEARING);

        saveAll();
    }

    private void generateAll() {
        PlantopiaPlacements.DECLARATION.forEach((placedFeatureKey, declaration) -> {
            var biomeTagSet = declaration.getBiomeTagSet();

            if (biomeTagSet.isEmpty()) return;

            var placedFeatureName = nameOf(placedFeatureKey);
            var biomeTagKey = PlantopiaBiomeTags.createBiomeHasFeatureTag(placedFeatureName);

            byTagKeys.put(biomeTagKey, biomeTagSet);
        });

        PlantopiaOverworldBiomes.DECLARATION.forEach((biomeKey, declaration) -> {
            IS_OVERWORLD.add(biomeKey);
        });
    }

    private void saveAll() {
        saveByTagKeys(byTagKeys);
    }

    public static @NotNull PlantopiaTagSet<Biome> getOrCreateTagSet(TagKey<Biome> key) {
        return byTagKeys.computeIfAbsent(key, k -> PlantopiaTagSet.newTagSet());
    }

    @Override
    public @NotNull TagAppender<Biome> getTagAppender(TagKey<Biome> key) {
        return tag(key);
    }

    @Override
    public ResourceKey<? extends Registry<Biome>> getRegistryKey() {
        return Registries.BIOME;
    }
}
