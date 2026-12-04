package com.jerry.mekmm.api.recipes.basic;

import net.minecraft.world.item.ItemStackTemplate;
import com.jerry.mekmm.api.recipes.MoreMachineRecipeSerializers;
import com.jerry.mekmm.api.recipes.StamperRecipe;

import mekanism.api.annotations.NothingNullByDefault;
import mekanism.api.recipes.ingredients.ItemStackIngredient;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;

import org.jetbrains.annotations.Contract;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

@NothingNullByDefault
public class BasicStamperRecipe extends StamperRecipe {

    protected final ItemStackIngredient input;
    protected final ItemStackIngredient mold;
    protected final ItemStackTemplate output;

    /**
     * @param input  Input.
     * @param mold   Mold.
     * @param output Output.
     */
    public BasicStamperRecipe(ItemStackIngredient input, ItemStackIngredient mold, ItemStackTemplate output) {
        this.input = Objects.requireNonNull(input, "Input cannot be null.");
        this.mold = Objects.requireNonNull(mold, "Mold cannot be null.");
        Objects.requireNonNull(output, "Output cannot be null.");
        this.output = output;
    }

    @Override
    public boolean test(ItemStack input, ItemStack mold) {
        return this.input.test(input) && this.mold.test(mold);
    }

    @Override
    public ItemStackIngredient getInput() {
        return input;
    }

    @Override
    public ItemStackIngredient getMold() {
        return mold;
    }

    @Override
    @Contract(value = "_, _ -> new", pure = true)
    public ItemStack getOutput(ItemStack input, ItemStack extra) {
        return output.create();
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return output.create();
    }

    @Override
    public List<ItemStack> getOutputDefinition() {
        return Collections.singletonList(output.create());
    }

    public ItemStack getOutputRaw() {
        return output.create();
    }

    public ItemStackTemplate getOutputTemplate() {
        return output;
    }

    @Override
    public RecipeSerializer<BasicStamperRecipe> getSerializer() {
        return MoreMachineRecipeSerializers.STAMPING.get();
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BasicStamperRecipe other = (BasicStamperRecipe) o;
        return input.equals(other.input) && mold.equals(other.mold) && output.equals(other.output);
    }

    @Override
    public int hashCode() {
        int hash = Objects.hash(input, mold);
        hash = 31 * hash + output.hashCode();
        return hash;
    }
}
