package survivalblock.bend_rods.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.EndRodBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import survivalblock.bend_rods.common.block.TetrapodRodBlock;
import survivalblock.bend_rods.common.init.BendRodsBlocks;

@Mixin(EndRodBlock.class)
public class EndRodBlockMixin {
    @ModifyExpressionValue(method = "getStateForPlacement", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;is(Ljava/lang/Object;)Z"))
    private boolean reverseIfUntethered0(boolean original, @Local(name = "blockState") BlockState blockState) {
        //noinspection ConstantValue
        return original || (blockState.is(BendRodsBlocks.UNTETHERED_END_RODS) && !((EndRodBlock) (Object) this instanceof TetrapodRodBlock));
    }

    @WrapOperation(method = "getStateForPlacement", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;getValue(Lnet/minecraft/world/level/block/state/properties/Property;)Ljava/lang/Comparable;"))
    private <T extends Comparable<T>> T reverseIfUntethered1(BlockState instance, Property<T> property, Operation<T> original, @Local(name = "clickedFace") Direction clickedFace) {
        return instance.is(BendRodsBlocks.UNTETHERED_END_RODS) ? (T) clickedFace : original.call(instance, property);
    }
}
