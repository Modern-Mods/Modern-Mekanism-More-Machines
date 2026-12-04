package com.jerry.meklg.client.model.bake;

import com.jerry.meklm.common.base.holiday.holiday_info.GasGeneratorHolidayInfo;

import mekanism.api.annotations.NothingNullByDefault;
import mekanism.client.model.baked.TransformedBlockStateModel;
import mekanism.client.render.lib.QuadTransformation;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;

@NothingNullByDefault
public class LargeGasGeneratorBakedModel extends TransformedBlockStateModel {

    public LargeGasGeneratorBakedModel(BlockStateModel original) {
        super(original, () -> {
            QuadTransformation holidayTransform = GasGeneratorHolidayInfo.getTransform();
            return holidayTransform == null ? QuadTransformation.translate(0, 1, 0) : holidayTransform.and(QuadTransformation.translate(0, 1, 0));
        });
    }
}
