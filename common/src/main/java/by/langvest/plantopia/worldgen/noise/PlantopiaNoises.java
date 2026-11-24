package by.langvest.plantopia.worldgen.noise;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import org.jetbrains.annotations.NotNull;

import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.plantopia;

/**
 * @see net.minecraft.data.worldgen.NoiseData
 * @see by.langvest.plantopia.neoforge.datagen.registry.PlantopiaRegistryProvider#addNoises
 */

@SuppressWarnings("JavadocReference")
public final class PlantopiaNoises {
    public static final ResourceKey<NormalNoise.NoiseParameters> WEIGHTED = createKey("weighted");
    public static final ResourceKey<NormalNoise.NoiseParameters> MARSH = createKey("marsh");
    public static final ResourceKey<NormalNoise.NoiseParameters> PODZOL = createKey("podzol");
    public static final ResourceKey<NormalNoise.NoiseParameters> COARSE_DIRT = createKey("coarse_dirt");
    public static final ResourceKey<NormalNoise.NoiseParameters> ROTTED_DIRT = createKey("rotted_dirt");
    public static final ResourceKey<NormalNoise.NoiseParameters> GRAVEL = createKey("gravel");
    public static final ResourceKey<NormalNoise.NoiseParameters> VEIN_1 = createKey("vein_1");
    public static final ResourceKey<NormalNoise.NoiseParameters> VEIN_2 = createKey("vein_2");
    public static final ResourceKey<NormalNoise.NoiseParameters> VEIN_3 = createKey("vein_3");
    public static final ResourceKey<NormalNoise.NoiseParameters> VEIN_4 = createKey("vein_4");
    public static final ResourceKey<NormalNoise.NoiseParameters> VEIN_5 = createKey("vein_5");
    public static final ResourceKey<NormalNoise.NoiseParameters> VEIN_6 = createKey("vein_6");

    public static @NotNull ResourceKey<NormalNoise.NoiseParameters> createKey(String name) {
        return ResourceKey.create(Registries.NOISE, plantopia(name));
    }
}
