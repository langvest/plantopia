package by.langvest.plantopia.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import org.jetbrains.annotations.NotNull;

import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.plantopia;

public class PlantopiaBiomeTags {
    public static final TagKey<Biome> ALLOWS_QUAGMIRE = createBiomeTag("allows_quagmire");
    public static final TagKey<Biome> ALLOWS_FRAZIL = createBiomeTag("allows_frazil");
    public static final TagKey<Biome> ALLOWS_STONY_CLIFF = createBiomeTag("allows_stony_cliff");
    public static final TagKey<Biome> ALLOWS_PRAIRIE_GRASS = createBiomeTag("allows_prairie_grass");
    public static final TagKey<Biome> IS_SNOWY = createBiomeTag("is_snowy");
    public static final TagKey<Biome> IS_SWAMP = createBiomeTag("is_swamp");
    public static final TagKey<Biome> IS_MESA = createBiomeTag("is_mesa");
    public static final TagKey<Biome> IS_MARSH = createBiomeTag("is_marsh");
    public static final TagKey<Biome> IS_PALE = createBiomeTag("is_pale");
    public static final TagKey<Biome> IS_FIELD = createBiomeTag("is_field");
    public static final TagKey<Biome> IS_SEASONAL = createBiomeTag("is_seasonal");
    public static final TagKey<Biome> IS_QUICKSAND_PRECIPITABLE = createBiomeTag("is_quicksand_precipitable");

    public static @NotNull TagKey<Biome> createBiomeTag(String name) {
        return TagKey.create(Registries.BIOME, plantopia(name));
    }

    public static @NotNull TagKey<Biome> createBiomeHasFeatureTag(String featureName) {
        return TagKey.create(Registries.BIOME, plantopia("has_feature", featureName));
    }
}
