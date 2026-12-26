package survivalblock.bend_rods.client.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Half;
import survivalblock.bend_rods.common.init.BendRodsBlocks;

import static net.minecraft.client.data.models.BlockModelGenerators.*;

public class BendRodsModelProvider extends FabricModelProvider {
    public BendRodsModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createRotatableColumn(BendRodsBlocks.BIG_END_ROD.getBlock());
        blockModelGenerators.createRotatableColumn(BendRodsBlocks.UNTETHERED_END_ROD.getBlock());
        blockModelGenerators.createRotatableColumn(BendRodsBlocks.TETRAPOD_ROD.getBlock());

        blockModelGenerators.createNonTemplateModelBlock(BendRodsBlocks.END_ROD_STAR.getBlock());

        blockModelGenerators.createNonTemplateHorizontalBlock(BendRodsBlocks.HORIZONTAL_BENT_ROD.getBlock());
        blockModelGenerators.createNonTemplateHorizontalBlock(BendRodsBlocks.VERTICAL_T_ROD.getBlock());
        blockModelGenerators.createNonTemplateHorizontalBlock(BendRodsBlocks.HORIZONTAL_T_ROD.getBlock());
        blockModelGenerators.createNonTemplateHorizontalBlock(BendRodsBlocks.VERTICAL_CROSS_RODS.getBlock());
        blockModelGenerators.createNonTemplateHorizontalBlock(BendRodsBlocks.HORIZONTAL_CROSS_RODS.getBlock());
        blockModelGenerators.createNonTemplateHorizontalBlock(BendRodsBlocks.VERTICAL_GUIDE_RODS.getBlock());

        createPseudoStairs(blockModelGenerators, BendRodsBlocks.VERTICAL_BENT_ROD.getBlock());
        createPseudoStairs(blockModelGenerators, BendRodsBlocks.CORNER_RODS.getBlock());
        createPseudoStairs(blockModelGenerators, BendRodsBlocks.NORMAL_T_ROD.getBlock());
        createPseudoStairs(blockModelGenerators, BendRodsBlocks.HORIZONTAL_GUIDE_RODS.getBlock());
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
    }

    public static void createPseudoStairs(BlockModelGenerators generators, Block block) {
        generators.blockStateOutput.accept(pseudoStairs(block));
        generators.registerSimpleItemModel(block, ModelLocationUtils.getModelLocation(block, "_bottom"));
    }

    public static BlockModelDefinitionGenerator pseudoStairs(Block block) {
        MultiVariant bottom = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(block, "_bottom"));
        MultiVariant top = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(block, "_top"));
        return MultiVariantGenerator.dispatch(block)
                .with(
                        PropertyDispatch.initial(BlockStateProperties.HORIZONTAL_FACING, BlockStateProperties.HALF)
                                .select(Direction.EAST, Half.BOTTOM, bottom.with(Y_ROT_90))
                                .select(Direction.WEST, Half.BOTTOM, bottom.with(Y_ROT_270))
                                .select(Direction.SOUTH, Half.BOTTOM, bottom.with(Y_ROT_180))
                                .select(Direction.NORTH, Half.BOTTOM, bottom)
                                .select(Direction.EAST, Half.TOP, top.with(Y_ROT_90))
                                .select(Direction.WEST, Half.TOP, top.with(Y_ROT_270))
                                .select(Direction.SOUTH, Half.TOP, top.with(Y_ROT_180))
                                .select(Direction.NORTH, Half.TOP, top)
                );

    }
}
