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

public class NormalTRodBlock extends VerticalBentRodBlock {
    public static final Map<Direction, VoxelShape> BOTTOM = Shapes.rotateHorizontal(
            Shapes.join(
                    UntetheredEndRodBlock.SHAPES.get(Direction.Axis.Z),
                    Shapes.box(
                            0.4375, 0, 0.4375,
                            0.5625, 0.5625, 0.5625
                    ),
                    BooleanOp.OR
            )
    );
    public static final Map<Direction, VoxelShape> TOP = Shapes.rotateHorizontal(
            Shapes.join(
                    UntetheredEndRodBlock.SHAPES.get(Direction.Axis.Z),
                    Shapes.box(
                            0.4375, 0.4375, 0.4375,
                            0.5625, 1, 0.5625
                    ),
                    BooleanOp.OR
            )
    );

    public NormalTRodBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return (state.getValue(HALF) == Half.BOTTOM ? NormalTRodBlock.BOTTOM : NormalTRodBlock.TOP).get(state.getValue(FACING));
    }
}
