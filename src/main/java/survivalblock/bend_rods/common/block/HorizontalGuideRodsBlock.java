package survivalblock.bend_rods.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;

public class HorizontalGuideRodsBlock extends VerticalBentRodBlock {
    public static final Map<Direction, VoxelShape> BOTTOM = Shapes.rotateHorizontal(
            Shapes.join(
                    UntetheredEndRodBlock.SHAPES.get(Direction.Axis.Z),
                    VerticalBentRodBlock.BOTTOM.get(Direction.WEST),
                    BooleanOp.OR
            )
    );
    public static final Map<Direction, VoxelShape> TOP = Shapes.rotateHorizontal(
            Shapes.join(
                    UntetheredEndRodBlock.SHAPES.get(Direction.Axis.Z),
                    VerticalBentRodBlock.TOP.get(Direction.WEST),
                    BooleanOp.OR
            )
    );

    public HorizontalGuideRodsBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return (state.getValue(HALF) == Half.BOTTOM ? HorizontalGuideRodsBlock.BOTTOM : HorizontalGuideRodsBlock.TOP).get(state.getValue(FACING));
    }
}
