package survivalblock.bend_rods.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;

public class VerticalGuideRodsBlock extends HorizontallyRotatedRodBlock {
    public static final Map<Direction, VoxelShape> SHAPES = Shapes.rotateHorizontal(
            Shapes.join(
                    UntetheredEndRodBlock.SHAPES.get(Direction.Axis.Y),
                    Shapes.join(
                            Shapes.box(
                                    0, 0.4375, 0.4375,
                                    0.5625, 0.5625, 0.5625
                            ),
                            Shapes.box(
                                    0.4375, 0.4375, 0,
                                    0.5625, 0.5625, 0.5625
                            ),
                            BooleanOp.OR
                    ),
                    BooleanOp.OR
            )
    );

    public VerticalGuideRodsBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(FACING));
    }
}
