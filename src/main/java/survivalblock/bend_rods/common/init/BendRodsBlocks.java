package survivalblock.bend_rods.common.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import survivalblock.atmosphere.registrar.annotation.ConstructBlock;
import survivalblock.atmosphere.registrar.annotation.ConstructItem;
import survivalblock.atmosphere.registrar.delayed.DelayedBlockRegistrant;
import survivalblock.atmosphere.registrar.wrapper.BlockPresenter;
import survivalblock.bend_rods.common.BendRods;
import survivalblock.bend_rods.common.block.BigEndRodBlock;

@ConstructBlock
public final class BendRodsBlocks {
    private BendRodsBlocks() {
    }

    @SuppressWarnings("deprecation")
    public static final DelayedBlockRegistrant REGISTRANT = new DelayedBlockRegistrant(BendRods.MOD_ID)
            .setDefaultSettings(settings ->
                    settings.forceSolidOff()
                            .instabreak()
                            .lightLevel(_ -> 14)
                            .sound(BlockSoundSets.WOOD)
                            .noOcclusion()
            );

    @ConstructItem
    public static final BlockPresenter<Block> BIG_END_ROD = REGISTRANT.registerAndPresent(BigEndRodBlock::new, BlockBehaviour.Properties.of());

    public static void init() {
        REGISTRANT.consumeAll();
    }
}
