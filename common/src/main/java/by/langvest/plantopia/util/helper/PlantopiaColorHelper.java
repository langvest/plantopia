package by.langvest.plantopia.util.helper;

import by.langvest.plantopia.worldgen.noise.special.PlantopiaNoiseProvider;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public final class PlantopiaColorHelper {
    public static int hexToInt(String hexColor) {
        if (hexColor.startsWith("#")) {
            hexColor = hexColor.substring(1);
        }

        // LanGvest: If the color is in RRGGBB format, add FF for full opacity.
        if (hexColor.length() == 6) {
            hexColor = "FF" + hexColor;
        }

        return (int) Long.parseLong(hexColor, 16);
    }

    public static float red(int color) {
        return (color >> 16 & 0xFF) / 255.0F;
    }

    public static float green(int color) {
        return (color >> 8 & 0xFF) / 255.0F;
    }

    public static float blue(int color) {
        return (color & 0xFF) / 255.0F;
    }

    /**
     * Converts a packed ARGB color to HSV. Alpha is ignored.
     * Returns {hue, saturation, value} each in [0, 1].
     */
    public static float @NotNull [] rgbToHsv(int color) {
        float r = red(color);
        float g = green(color);
        float b = blue(color);

        float max = Math.max(r, Math.max(g, b));
        float min = Math.min(r, Math.min(g, b));
        float delta = max - min;

        float hue;
        if (delta == 0.0F) {
            hue = 0.0F;
        } else if (max == r) {
            hue = ((g - b) / delta) % 6.0F;
        } else if (max == g) {
            hue = (b - r) / delta + 2.0F;
        } else {
            hue = (r - g) / delta + 4.0F;
        }
        hue /= 6.0F;
        if (hue < 0.0F) hue += 1.0F;

        float saturation = max == 0.0F ? 0.0F : delta / max;
        float value = max;

        return new float[]{hue, saturation, value};
    }

    /**
     * Converts HSV to a packed RGB color (alpha is set to 0xFF).
     * Hue wraps around; saturation and value are clamped to [0, 1].
     */
    public static int hsvToRgb(float hue, float saturation, float value) {
        // Hue wraps around freely, so negative or large values are fine.
        hue = ((hue % 1.0F) + 1.0F) % 1.0F;
        saturation = clamp01(saturation);
        value = clamp01(value);

        float h = hue * 6.0F;
        int sector = (int) Math.floor(h);
        float f = h - sector;

        float p = value * (1.0F - saturation);
        float q = value * (1.0F - saturation * f);
        float t = value * (1.0F - saturation * (1.0F - f));

        float r, g, b;
        switch (sector % 6) {
            case 0 -> { r = value; g = t; b = p; }
            case 1 -> { r = q; g = value; b = p; }
            case 2 -> { r = p; g = value; b = t; }
            case 3 -> { r = p; g = q; b = value; }
            case 4 -> { r = t; g = p; b = value; }
            default -> { r = value; g = p; b = q; }
        }

        return 0xFF000000
            | ((int) (r * 255.0F + 0.5F) << 16)
            | ((int) (g * 255.0F + 0.5F) << 8)
            | (int) (b * 255.0F + 0.5F);
    }

    /**
     * Replaces the alpha channel of {@code color} with the alpha of {@code alphaSource}.
     */
    public static int withAlpha(int color, int alphaSource) {
        return (color & 0x00FFFFFF) | (alphaSource & 0xFF000000);
    }

    /**
     * Smooth Hermite interpolation between two edges. Used to soften zone borders.
     * Returns 0 below {@code edge0}, 1 above {@code edge1}, smooth in between.
     */
    public static float smoothstep(float edge0, float edge1, float x) {
        if (edge0 == edge1) {
            return x < edge0 ? 0.0F : 1.0F;
        }
        float t = clamp01((x - edge0) / (edge1 - edge0));
        return t * t * (3.0F - 2.0F * t);
    }

    /**
     * Picks one of three colors (light, base, dark) based on noise at the given position.
     * <p>
     * Noise is sampled from {@code noiseConfig} in [-1, 1]. The base zone occupies
     * {@code [-balance, +balance]}. Values above go to the light color, below to the dark color.
     * {@code softness} smooths the transitions between zones (0 = hard edges, 1 = very soft).
     * <p>
     * {@code lightnessShift}, {@code saturationShift}, and {@code hueShift} are applied
     * to the base color in opposite directions to produce the light and dark variants.
     * Signs matter: negative values flip the direction for both variants at once.
     */
    public static int diversifyColor(
        int baseColor,
        @Nullable BlockPos pos,
        PlantopiaNoiseProvider noiseProvider,
        float lightnessShift,
        float saturationShift,
        float hueShift,
        float softness,
        float balance
    ) {
        if (pos == null) {
            return baseColor;
        }

        float[] hsv = rgbToHsv(baseColor);
        float h = hsv[0];
        float s = hsv[1];
        float v = hsv[2];

        int lightColor = hsvToRgb(h + hueShift, s + saturationShift, v + lightnessShift);
        int darkColor = hsvToRgb(h - hueShift, s - saturationShift, v - lightnessShift);

        float noise = (float) noiseProvider.getValue(pos); // expected in [-1, 1]
        float clampedBalance = clamp01(balance);
        float clampedSoftness = clamp01(softness);

        // Half-width of the smoothing band around each base-zone border.
        // softness = 0 -> hard edges. softness = 1 -> the band is as wide as the base zone itself.
        // Clamping to the base-zone half-width guarantees the band never reaches into
        // the opposite zone, so the base zone can never be fully eaten by smoothing.
        float band = Math.min(clampedSoftness * clampedBalance, clampedBalance);

        // If balance is 0 there is no base zone at all: split the range evenly at noise = 0.
        // (band is also 0 here, so both smoothsteps act as hard thresholds at 0.)
        float upperEdge = clampedBalance;
        float lowerEdge = -clampedBalance;

        // Weight of the light zone: 0 at/below the upper border, 1 above it (smoothly).
        float lightWeight = smoothstep(upperEdge - band, upperEdge + band, noise);
        // Weight of the dark zone: 1 below the lower border, 0 at/above it (smoothly).
        // Note: we evaluate smoothstep directly on `noise` (not `-noise`) and invert it,
        // because the dark zone lives *below* the lower edge, not mirrored across zero.
        float darkWeight = 1.0F - smoothstep(lowerEdge - band, lowerEdge + band, noise);

        float baseWeight = Math.max(0.0F, 1.0F - lightWeight - darkWeight);

        // Normalize so the three weights always sum to 1.
        float total = lightWeight + darkWeight + baseWeight;
        if (total <= 0.0F) {
            return baseColor;
        }

        lightWeight /= total;
        darkWeight /= total;
        baseWeight /= total;

        int mixedColor = blend(baseColor, lightColor, darkColor, baseWeight, lightWeight, darkWeight);
        return withAlpha(mixedColor, baseColor);
    }

    /**
     * Blends three colors by their weights (weights are expected to sum to 1).
     */
    private static int blend(int baseColor, int lightColor, int darkColor, float baseWeight, float lightWeight, float darkWeight) {
        float r = red(baseColor) * baseWeight + red(lightColor) * lightWeight + red(darkColor) * darkWeight;
        float g = green(baseColor) * baseWeight + green(lightColor) * lightWeight + green(darkColor) * darkWeight;
        float b = blue(baseColor) * baseWeight + blue(lightColor) * lightWeight + blue(darkColor) * darkWeight;
        return 0xFF000000
            | ((int) (r * 255.0F + 0.5F) << 16)
            | ((int) (g * 255.0F + 0.5F) << 8)
            | (int) (b * 255.0F + 0.5F);
    }

    private static float clamp01(float value) {
        return value < 0.0F ? 0.0F : Math.min(value, 1.0F);
    }
}
