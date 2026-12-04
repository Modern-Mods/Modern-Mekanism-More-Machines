package com.jerry.mekaf.common.inventory.container.tile;

import com.jerry.mekaf.common.registries.AdvancedFactoryContainerTypes;
import com.jerry.mekaf.common.tile.factory.base.TileEntityAdvancedFactoryBase;

import com.jerry.mekmm.Mekmm;

import mekanism.common.inventory.container.tile.MekanismTileContainer;
import mekanism.common.tier.FactoryTier;

import net.minecraft.world.entity.player.Inventory;


public class AdvancedFactoryContainer extends MekanismTileContainer<TileEntityAdvancedFactoryBase<?, ?>> {

    public AdvancedFactoryContainer(int id, Inventory inv, TileEntityAdvancedFactoryBase<?, ?> tile) {
        super(AdvancedFactoryContainerTypes.ADVANCED_FACTORY, id, inv, tile);
    }

    @Override
    protected int getInventoryYOffset() {
        int invY = 85 + 13 * tile.getTankCount();
        if (tile.hasExtraResourceBar()) {
            invY += 10 + 8 * (tile.getBarCount() - 1);
        }
        return invY;
    }

    @Override
    protected int getInventoryXOffset() {
        return tile.tier == FactoryTier.ULTIMATE ? 26 : 8;
    }
}
