package survivalblock.bend_rods.common.init;

import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import survivalblock.atmosphere.registrar.annotation.ConstructBlock;
import survivalblock.atmosphere.registrar.annotation.ConstructItem;
import survivalblock.atmosphere.registrar.delayed.DelayedBlockRegistrant;
import survivalblock.atmosphere.registrar.wrapper.BlockPresenter;
import survivalblock.bend_rods.common.BendRods;
import survivalblock.bend_rods.common.block.VerticalBentRodBlock;
import survivalblock.bend_rods.common.block.BigEndRodBlock;
import survivalblock.bend_rods.common.block.EndRodStarBlock;
import survivalblock.bend_rods.common.block.UntetheredEndRodBlock;
import survivalblock.bend_rods.common.block.t_rod.HorizontalTRodBlock;
import survivalblock.bend_rods.common.block.t_rod.TRodBlock;
import survivalblock.bend_rods.common.block.t_rod.VerticalTRodBlock;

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

    public static final TagKey<Block> UNTETHERED_END_RODS = REGISTRANT.tag("untethered_end_rods");

    @ConstructItem
    public static final BlockPresenter<BigEndRodBlock> BIG_END_ROD = REGISTRANT.registerAndPresent(BigEndRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<UntetheredEndRodBlock> UNTETHERED_END_ROD = REGISTRANT.registerAndPresent(UntetheredEndRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<VerticalBentRodBlock> VERTICAL_BENT_ROD = REGISTRANT.registerAndPresent(VerticalBentRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<VerticalTRodBlock> VERTICAL_T_ROD = REGISTRANT.registerAndPresent(VerticalTRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<HorizontalTRodBlock> HORIZONTAL_T_ROD = REGISTRANT.registerAndPresent(HorizontalTRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<TRodBlock> VERTICAL_TWIN_RODS = REGISTRANT.registerAndPresent(TRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<TRodBlock> HORIZONTAL_TWIN_RODS = REGISTRANT.registerAndPresent(TRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<EndRodStarBlock> END_ROD_STAR = REGISTRANT.registerAndPresent(EndRodStarBlock::new, BlockBehaviour.Properties.of());

    public static void init() {
        REGISTRANT.consumeAll();
    }
}
