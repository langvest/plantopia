package by.langvest.plantopia.client.color;

import by.langvest.toolkit.event.client.RegisterColorsEvent;
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@ParametersAreNonnullByDefault
public class PlantopiaItemColors {
    private static final List<Pair<Set<Item>, ItemColor>> ITEM_COLORS = Lists.newArrayList();

    public static void add(ItemLike item, ItemColor itemColor) {
        add(Set.of(item.asItem()), itemColor);
    }

    public static void add(Set<? extends ItemLike> items, ItemColor itemColor) {
        ITEM_COLORS.add(Pair.of(items.stream().map(ItemLike::asItem).collect(Collectors.toSet()), itemColor));
    }

    public static void setup(RegisterColorsEvent.ItemEvent event) {
        PlantopiaColors.setupCommonColors();
        PlantopiaColors.setupItemColors(event.getBlockColors());

        event.registerAll(ITEM_COLORS);
    }
}
