package survivalblock.bend_rods.common.init;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import survivalblock.atmosphere.registrar.annotation.ConstructBlock;
import survivalblock.atmosphere.registrar.annotation.ConstructItem;
import survivalblock.atmosphere.registrar.delayed.DelayedBlockRegistrant;
import survivalblock.atmosphere.registrar.wrapper.BlockPresenter;
import survivalblock.bend_rods.common.BendRods;
import survivalblock.bend_rods.common.block.*;
import survivalblock.bend_rods.common.block.t_rod.HorizontalTRodBlock;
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
    public static final BlockPresenter<HorizontalBentRodBlock> HORIZONTAL_BENT_ROD = REGISTRANT.registerAndPresent(HorizontalBentRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<VerticalTRodBlock> VERTICAL_T_ROD = REGISTRANT.registerAndPresent(VerticalTRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<HorizontalTRodBlock> HORIZONTAL_T_ROD = REGISTRANT.registerAndPresent(HorizontalTRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<NormalTRodBlock> NORMAL_T_ROD = REGISTRANT.registerAndPresent(NormalTRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<CornerRodsBlock> CORNER_RODS = REGISTRANT.registerAndPresent(CornerRodsBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<VerticalCrossRodsBlock> VERTICAL_CROSS_RODS = REGISTRANT.registerAndPresent(VerticalCrossRodsBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<HorizontalCrossRodsBlock> HORIZONTAL_CROSS_RODS = REGISTRANT.registerAndPresent(HorizontalCrossRodsBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<VerticalGuideRodsBlock> VERTICAL_GUIDE_RODS = REGISTRANT.registerAndPresent(VerticalGuideRodsBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<HorizontalGuideRodsBlock> HORIZONTAL_GUIDE_RODS = REGISTRANT.registerAndPresent(HorizontalGuideRodsBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<TetrapodRodBlock> TETRAPOD_ROD = REGISTRANT.registerAndPresent(TetrapodRodBlock::new, BlockBehaviour.Properties.of());

    @ConstructItem
    public static final BlockPresenter<EndRodStarBlock> END_ROD_STAR = REGISTRANT.registerAndPresent(EndRodStarBlock::new, BlockBehaviour.Properties.of());

    public static void init() {
        REGISTRANT.consumeAll();
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
            output.insertAfter(
                    Items.END_ROD,
                    BIG_END_ROD,
                    UNTETHERED_END_ROD,
                    VERTICAL_BENT_ROD,
                    HORIZONTAL_BENT_ROD,
                    VERTICAL_T_ROD,
                    HORIZONTAL_T_ROD,
                    NORMAL_T_ROD,
                    CORNER_RODS,
                    VERTICAL_CROSS_RODS,
                    HORIZONTAL_CROSS_RODS,
                    VERTICAL_GUIDE_RODS,
                    HORIZONTAL_GUIDE_RODS,
                    TETRAPOD_ROD,
                    END_ROD_STAR
            );
        });
    }
}
