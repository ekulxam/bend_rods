package survivalblock.bend_rods.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.EndRodBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;

public class UntetheredEndRodBlock extends EndRodBlock {
    public static final Map<Direction.Axis, VoxelShape> SHAPES = Shapes.rotateAllAxis(
            Shapes.box(
                    0.4375, 0.4375, 0,
                    0.5625, 0.5625, 1
            )
    );

    public UntetheredEndRodBlock(Properties properties) {
        super(properties);
    }

    protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        return SHAPES.get(state.getValue(FACING).getAxis());
    }
}
