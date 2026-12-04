package com.jerry.meklm.client.model.bake;

import com.jerry.meklm.common.base.holiday.holiday_info.PigmentMixerHolidayInfo;

import mekanism.api.annotations.NothingNullByDefault;
import mekanism.client.model.baked.TransformedBlockStateModel;
import mekanism.client.render.lib.QuadTransformation;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;

@NothingNullByDefault
public class LargePigmentMixerBakedModel extends TransformedBlockStateModel {

    public LargePigmentMixerBakedModel(BlockStateModel original) {
        super(original, () -> {
            QuadTransformation holidayTransform = PigmentMixerHolidayInfo.getTransform();
            return holidayTransform == null ? QuadTransformation.translate(0, 1, 0) : holidayTransform.and(QuadTransformation.translate(0, 1, 0));
        });
    }
}
