package by.langvest.plantopia.worldgen.zone.special;

import net.minecraft.resources.ResourceLocation;
import terrablender.api.Region;
import terrablender.api.RegionType;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public abstract class PlantopiaZone extends Region {
    public PlantopiaZone(ResourceLocation name, RegionType type, int weight) {
        super(name, type, weight);
    }
}
