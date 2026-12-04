package com.jerry.mekmm.common.integration.ultimine;

import net.neoforged.neoforge.common.NeoForge;

import dev.ftb.mods.ftbultimine.api.neoforge.FTBUltimineEvent;

/**
 * FTB Ultimité 可选集成入口；只有检测到模组存在时才调用注册方法。
 */
public final class UltimineCompat {

    private UltimineCompat() {}

    public static void init() {
        NeoForge.EVENT_BUS.addListener(FTBUltimineEvent.RegisterRightClickHandler.class, event -> event.getEventData().registerHandler(new ConnectorHandler()));
    }
}
