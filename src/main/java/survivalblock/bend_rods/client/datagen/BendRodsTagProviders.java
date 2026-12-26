package survivalblock.bend_rods.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import survivalblock.bend_rods.common.init.BendRodsBlocks;

import java.util.concurrent.CompletableFuture;

public class BendRodsTagProviders {
    public static class BendRodsBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
        public BendRodsBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
            super(output, registryLookupFuture);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            this.builder(BendRodsBlocks.UNTETHERED_END_RODS)
                    .add(BendRodsBlocks.UNTETHERED_END_ROD.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.VERTICAL_BENT_ROD.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.HORIZONTAL_BENT_ROD.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.VERTICAL_T_ROD.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.HORIZONTAL_T_ROD.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.NORMAL_T_ROD.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.CORNER_RODS.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.VERTICAL_CROSS_RODS.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.HORIZONTAL_CROSS_RODS.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.VERTICAL_GUIDE_RODS.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.HORIZONTAL_GUIDE_RODS.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.TETRAPOD_ROD.getBlockItemIdOrThrow())
                    .add(BendRodsBlocks.END_ROD_STAR.getBlockItemIdOrThrow());
        }
    }
}
