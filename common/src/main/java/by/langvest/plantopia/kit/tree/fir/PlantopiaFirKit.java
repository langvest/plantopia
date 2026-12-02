package by.langvest.plantopia.kit.tree.fir;

import by.langvest.plantopia.block.PlantopiaBlocks;
import by.langvest.plantopia.event.PlantopiaDatagenBridgeEvent;
import by.langvest.plantopia.kit.config.PlantopiaTreeKitConfiguration;
import by.langvest.plantopia.kit.special.PlantopiaAbstractTreeKit;
import by.langvest.plantopia.kit.special.PlantopiaTreePlantKit;
import by.langvest.plantopia.kit.special.PlantopiaTreeTrunkKit;
import by.langvest.plantopia.kit.special.PlantopiaTreeStuffKit;
import by.langvest.plantopia.meta.object.PlantopiaBlockMeta.MetaType;
import by.langvest.toolkit.registry.RegistryObject;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.AbstractMegaTreeGrower;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class PlantopiaFirKit extends PlantopiaAbstractTreeKit {
    public final PlantopiaTreeStuffKit stuff;
    public final PlantopiaTreeTrunkKit trunk;
    public final PlantopiaTreePlantKit plant;

    public final PlantopiaFirWorldgenKit worldgen;
    public final AbstractTreeGrower treeGrower;

    public final RegistryObject<Block> sapling;
    public final RegistryObject<Block> leaves;

    public PlantopiaFirKit(
        String baseName,
        PlantopiaTreeKitConfiguration config
    ) {
        super(baseName, config);

        this.worldgen = createWorldgenKit(baseName);
        this.treeGrower = createTreeGrower(worldgen.feature);
        this.sapling = PlantopiaBlocks.registerBlock(baseName + "_sapling", properties -> new SaplingBlock(treeGrower, properties), config.applyMeta(MetaType.SAPLING));
        this.leaves = PlantopiaBlocks.registerBlock(baseName + "_leaves", LeavesBlock::new, config.applyMeta(MetaType.LEAVES));

        this.trunk = new PlantopiaTreeTrunkKit(baseName, config);
        this.plant = new PlantopiaTreePlantKit(baseName, trunk.wood, trunk.strippedWood, config);
        this.stuff = new PlantopiaTreeStuffKit(baseName, woodType, config);
    }

    protected static @NotNull PlantopiaFirWorldgenKit createWorldgenKit(String baseName) {
        return new PlantopiaFirWorldgenKit(
            baseName,
            PlantopiaBlocks.supposeBlock(baseName + "_log"),
            PlantopiaBlocks.supposeBlock(baseName + "_leaves"),
            PlantopiaBlocks.supposeBlock(baseName + "_sapling"),
            PlantopiaBlocks.supposeBlock(baseName + "_balk"),
            PlantopiaBlocks.supposeBlock(baseName + "_stub")
        );
    }

    protected AbstractTreeGrower createTreeGrower(PlantopiaFirFeatureKit feature) {
        return new AbstractMegaTreeGrower() {
            @Override
            protected @NotNull ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(@NotNull RandomSource random, boolean hasFlowers) {
                return random.nextInt(10) == 0 ? feature.tallTree : feature.tree;
            }

            @Override
            protected @Nullable ResourceKey<ConfiguredFeature<?, ?>> getConfiguredMegaFeature(RandomSource random) {
                return feature.megaTree;
            }
        };
    }

    @Override
    protected void addRecipes(PlantopiaDatagenBridgeEvent.RecipeEvent.Bridge bridge) {
        super.addRecipes(bridge);

        bridge.planksFromLogs(stuff.planks.get(), trunk.logsItemTag);
        bridge.planksFromBalks(stuff.planks.get(), plant.balksItemTag);
        bridge.hangingSign(stuff.hangingSign.get(), trunk.strippedLog.get());
        bridge.balksFromLogs(plant.balk.get(), trunk.log.get());
        bridge.balksFromLogs(plant.strippedBalk.get(), trunk.strippedLog.get());
    }
}
