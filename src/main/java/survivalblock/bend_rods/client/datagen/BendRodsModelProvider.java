package survivalblock.bend_rods.client.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import survivalblock.bend_rods.common.init.BendRodsBlocks;

public class BendRodsModelProvider extends FabricModelProvider {
    public BendRodsModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createRotatableColumn(BendRodsBlocks.BIG_END_ROD.getBlock());
        blockModelGenerators.createRotatableColumn(BendRodsBlocks.UNTETHERED_END_ROD.getBlock());
        blockModelGenerators.createNonTemplateModelBlock(BendRodsBlocks.END_ROD_STAR.getBlock());
        blockModelGenerators.createNonTemplateHorizontalBlock(BendRodsBlocks.VERTICAL_T_ROD.getBlock());
        blockModelGenerators.createNonTemplateHorizontalBlock(BendRodsBlocks.HORIZONTAL_T_ROD.getBlock());
        blockModelGenerators.createNonTemplateHorizontalBlock(BendRodsBlocks.VERTICAL_TWIN_RODS.getBlock());
        blockModelGenerators.createNonTemplateHorizontalBlock(BendRodsBlocks.HORIZONTAL_TWIN_RODS.getBlock());
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
    }
}
