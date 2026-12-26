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
                    .add(BendRodsBlocks.UNTETHERED_END_ROD.getBlockItemIdOrThrow());
        }
    }
}
