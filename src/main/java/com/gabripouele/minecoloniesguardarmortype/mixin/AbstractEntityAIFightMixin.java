package com.gabripouele.minecoloniesguardarmortype.mixin;

import com.minecolonies.api.entity.ai.workers.util.GuardGear;
import com.minecolonies.api.entity.ai.workers.util.GuardGearBuilder;
import com.minecolonies.api.util.constant.EquipmentLevelConstants;
import com.minecolonies.api.util.constant.GuardConstants;
import com.minecolonies.core.entity.ai.workers.guard.AbstractEntityAIFight;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(AbstractEntityAIFight.class)
public abstract class AbstractEntityAIFightMixin {
    @Shadow(remap = false)
    @Final
    protected List<List<GuardGear>> itemsNeeded;

    @Inject(method = "<init>", at = @At("TAIL"), remap = false)
    private void minecoloniesGuardArmorType$allowLeatherAtLevel5(final CallbackInfo ci) {
        if (this.itemsNeeded.size() > 4) {
            this.itemsNeeded.set(4, GuardGearBuilder.buildGearForLevel(
                EquipmentLevelConstants.ARMOR_LEVEL_LEATHER,
                EquipmentLevelConstants.ARMOR_LEVEL_MAX,
                GuardConstants.LEATHER_BUILDING_LEVEL_RANGE,
                GuardConstants.DIA_BUILDING_LEVEL_RANGE
            ));
        }
    }
}
