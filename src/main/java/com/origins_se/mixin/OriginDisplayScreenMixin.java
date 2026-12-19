package com.origins_se.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.origins_se.client.badge.SpellBadgeRendering;
import io.github.apace100.apoli.power.PowerType;
import io.github.apace100.origins.badge.Badge;
import io.github.apace100.origins.badge.BadgeManager;
import io.github.apace100.origins.screen.OriginDisplayScreen;
import net.minecraft.text.MutableText;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(OriginDisplayScreen.class)
public abstract class OriginDisplayScreenMixin {
    @WrapOperation(
            method = "renderOriginContent",
            at = @At(
                    value = "INVOKE",
                    target = "Lio/github/apace100/origins/badge/BadgeManager;getPowerBadges(Lnet/minecraft/util/Identifier;)Ljava/util/List;"
            )
    )
    private List<Badge> origins_se$expandSpellPoolBadges(Identifier powerId, Operation<List<Badge>> original) {
        return SpellBadgeRendering.expandPools(powerId, original.call(powerId));
    }

    @WrapOperation(
            method = "renderOriginContent",
            at = @At(
                    value = "INVOKE",
                    target = "Lio/github/apace100/apoli/power/PowerType;getDescription()Lnet/minecraft/text/MutableText;"
            )
    )
    private MutableText origins_se$resolveSpellDescription(PowerType<?> powerType, Operation<MutableText> original) {
        return SpellBadgeRendering.resolveSpellDescription(original.call(powerType));
    }
}
