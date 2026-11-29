package by.langvest.plantopia.worldgen.noise;

import by.langvest.plantopia.registry.PlantopiaRegistries;
import by.langvest.plantopia.worldgen.noise.special.PlantopiaBiomeNoise;
import by.langvest.plantopia.worldgen.noise.special.PlantopiaMultiNoise;
import by.langvest.plantopia.worldgen.noise.special.PlantopiaNoiseProvider;
import by.langvest.plantopia.worldgen.noise.special.PlantopiaSimpleNoise;
import by.langvest.toolkit.event.RegisterEvent;
import by.langvest.toolkit.registry.RegistryObject;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.function.Supplier;

import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.plantopia;

@ParametersAreNonnullByDefault
public class PlantopiaNoiseProviderTypes {
    public static final RegistryObject<PlantopiaNoiseProviderType<PlantopiaSimpleNoise>> SIMPLE_NOISE = registerNoiseProviderType("simple_noise", () -> new PlantopiaNoiseProviderType<>(PlantopiaSimpleNoise.CODEC));
    public static final RegistryObject<PlantopiaNoiseProviderType<PlantopiaBiomeNoise>> BIOME_NOISE = registerNoiseProviderType("biome_noise", () -> new PlantopiaNoiseProviderType<>(PlantopiaBiomeNoise.CODEC));
    public static final RegistryObject<PlantopiaNoiseProviderType<PlantopiaMultiNoise>> MULTI_NOISE = registerNoiseProviderType("multi_noise", () -> new PlantopiaNoiseProviderType<>(PlantopiaMultiNoise.CODEC));

    private static <P extends PlantopiaNoiseProvider> @NotNull RegistryObject<PlantopiaNoiseProviderType<P>> registerNoiseProviderType(String name, Supplier<PlantopiaNoiseProviderType<P>> supplier) {
        return registerNoiseProviderType(plantopia(name), supplier);
    }

    private static <P extends PlantopiaNoiseProvider> @NotNull RegistryObject<PlantopiaNoiseProviderType<P>> registerNoiseProviderType(ResourceLocation identifier, Supplier<PlantopiaNoiseProviderType<P>> supplier) {
        return PlantopiaRegistries.NOISE_PROVIDER_TYPE.register(identifier, supplier);
    }

    public static void setup(@NotNull RegisterEvent event) {}
}
