package com.jerry.mekmm.client.render;

import com.jerry.mekmm.client.renderer.MoreMachineRenderType;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Vector3f;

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
                    // ShapeRenderer.renderShape ya no existe en 26.2: se dibujan las aristas del bloque directamente
                    Vector3f normal = new Vector3f();
                    Shapes.block().forAllEdges((x1, y1, z1, x2, y2, z2) -> {
                        normal.set((float) (x2 - x1), (float) (y2 - y1), (float) (z2 - z1)).normalize();
                        consumer.addVertex(pose, (float) x1, (float) y1, (float) z1).setColor(color).setNormal(pose, normal).setLineWidth(width);
                        consumer.addVertex(pose, (float) x2, (float) y2, (float) z2).setColor(color).setNormal(pose, normal).setLineWidth(width);
                    });
                });
            }
        }
    }
}
