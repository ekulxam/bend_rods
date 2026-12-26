package survivalblock.bend_rods.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;
import survivalblock.bend_rods.common.init.BendRodsBlocks;
import survivalblock.volucraft.common.recipe.datagen.ShapedAmalgamationRecipeBuilder;
import survivalblock.volucraft.common.recipe.datagen.ShapelessAmalgamationRecipeBuilder;
import survivalblock.volucraft.mixin.RecipeProviderAccessor;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.world.level.block.Blocks.END_ROD;

public class BendRodsRecipeProvider extends FabricRecipeProvider {
    public BendRodsRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                HolderGetter<Item> items = ((RecipeProviderAccessor) (Object) this).volucraft$getItems();
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.BIG_END_ROD)
                        .pattern(List.of(
                                "|||",
                                "|||",
                                "|||"
                        ))
                        .define('|', END_ROD)
                        .unlockedBy(getHasName(END_ROD), has(END_ROD))
                        .save(this.output);
                ShapelessAmalgamationRecipeBuilder.shapeless(items, RecipeCategory.DECORATIONS, BendRodsBlocks.UNTETHERED_END_ROD)
                        .requires(END_ROD, 2)
                        .unlockedBy(getHasName(END_ROD), has(END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.VERTICAL_BENT_ROD, 3)
                        .pattern(List.of(
                                "|  ",
                                "   ",
                                "   "
                        ))
                        .pattern(List.of(
                                "|| ",
                                "   ",
                                "   "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.HORIZONTAL_BENT_ROD, 3)
                        .pattern(List.of(
                                "   ",
                                "|| ",
                                " | "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.VERTICAL_T_ROD, 2)
                        .pattern(List.of(
                                "   ",
                                " | ",
                                "   "
                        ))
                        .pattern(List.of(
                                "   ",
                                " ||",
                                "   "
                        ))
                        .pattern(List.of(
                                "   ",
                                " | ",
                                "   "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.HORIZONTAL_T_ROD, 2)
                        .pattern(List.of(
                                " | ",
                                "|| ",
                                " | "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.NORMAL_T_ROD, 2)
                        .pattern(List.of(
                                " | ",
                                "   ",
                                "   "
                        ))
                        .pattern(List.of(
                                "|||",
                                "   ",
                                "   "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.CORNER_RODS, 2)
                        .pattern(List.of(
                                "|  ",
                                "   ",
                                "   "
                        ))
                        .pattern(List.of(
                                "|| ",
                                "|  ",
                                "   "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.VERTICAL_CROSS_RODS, 2)
                        .pattern(List.of(
                                " | ",
                                "   ",
                                "   "
                        ))
                        .pattern(List.of(
                                "|||",
                                "   ",
                                "   "
                        ))
                        .pattern(List.of(
                                " | ",
                                "   ",
                                "   "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.HORIZONTAL_CROSS_RODS, 2)
                        .pattern(List.of(
                                " | ",
                                "|||",
                                " | "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.VERTICAL_GUIDE_RODS, 2)
                        .pattern(List.of(
                                " | ",
                                "   ",
                                "   "
                        ))
                        .pattern(List.of(
                                "|| ",
                                " | ",
                                "   "
                        ))
                        .pattern(List.of(
                                " | ",
                                "   ",
                                "   "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.HORIZONTAL_GUIDE_RODS, 2)
                        .pattern(List.of(
                                " | ",
                                "   ",
                                "   "
                        ))
                        .pattern(List.of(
                                "|||",
                                " | ",
                                "   "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.TETRAPOD_ROD, 2)
                        .pattern(List.of(
                                "   ",
                                " | ",
                                "   "
                        ))
                        .pattern(List.of(
                                " | ",
                                "|||",
                                " | "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
                ShapedAmalgamationRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, BendRodsBlocks.END_ROD_STAR, 2)
                        .pattern(List.of(
                                "   ",
                                " | ",
                                "   "
                        ))
                        .pattern(List.of(
                                " | ",
                                "| |",
                                " | "
                        ))
                        .pattern(List.of(
                                "   ",
                                " | ",
                                "   "
                        ))
                        .define('|', BendRodsBlocks.UNTETHERED_END_ROD)
                        .unlockedBy(getHasName(BendRodsBlocks.UNTETHERED_END_ROD), has(BendRodsBlocks.UNTETHERED_END_ROD))
                        .save(this.output);
            }
        };
    }
}
