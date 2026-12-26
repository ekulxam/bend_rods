package survivalblock.bend_rods.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;

public class VerticalBentRodBlock extends HorizontallyRotatedRodBlock {
    public static final Map<Direction, VoxelShape> BOTTOM = Shapes.rotateHorizontal(
            Shapes.join(
                    Shapes.box(
                            0.4375, 0.4375, 0,
                            0.5625, 0.5625, 0.5625
                    ),
                    Shapes.box(
                            0.4375, 0, 0.4375,
                            0.5625, 0.5625, 0.5625
                    ),
                    BooleanOp.OR
            )
    );
    public static final Map<Direction, VoxelShape> TOP = Shapes.rotateHorizontal(
            Shapes.join(
                    Shapes.box(
                            0.4375, 0.4375, 0,
                            0.5625, 0.5625, 0.5625
                    ),
                    Shapes.box(
                            0.4375, 0.4375, 0.4375,
                            0.5625, 1, 0.5625
                    ),
                    BooleanOp.OR
            )
    );

    public static final EnumProperty<Half> HALF = BlockStateProperties.HALF;

    public VerticalBentRodBlock(Properties properties) {
        super(properties);
        this.stateDefinition.any()
                .setValue(HALF, Half.BOTTOM);
    }

    @Override
    public BlockState getStateForPlacement(final BlockPlaceContext context) {
        Direction clickedFace = context.getClickedFace();
        BlockPos pos = context.getClickedPos();
        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection())
                .setValue(HALF,
                        clickedFace != Direction.DOWN && (clickedFace == Direction.UP || !(context.getClickLocation().y - pos.getY() > 0.5))
                                ? Half.BOTTOM
                                : Half.TOP
                );
    }

    @Override
    protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, HALF);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return (state.getValue(HALF) == Half.BOTTOM ? BOTTOM : TOP).get(state.getValue(FACING));
    }
}
