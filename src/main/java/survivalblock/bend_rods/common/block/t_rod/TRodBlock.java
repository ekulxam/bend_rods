package survivalblock.bend_rods.common.block.t_rod;

import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;
import survivalblock.bend_rods.common.block.HorizontallyRotatedRodBlock;

public class TRodBlock extends HorizontallyRotatedRodBlock {
    public TRodBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockState getStateForPlacement(final BlockPlaceContext context) {
        if (context.getClickedFace().getAxis() == Direction.Axis.Y) {
            return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
        }
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
    }
}
