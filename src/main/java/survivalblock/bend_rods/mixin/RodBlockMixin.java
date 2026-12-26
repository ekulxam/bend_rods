package survivalblock.bend_rods.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.RodBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import survivalblock.bend_rods.common.block.BigEndRodBlock;

@Mixin(RodBlock.class)
public class RodBlockMixin {
    @ModifyReturnValue(method = "getShape", at = @At("RETURN"))
    private VoxelShape accurateToModel(VoxelShape original, BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return BigEndRodBlock.ACCURATE_END_ROD.get(state.getValue(DirectionalBlock.FACING));
    }
}
