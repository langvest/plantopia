package by.langvest.plantopia.worldgen.noise.special;

import by.langvest.plantopia.registry.PlantopiaRegistries;
import by.langvest.plantopia.worldgen.noise.PlantopiaNoiseProviderType;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public abstract class PlantopiaNoiseProvider {
    public static final Codec<PlantopiaNoiseProvider> CODEC = PlantopiaRegistries.NOISE_PROVIDER_TYPE.byNameCodec().dispatch(PlantopiaNoiseProvider::type, PlantopiaNoiseProviderType::codec);

    protected abstract PlantopiaNoiseProviderType<?> type();

    public double getValue(BlockPos pos) {
        return getValue(pos.getX(), pos.getZ());
    }

    public abstract double getValue(double x, double z);
}
