package com.origins_se.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.origins_se.client.badge.BadgeLayout;
import com.origins_se.client.badge.SpellBadgeRendering;
import io.github.apace100.apoli.power.PowerType;
import io.github.apace100.origins.badge.Badge;
import io.github.apace100.origins.badge.BadgeManager;
import io.github.apace100.origins.screen.OriginDisplayScreen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.LinkedList;
import java.util.List;

@Mixin(OriginDisplayScreen.class)
public abstract class OriginDisplayScreenMixin extends Screen {
    @Unique
    private static final int BADGE_GAP = 4;
    @Unique
    private static final int BOTTOM_MARGIN = 12;

    protected OriginDisplayScreenMixin(Text title) {
        super(title);
    }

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

    @ModifyArg(
            method = "renderOriginContent",
            at = @At(
                    value = "INVOKE",
                    target = "Lio/github/apace100/origins/screen/OriginDisplayScreen$RenderedBadge;<init>(Lio/github/apace100/origins/screen/OriginDisplayScreen;Lio/github/apace100/apoli/power/PowerType;Lio/github/apace100/origins/badge/Badge;II)V"
            ),
            index = 3
    )
    private int origins_se$wrapTooltipX(int x, @Local(index = 6) int left, @Local(index = 19) int firstX, @Local(index = 20) int index) {
        return BadgeLayout.x(left, firstX, index);
    }

    @ModifyArg(
            method = "renderOriginContent",
            at = @At(
                    value = "INVOKE",
                    target = "Lio/github/apace100/origins/screen/OriginDisplayScreen$RenderedBadge;<init>(Lio/github/apace100/origins/screen/OriginDisplayScreen;Lio/github/apace100/apoli/power/PowerType;Lio/github/apace100/origins/badge/Badge;II)V"
            ),
            index = 4
    )
    private int origins_se$wrapTooltipY(int y, @Local(index = 6) int left, @Local(index = 19) int firstX, @Local(index = 20) int index) {
        return y + BadgeLayout.rowOffset(left, firstX, index);
    }

    @WrapOperation(
            method = "renderOriginContent",
            at = @At(value = "INVOKE", target = "Ljava/util/LinkedList;add(Ljava/lang/Object;)Z", remap = false)
    )
    private boolean origins_se$skipHiddenTooltip(LinkedList<Object> badges, Object badge, Operation<Boolean> original,
                                                 @Local(index = 6) int left, @Local(index = 7) int y, @Local(index = 9) int bottom,
                                                 @Local(index = 19) int firstX, @Local(index = 20) int index) {
        return y + BadgeLayout.rowOffset(left, firstX, index) < bottom + BOTTOM_MARGIN && original.call(badges, badge);
    }

    @WrapOperation(
            method = "renderOriginContent",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lnet/minecraft/util/Identifier;IIFFIIII)V"
            )
    )
    private void origins_se$wrapBadge(DrawContext context, Identifier texture, int x, int y, float u, float v, int width, int height,
                                      int textureWidth, int textureHeight, Operation<Void> original,
                                      @Local(index = 6) int left, @Local(index = 9) int bottom,
                                      @Local(index = 19) int firstX, @Local(index = 20) int index) {
        int rowY = y + BadgeLayout.rowOffset(left, firstX, index);
        if (rowY < bottom + BOTTOM_MARGIN) {
            original.call(context, texture, BadgeLayout.x(left, firstX, index), rowY, u, v, width, height, textureWidth, textureHeight);
        }
    }

    // Runs for every power, even when its title is scrolled out of view, so the scroll height stays stable.
    @Inject(
            method = "renderOriginContent",
            at = @At(value = "INVOKE", target = "Ljava/util/List;iterator()Ljava/util/Iterator;", ordinal = 1, remap = false),
            slice = @Slice(from = @At(
                    value = "INVOKE",
                    target = "Lio/github/apace100/origins/badge/BadgeManager;getPowerBadges(Lnet/minecraft/util/Identifier;)Ljava/util/List;"
            ))
    )
    private void origins_se$addBadgeRows(DrawContext context, int mouseX, int mouseY, CallbackInfo ci,
                                         @Local(index = 6) int left, @Local(index = 7) LocalIntRef y,
                                         @Local(index = 13) PowerType<?> powerType, @Local(index = 14) OrderedText name) {
        Identifier powerId = powerType.getIdentifier();
        int badges = SpellBadgeRendering.expandPools(powerId, BadgeManager.getPowerBadges(powerId)).size();
        if (badges > 0) {
            int firstX = left + textRenderer.getWidth(name) + BADGE_GAP;
            y.set(y.get() + BadgeLayout.rowOffset(left, firstX, badges - 1));
        }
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
