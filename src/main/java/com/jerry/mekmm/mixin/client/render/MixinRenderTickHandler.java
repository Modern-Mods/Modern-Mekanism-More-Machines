package com.jerry.mekmm.mixin.client.render;

import com.jerry.meklm.common.tile.INotNeedConfig;

import mekanism.client.render.RenderTickHandler;
import mekanism.common.util.WorldUtils;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RenderTickHandler.class, remap = false)
public class MixinRenderTickHandler {

    @Inject(method = "onBlockHover", at = @At(value = "INVOKE", target = "Lmekanism/common/tile/interfaces/ISideConfiguration;getConfig()Lmekanism/common/tile/component/TileComponentConfig;"), cancellable = true)
    private void mixinOnBlockHover(ExtractBlockOutlineRenderStateEvent event, CallbackInfo ci) {
        if (Minecraft.getInstance().level != null) {
            BlockEntity tile = WorldUtils.getTileEntity(Minecraft.getInstance().level, event.getHitResult().getBlockPos());
            if (tile instanceof INotNeedConfig need && need.notNeedConfig()) {
                ci.cancel();
            }
        }
    }
}
