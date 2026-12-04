package com.jerry.mekmm.client.renderer;

import com.jerry.mekmm.Mekmm;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;

public final class MoreMachineRenderType {

    private MoreMachineRenderType() {}

    // 禁用深度测试
    public static final RenderPipeline LINES_NO_DEPTH_PIPELINE = RenderPipeline.builder(RenderPipelines.LINES_SNIPPET)
            .withLocation(Mekmm.rl("pipeline/lines_no_depth"))
            .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
            .build();

    public static final RenderType LINES_NO_DEPTH = RenderType.create("lines_no_depth", RenderSetup.builder(LINES_NO_DEPTH_PIPELINE).createRenderSetup());
}
