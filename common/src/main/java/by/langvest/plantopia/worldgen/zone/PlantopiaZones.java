package by.langvest.plantopia.worldgen.zone;

import by.langvest.plantopia.event.PlantopiaTerraBlenderEvent;
import by.langvest.plantopia.registry.PlantopiaRegistries;
import by.langvest.plantopia.worldgen.zone.special.PlantopiaRegularOverworldZone;
import by.langvest.plantopia.worldgen.zone.special.PlantopiaSeasonalOverworldZone;
import by.langvest.plantopia.worldgen.zone.special.PlantopiaZone;
import by.langvest.toolkit.registry.RegistryObject;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

import static by.langvest.plantopia.util.helper.PlantopiaResourceHelper.plantopia;

public class PlantopiaZones {
    public static final RegistryObject<PlantopiaZone> OVERWORLD_REGULAR = registerZone("overworld_regular", name -> new PlantopiaRegularOverworldZone(name, 14));
    public static final RegistryObject<PlantopiaZone> OVERWORLD_SEASONAL = registerZone("overworld_seasonal", name -> new PlantopiaSeasonalOverworldZone(name, 12));

    public static <T extends PlantopiaZone> RegistryObject<T> registerZone(String name, Function<ResourceLocation, T> factory) {
        return registerZone(plantopia(name), factory);
    }

    public static <T extends PlantopiaZone> RegistryObject<T> registerZone(ResourceLocation identifier, Function<ResourceLocation, T> factory) {
        return PlantopiaRegistries.ZONE.register(identifier, () -> factory.apply(identifier));
    }

    public static void setup(PlantopiaTerraBlenderEvent.@NotNull Region event) {
        event.registerAll(PlantopiaRegistries.ZONE);
    }
}
