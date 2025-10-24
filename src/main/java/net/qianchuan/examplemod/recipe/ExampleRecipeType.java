package net.qianchuan.examplemod.recipe;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class ExampleRecipeType implements RecipeType<ExampleRecipeType>, Recipe<RecipeInput> {
    @Override
    public boolean matches(@NotNull RecipeInput recipeInput, @NotNull Level level) {
        return false;
    }
    
    @Override
    public ItemStack assemble(@NotNull RecipeInput recipeInput, HolderLookup.Provider provider) {
        return null;
    }
    
    @Override
    public @NotNull RecipeSerializer<? extends Recipe<RecipeInput>> getSerializer() {
        return null;
    }
    
    @Override
    public @NotNull RecipeType<? extends Recipe<RecipeInput>> getType() {
        return null;
    }
    
    @Override
    public @NotNull PlacementInfo placementInfo() {
        return null;
    }
    
    @Override
    public @NotNull RecipeBookCategory recipeBookCategory() {
        return null;
    }
}
