package survivalblock.bend_rods.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class BendRodsDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(BendRodsEnUsLangProvider::new);
        pack.addProvider(BendRodsModelProvider::new);
        pack.addProvider(BendRodsRecipeProvider::new);
        pack.addProvider(BendRodsTagProviders.BendRodsBlockTagProvider::new);
	}
}
