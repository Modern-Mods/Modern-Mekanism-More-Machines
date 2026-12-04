package com.jerry.meklg.client.model.bake;

import com.jerry.meklm.common.base.holiday.holiday_info.WindGeneratorHolidayInfo;

import mekanism.api.annotations.NothingNullByDefault;
import mekanism.client.model.baked.TransformedBlockStateModel;

import net.minecraft.client.renderer.block.dispatch.BlockStateModel;

@NothingNullByDefault
public class LargeWindGeneratorBakedModel extends TransformedBlockStateModel {

    public LargeWindGeneratorBakedModel(BlockStateModel original) {
        super(original, WindGeneratorHolidayInfo::getTransform);
    }
}
