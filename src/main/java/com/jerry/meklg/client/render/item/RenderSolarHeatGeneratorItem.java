package com.jerry.meklg.client.render.item;

import com.jerry.mekmm.Mekmm;
import com.jerry.meklg.client.model.ModelSolarHeatGenerator;
import com.jerry.meklm.client.model.LargeMachineModelCache;

import mekanism.client.model.MekanismGeometryConfig;
import mekanism.client.render.MekanismRenderType;
import mekanism.client.render.MekanismRenderer;
import mekanism.client.render.lib.RecordingBufferSource;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.mojang.serialization.MapCodec;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.joml.Vector3fc;

import java.util.function.Consumer;

public class RenderSolarHeatGeneratorItem implements NoDataSpecialModelRenderer {

    private static final MekanismGeometryConfig SCREEN_CONFIGURATION = new ScreenConfiguration(Mekmm.rl("block/large_machine/screen_off"));

    private final ModelSolarHeatGenerator solarHeatGenerator;

    public RenderSolarHeatGeneratorItem(ModelSolarHeatGenerator solarHeatGenerator) {
        this.solarHeatGenerator = solarHeatGenerator;
    }

    @Override
    public void submit(@NotNull PoseStack matrix, @NotNull SubmitNodeCollector collector, int light, int overlayLight, boolean hasFoil, int outlineColor) {
        RecordingBufferSource source = new RecordingBufferSource();
        // 渲染屏幕
        matrix.pushPose();
        matrix.translate(0, -1, 0);
        MekanismRenderer.putQuads(source.getBuffer(MekanismRenderType.BLOCK_SOLID), matrix.last(), LargeMachineModelCache.INSTANCE.SOLAR_HEAT_GENERATOR.bake(SCREEN_CONFIGURATION),
                light, overlayLight, -1);
        matrix.popPose();

        matrix.pushPose();
        matrix.translate(0.5, 0.5, 0.5);
        matrix.mulPose(Axis.ZP.rotationDegrees(180));
        solarHeatGenerator.renderItem(matrix, source, 0, light, overlayLight, hasFoil);
        matrix.popPose();
        source.submit(collector);
    }

    @Override
    public void getExtents(@NotNull Consumer<Vector3fc> output) {
        output.accept(new Vector3f(-3, -1, -3));
        output.accept(new Vector3f(4, 7, 4));
    }

    private record ScreenConfiguration(Identifier texture) implements MekanismGeometryConfig {

        @Override
        public boolean isPartVisible(@NotNull String part) {
            return true;
        }

        @Override
        public Identifier getTexture(@NotNull String slot) {
            return texture;
        }
    }

    public record Unbaked() implements NoDataSpecialModelRenderer.Unbaked {

        public static final MapCodec<Unbaked> CODEC = MapCodec.unit(new Unbaked());

        @NotNull
        @Override
        public MapCodec<Unbaked> type() {
            return CODEC;
        }

        @Override
        public RenderSolarHeatGeneratorItem bake(@NotNull SpecialModelRenderer.BakingContext context) {
            return new RenderSolarHeatGeneratorItem(new ModelSolarHeatGenerator(context.entityModelSet()));
        }
    }
}
