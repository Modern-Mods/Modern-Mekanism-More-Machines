package com.jerry.mekmm.client.render;

import com.jerry.mekmm.client.renderer.MoreMachineRenderType;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShapeRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;

import com.mojang.blaze3d.vertex.PoseStack;

public class RenderTickHandler {

    @SubscribeEvent
    public void renderWorld(SubmitCustomGeometryEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;
        Vec3 cameraPos = event.getLevelRenderState().cameraRenderState.pos;
        long gameTime = mc.level.getGameTime();
        float width = mc.getWindow().getAppropriateLineWidth();

        for (BlockPos pos : BlockHighlightManager.getInstance().getHighlightedPositions()) {
            BlockHighlightManager.HighlightData data = BlockHighlightManager.getInstance().getHighlightData(pos);
            if (data != null) {
                PoseStack poseStack = new PoseStack();
                poseStack.translate(pos.getX() - cameraPos.x, pos.getY() - cameraPos.y, pos.getZ() - cameraPos.z);
                int color = ARGB.colorFromFloat(data.getAlpha(gameTime), data.getRed(), data.getGreen(), data.getBlue());
                event.getSubmitNodeCollector().submitCustomGeometry(poseStack, MoreMachineRenderType.LINES_NO_DEPTH, (pose, consumer) -> {
                    PoseStack geometry = new PoseStack();
                    geometry.last().set(pose);
                    ShapeRenderer.renderShape(geometry, consumer, Shapes.block(), 0, 0, 0, color, width);
                });
            }
        }
    }
}
