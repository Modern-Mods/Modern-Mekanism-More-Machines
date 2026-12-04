package com.jerry.meklm.client.model.bake;

import com.jerry.meklm.common.base.holiday.holiday_info.ElectroSeparatorHolidayInfo;

import mekanism.api.annotations.NothingNullByDefault;
import mekanism.client.model.baked.TransformedBlockStateModel;

import net.minecraft.client.renderer.block.dispatch.BlockStateModel;

@NothingNullByDefault
public class LargeElectrolyticSeparatorBakedModel extends TransformedBlockStateModel {

    public LargeElectrolyticSeparatorBakedModel(BlockStateModel original) {
        super(original, ElectroSeparatorHolidayInfo::getTransform);
    }
}
