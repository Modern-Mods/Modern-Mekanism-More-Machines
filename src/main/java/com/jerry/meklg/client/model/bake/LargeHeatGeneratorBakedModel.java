package com.jerry.meklg.client.model.bake;

import com.jerry.meklm.common.base.holiday.holiday_info.HeatGeneratorHolidayInfo;

import mekanism.api.annotations.NothingNullByDefault;
import mekanism.client.model.baked.TransformedBlockStateModel;
import mekanism.client.render.lib.QuadTransformation;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;

@NothingNullByDefault
public class LargeHeatGeneratorBakedModel extends TransformedBlockStateModel {

    public LargeHeatGeneratorBakedModel(BlockStateModel original) {
        super(original, () -> {
            QuadTransformation holidayTransform = HeatGeneratorHolidayInfo.getTransform();
            return holidayTransform == null ? QuadTransformation.translate(0, 1, 0) : holidayTransform.and(QuadTransformation.translate(0, 1, 0));
        });
    }
}
