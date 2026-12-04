package com.jerry.mekmm.common.recipe.serializer;

import com.jerry.mekmm.api.MoreMachineSerializationConstants;
import com.jerry.mekmm.api.recipes.StamperRecipe;
import com.jerry.mekmm.api.recipes.basic.BasicStamperRecipe;
import com.jerry.mekmm.api.recipes.basic.BasicTripleItemToItemRecipe;

import mekanism.api.SerializationConstants;
import mekanism.api.recipes.ingredients.ItemStackIngredient;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.RecipeSerializer;

import com.mojang.datafixers.util.Function3;
import com.mojang.datafixers.util.Function4;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public final class MoreMachineRecipeSerializer {

    private MoreMachineRecipeSerializer() {}

    public static RecipeSerializer<BasicStamperRecipe> stamping(Function3<ItemStackIngredient, ItemStackIngredient, ItemStackTemplate, BasicStamperRecipe> factory) {
        return new RecipeSerializer<>(RecordCodecBuilder.mapCodec(instance -> instance.group(
                ItemStackIngredient.CODEC.fieldOf(SerializationConstants.INPUT).forGetter(StamperRecipe::getInput),
                ItemStackIngredient.CODEC.fieldOf(MoreMachineSerializationConstants.MOLD).forGetter(StamperRecipe::getMold),
                ItemStackTemplate.CODEC.fieldOf(SerializationConstants.OUTPUT).forGetter(BasicStamperRecipe::getOutputTemplate)).apply(instance, factory)), StreamCodec.composite(
                        ItemStackIngredient.STREAM_CODEC, BasicStamperRecipe::getInput,
                        ItemStackIngredient.STREAM_CODEC, BasicStamperRecipe::getMold,
                        ItemStackTemplate.STREAM_CODEC, BasicStamperRecipe::getOutputTemplate,
                        factory));
    }

    public static <RECIPE extends BasicTripleItemToItemRecipe> RecipeSerializer<RECIPE> tripleItemToItem(Function4<ItemStackIngredient, ItemStackIngredient, ItemStackIngredient, ItemStackTemplate, RECIPE> factory) {
        return new RecipeSerializer<>(RecordCodecBuilder.mapCodec(instance -> instance.group(
                ItemStackIngredient.CODEC.fieldOf(MoreMachineSerializationConstants.PRIMARY_INPUT).forGetter(BasicTripleItemToItemRecipe::getFirstInput),
                ItemStackIngredient.CODEC.fieldOf(MoreMachineSerializationConstants.SECONDARY_INPUT).forGetter(BasicTripleItemToItemRecipe::getSecondInput),
                ItemStackIngredient.CODEC.fieldOf(MoreMachineSerializationConstants.TERTIARY_INPUT).forGetter(BasicTripleItemToItemRecipe::getThirdInput),
                ItemStackTemplate.CODEC.fieldOf(SerializationConstants.OUTPUT).forGetter(BasicTripleItemToItemRecipe::getOutputTemplate)).apply(instance, factory)), StreamCodec.composite(
                        ItemStackIngredient.STREAM_CODEC, BasicTripleItemToItemRecipe::getFirstInput,
                        ItemStackIngredient.STREAM_CODEC, BasicTripleItemToItemRecipe::getSecondInput,
                        ItemStackIngredient.STREAM_CODEC, BasicTripleItemToItemRecipe::getThirdInput,
                        ItemStackTemplate.STREAM_CODEC, BasicTripleItemToItemRecipe::getOutputTemplate,
                        factory));
    }
}
