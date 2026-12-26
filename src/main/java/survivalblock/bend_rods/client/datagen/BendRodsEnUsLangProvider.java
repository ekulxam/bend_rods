package survivalblock.bend_rods.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.TagKey;
import survivalblock.atmosphere.registrar.wrapper.BlockPresenter;
import survivalblock.bend_rods.common.init.BendRodsBlocks;

import java.lang.reflect.Field;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;

public class BendRodsEnUsLangProvider extends FabricLanguageProvider {
    public BendRodsEnUsLangProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        for (Field field : BendRodsBlocks.class.getDeclaredFields()) {
            try {
                Object obj = field.get(null);
                if (obj instanceof BlockPresenter<?> presenter) {
                    translationBuilder.add(presenter.getBlock(), this.caseCorrect(field.getName()));
                } else if (obj instanceof TagKey<?> tagKey) {
                    translationBuilder.add(tagKey, this.caseCorrect(field.getName()));
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public String caseCorrect(String original) {
        original = original.toLowerCase(Locale.ROOT);
        original = original.substring(0, 1).toUpperCase(Locale.ROOT) + original.substring(1);
        StringBuilder builder = new StringBuilder(original);
        boolean wasPreviouslyUnderscore = false;
        for (int i = 0; i < original.length(); i++) {
            char c = builder.charAt(i);
            if (c == '_') {
                wasPreviouslyUnderscore = true;
                builder.setCharAt(i, ' ');
            } else if (wasPreviouslyUnderscore) {
                wasPreviouslyUnderscore = false;
                builder.setCharAt(i, Character.toUpperCase(c));
            }
        }
        return builder.toString();
    }
}
