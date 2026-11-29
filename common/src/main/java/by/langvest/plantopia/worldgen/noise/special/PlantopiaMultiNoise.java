package by.langvest.plantopia.worldgen.noise.special;

import by.langvest.plantopia.worldgen.noise.PlantopiaNoiseProviderType;
import by.langvest.plantopia.worldgen.noise.PlantopiaNoiseProviderTypes;
import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Mth;
import net.minecraft.util.StringRepresentable;
import org.apache.commons.lang3.function.TriFunction;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

@ParametersAreNonnullByDefault
public class PlantopiaMultiNoise extends PlantopiaNoiseProvider {
    public static final Codec<PlantopiaMultiNoise> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        Operation.CODEC.fieldOf("operation").forGetter(it -> it.operation),
        Entry.CODEC.listOf().fieldOf("entries").forGetter(it -> it.entries)
    ).apply(instance, PlantopiaMultiNoise::new));

    private final Operation operation;
    private final List<Entry> entries;

    private PlantopiaMultiNoise(Operation operation, List<Entry> entries) {
        this.operation = operation;
        this.entries = entries;
    }

    @Contract("_, _ -> new")
    public static @NotNull PlantopiaMultiNoise of(Operation operation, List<Entry> entries) {
        return new PlantopiaMultiNoise(operation, entries);
    }

    public Operation getOperation() {
        return operation;
    }

    public List<Entry> getEntries() {
        return entries;
    }

    @Override
    protected PlantopiaNoiseProviderType<?> type() {
        return PlantopiaNoiseProviderTypes.MULTI_NOISE.get();
    }

    @Override
    public double getValue(double x, double z) {
        if (entries.isEmpty()) return 0;
        return Mth.clamp(operation.apply(entries, x, z), -1.0, 1.0);
    }

    public static @NotNull Builder builder(Operation operation) {
        return new Builder(operation);
    }

    public record Entry(PlantopiaNoiseProvider provider, double weight) {
        public static final Codec<Entry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            PlantopiaNoiseProvider.CODEC.fieldOf("provider").forGetter(it -> it.provider),
            Codec.DOUBLE.fieldOf("weight").forGetter(it -> it.weight)
        ).apply(instance, Entry::new));
    }

    public static class Builder {
        private final Operation operation;
        private final List<Entry> entries = Lists.newArrayList();

        public Builder(Operation operation) {
            this.operation = operation;
        }

        public Builder add(PlantopiaNoiseProvider provider, double weight) {
            entries.add(new Entry(provider, weight));
            return this;
        }

        @Contract(" -> new")
        public PlantopiaMultiNoise build() {
            return new PlantopiaMultiNoise(operation, entries);
        }
    }

    public enum Operation implements StringRepresentable {
        ADD("ADD", Operation::sum),
        MULTIPLY("MULTIPLY", Operation::multiply),
        SUBTRACT("SUBTRACT", Operation::subtract),
        MIN("MIN", Operation::min),
        MAX("MAX", Operation::max),
        AVERAGE("AVERAGE", Operation::average),
        SCREEN("SCREEN", Operation::screen);

        public static final Codec<Operation> CODEC = StringRepresentable.fromEnum(Operation::values);
        private final String serializationKey;
        private final TriFunction<List<Entry>, Double, Double, Double> operationFn;

        Operation(String serializationKey, TriFunction<List<Entry>, Double, Double, Double> operationFn) {
            this.serializationKey = serializationKey;
            this.operationFn = operationFn;
        }

        @Override
        public @NotNull String getSerializedName() {
            return serializationKey;
        }

        public double apply(List<Entry> entries, double x, double z) {
            return operationFn.apply(entries, x, z);
        }

        private static double sum(List<Entry> entries, double x, double z) {
            double sum = 0;
            for (var entry : entries) {
                sum += entry.provider.getValue(x, z) * entry.weight;
            }
            return sum;
        }

        private static double multiply(List<Entry> entries, double x, double z) {
            // Weights are ignored on purpose. A negative or fractional weight
            // would break the sign or produce NaN, so a plain product is used.
            double product = 1.0;
            for (var entry : entries) {
                product *= entry.provider.getValue(x, z);
            }
            return product;
        }

        private static double subtract(List<Entry> entries, double x, double z) {
            // The first entry is the base. Every following entry is subtracted
            // from it, scaled by its own weight. Order matters here.
            var it = entries.iterator();
            var first = it.next();
            double result = first.provider.getValue(x, z) * first.weight;
            while (it.hasNext()) {
                var entry = it.next();
                result -= entry.provider.getValue(x, z) * entry.weight;
            }
            return result;
        }

        private static double min(List<Entry> entries, double x, double z) {
            // Weights are ignored on purpose. A negative weight would turn
            // a minimum into a maximum and confuse the result.
            double result = Double.POSITIVE_INFINITY;
            for (var entry : entries) {
                result = Math.min(result, entry.provider.getValue(x, z));
            }
            return result;
        }

        private static double max(List<Entry> entries, double x, double z) {
            // Weights are ignored on purpose, for the same reason as in min.
            double result = Double.NEGATIVE_INFINITY;
            for (var entry : entries) {
                result = Math.max(result, entry.provider.getValue(x, z));
            }
            return result;
        }

        private static double average(List<Entry> entries, double x, double z) {
            // Weighted average. The absolute value of each weight is used in
            // the divisor so that negative weights cannot cancel each other
            // out and cause a division by zero. Falls back to zero when the
            // total weight is zero.
            double weightedSum = 0;
            double weightSum = 0;
            for (var entry : entries) {
                double w = entry.weight;
                weightedSum += entry.provider.getValue(x, z) * w;
                weightSum += Math.abs(w);
            }
            if (weightSum == 0) return 0;
            return weightedSum / weightSum;
        }

        private static double screen(List<Entry> entries, double x, double z) {
            // Soft blend. Each noise value is first remapped from its usual
            // range into the zero to one range, combined together, and then
            // remapped back. Negative weights are clamped to zero so that the
            // power operation stays well defined.
            double product = 1.0;
            for (var entry : entries) {
                double v = entry.provider.getValue(x, z);
                double a = (v + 1.0) * 0.5;
                a = Mth.clamp(a, 0.0, 1.0);
                double w = Math.max(0.0, entry.weight);
                double aw = (w == 1.0) ? a : Math.pow(a, w);
                product *= (1.0 - aw);
            }
            double screened = 1.0 - product;
            return screened * 2.0 - 1.0;
        }
    }
}
