package survivalblock.bend_rods.mixin;

import net.minecraft.world.level.block.EndRodBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import survivalblock.bend_rods.common.block.BigEndRodBlock;

@Mixin(EndRodBlock.class)
public class EndRodBlockMixin {
    // It doesn't even work as intended but it will do for now
    @ModifyVariable(method = "animateTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextInt(I)I"), name = "r")
    private double outsideParticle(double r) {
        return (EndRodBlock) (Object) this instanceof BigEndRodBlock ? r * 3.5F: r; // 14/4
    }
}
